package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063530dfo {
    public static final Map<String, C1063640dfz> LIZ = new LinkedHashMap();
    public static final Map<String, Set<String>> LIZIZ = new LinkedHashMap();
    public static final Map<String, CommentItemViewState> LIZJ = new LinkedHashMap();
    public static boolean LIZLLL;

    public static void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentAutoResume： remove paused info-");
        sb.append(scene);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        LIZ.remove(scene);
        LIZIZ.remove(scene);
    }

    public static void LIZJ(C1063640dfz audioPausedInfo) {
        String str;
        Intrinsics.checkNotNullParameter(audioPausedInfo, "audioPausedInfo");
        String str2 = audioPausedInfo.LIZIZ;
        if (str2 != null && str2.length() != 0 && (str = audioPausedInfo.LIZJ) != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioCommentAutoResume: recordPauseInfo -> scene: ");
            sb.append(audioPausedInfo.LIZIZ);
            sb.append(" type: ");
            sb.append(audioPausedInfo.LIZJ);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            LIZ.put(audioPausedInfo.LIZIZ, audioPausedInfo);
            Map<String, Set<String>> map = LIZIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(audioPausedInfo.LIZIZ) == null) {
                map.put(audioPausedInfo.LIZIZ, new LinkedHashSet());
            }
            Set set = (Set) linkedHashMap.get(audioPausedInfo.LIZIZ);
            if (set != null) {
                set.add(audioPausedInfo.LIZJ);
            }
            if (Intrinsics.areEqual(audioPausedInfo.LIZJ, "detach_from_screen")) {
                LIZJ.put(audioPausedInfo.LIZIZ, audioPausedInfo.LIZLLL);
            }
        }
    }

    public static void LJ(final FragmentActivity activity, final C1063660dg1 audioResumedInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(audioResumedInfo, "audioResumedInfo");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0dfp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1063640dfz c1063640dfz = (C1063640dfz) ((LinkedHashMap) C1063530dfo.LIZ).get(audioResumedInfo.LIZ);
                if (c1063640dfz != null) {
                    C1063660dg1 c1063660dg1 = audioResumedInfo;
                    FragmentActivity fragmentActivity = activity;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AudioCommentAutoResume：try resume audio -> scene: ");
                    sb.append(c1063660dg1.LIZ);
                    sb.append(" type: ");
                    sb.append(c1063660dg1.LIZIZ);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C1063530dfo.LIZIZ;
                    Set set = (Set) linkedHashMap.get(c1063660dg1.LIZ);
                    if (set != null) {
                        set.remove(c1063660dg1.LIZIZ);
                    }
                    if (Intrinsics.areEqual(c1063660dg1.LIZIZ, "detach_from_screen")) {
                        C1063530dfo.LIZJ.put(c1063660dg1.LIZ, null);
                    }
                    Set set2 = (Set) linkedHashMap.get(c1063660dg1.LIZ);
                    if (set2 != null && set2.size() == 0) {
                        C1063530dfo.LIZLLL(c1063660dg1.LIZ);
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(0, null, c1063640dfz.LIZ);
                        audioCommentPlayStateModel.LJIIL(c1063640dfz.LIZIZ);
                        audioCommentPlayStateModel.LJIIIIZZ(c1063640dfz.LJ);
                        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
                    }
                }
            }
        });
    }

    public static void LIZ(String scene, AudioCommentPlayStateModel playStateModel) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playStateModel, "playStateModel");
        if (LIZIZ(scene, "loss_focus") && TextUtils.equals(playStateModel.LIZLLL(), "jump_other_page")) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
            Set set = (Set) linkedHashMap.get(scene);
            if (set != null) {
                set.remove("loss_focus");
            }
            Set set2 = (Set) linkedHashMap.get(scene);
            if (set2 != null) {
                set2.add("jump_other_page");
            }
        }
    }

    public static boolean LIZIZ(String scene, String type) {
        Set set;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        if (linkedHashMap.get(scene) == null || (set = (Set) linkedHashMap.get(scene)) == null || !set.contains(type)) {
            return false;
        }
        return true;
    }
}
