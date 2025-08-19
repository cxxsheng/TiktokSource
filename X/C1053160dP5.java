package X;

import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0dP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053160dP5 {
    public static final /* synthetic */ int LIZ = 0;

    public static VideoModel LJFF(String videoModelStr) {
        Intrinsics.checkNotNullParameter(videoModelStr, "videoModelStr");
        VideoRef videoRef = new VideoRef();
        try {
            videoRef.extractFields(new JSONObject(videoModelStr));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.aud5.aud71", "gvimod", "java/lang/Throwable", ProfileManager.VERSION);
        }
        VideoModel videoModel = new VideoModel();
        videoModel.setVideoRef(videoRef);
        return videoModel;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0dP6] */
    public static C1053170dP6 LJ(CommentAudioStruct commentAudioStruct) {
        final ArrayList arrayList;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(commentAudioStruct, "commentAudioStruct");
        commentAudioStruct.getContent();
        String wave = commentAudioStruct.getWave();
        if (wave != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) wave, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) it.next());
                if (floatOrNull != null) {
                    arrayList.add(floatOrNull);
                }
            }
        } else {
            arrayList = null;
        }
        final Long duration = commentAudioStruct.getDuration();
        return new InterfaceC1068970doa(arrayList, duration) { // from class: X.0dP6
            public final List<Float> LIZ;
            public final Long LIZIZ;

            @Override // X.InterfaceC1068970doa
            public final List<Float> LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1068970doa
            public final Long getDuration() {
                return this.LIZIZ;
            }

            {
                this.LIZ = arrayList;
                this.LIZIZ = duration;
            }
        };
    }

    public static String LIZJ(Context context) {
        ActivityResultCaller activityResultCaller;
        Object obj;
        InterfaceC1056080dTn commentListFragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Object next;
        InterfaceC1053180dP7 interfaceC1053180dP7;
        InterfaceC1052410dNs interfaceC1052410dNs;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        List<Fragment> fragments2;
        Object next2;
        C1047760dGN c1047760dGNLIZIZ = C1043950dAE.LIZIZ(context);
        CommentListPageFragment commentListPageFragmentLIZIZ = CommentListPageRouter.LIZIZ(context);
        boolean z = context instanceof FragmentActivity;
        InterfaceC1056080dTn interfaceC1056080dTn = null;
        if (z && (fragmentActivity2 = (FragmentActivity) context) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null && (fragments2 = supportFragmentManager2.getFragments()) != null) {
            Iterator<T> it = fragments2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC1052410dNs) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            activityResultCaller = (Fragment) next2;
        } else {
            activityResultCaller = null;
        }
        if (!(activityResultCaller instanceof InterfaceC1052410dNs) || (interfaceC1052410dNs = (InterfaceC1052410dNs) activityResultCaller) == null || (commentListFragment = interfaceC1052410dNs.getCommentListFragment()) == null) {
            if (z && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
                Iterator<T> it2 = fragments.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof CommentListFragment) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                obj = (Fragment) next;
            } else {
                obj = null;
            }
            if (obj instanceof InterfaceC1056080dTn) {
                interfaceC1056080dTn = (InterfaceC1056080dTn) obj;
            }
            commentListFragment = interfaceC1056080dTn;
        }
        if (context != null) {
            if (C1045080dC3.LIZ(context)) {
                return "comment_manager";
            }
            if (c1047760dGNLIZIZ != null && c1047760dGNLIZIZ.isShowing()) {
                return "comment_reply_tree";
            }
            if (commentListFragment != null && commentListFragment.ji()) {
                return "comment_list";
            }
            if (commentListPageFragmentLIZIZ != null && commentListPageFragmentLIZIZ.isShowing() && (interfaceC1053180dP7 = (InterfaceC1053180dP7) C1056400dUJ.LIZ(InterfaceC1053180dP7.class, commentListPageFragmentLIZIZ)) != null && interfaceC1053180dP7.tX0()) {
                return "comment_list";
            }
            return "unknown";
        }
        return "unknown";
    }

    public static String LIZLLL(Context context, Fragment fragment) {
        if (context != null && fragment != null) {
            if (C1045080dC3.LIZ(context)) {
                return "comment_manager";
            }
            if (fragment instanceof ReplyTreeListFragment) {
                return "comment_reply_tree";
            }
            if (fragment instanceof CommentListFragment) {
                return "comment_list";
            }
            return "unknown";
        }
        return "unknown";
    }

    public static void LIZ(Fragment fragment, Boolean bool) {
        InterfaceC1061180dc1 interfaceC1061180dc1;
        InterfaceC1049550dJG interfaceC1049550dJG;
        InterfaceC1053190dP8 interfaceC1053190dP8;
        if (fragment != null && (interfaceC1053190dP8 = (InterfaceC1053190dP8) C840780Wrp.LIZ(InterfaceC1053190dP8.class, fragment)) != null) {
            interfaceC1053190dP8.re(true);
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (fragment != null && (interfaceC1049550dJG = (InterfaceC1049550dJG) C840780Wrp.LIZ(InterfaceC1049550dJG.class, fragment)) != null) {
                interfaceC1049550dJG.changeInputContainerVisibility(false);
                return;
            }
            return;
        }
        if (fragment == null || (interfaceC1061180dc1 = (InterfaceC1061180dc1) C840780Wrp.LIZ(InterfaceC1061180dc1.class, fragment)) == null) {
            return;
        }
        interfaceC1061180dc1.qB(true);
    }

    public static void LIZIZ(Fragment fragment, Boolean bool, boolean z) {
        InterfaceC1058400dXX interfaceC1058400dXX;
        InterfaceC1061180dc1 interfaceC1061180dc1;
        InterfaceC1049550dJG interfaceC1049550dJG;
        InterfaceC1053190dP8 interfaceC1053190dP8;
        if (fragment != null && (interfaceC1053190dP8 = (InterfaceC1053190dP8) C840780Wrp.LIZ(InterfaceC1053190dP8.class, fragment)) != null) {
            interfaceC1053190dP8.re(false);
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (fragment != null && (interfaceC1049550dJG = (InterfaceC1049550dJG) C840780Wrp.LIZ(InterfaceC1049550dJG.class, fragment)) != null) {
                interfaceC1049550dJG.changeInputContainerVisibility(true);
                return;
            }
            return;
        }
        if (fragment != null && (interfaceC1061180dc1 = (InterfaceC1061180dc1) C840780Wrp.LIZ(InterfaceC1061180dc1.class, fragment)) != null) {
            interfaceC1061180dc1.qB(false);
        }
        if (!z || fragment == null || (interfaceC1058400dXX = (InterfaceC1058400dXX) C840780Wrp.LIZ(InterfaceC1058400dXX.class, fragment)) == null) {
            return;
        }
        interfaceC1058400dXX.tv();
    }
}
