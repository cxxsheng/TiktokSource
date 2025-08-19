package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorCanvasImpl;
import dmt.av.video.editorfactory.VEVideoEditorCutSameImpl;
import dmt.av.video.editorfactory.VEVideoEditorCutVideoImpl;
import dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl;
import dmt.av.video.editorfactory.VEVideoEditorMultiEditImpl;
import dmt.av.video.editorfactory.VEVideoEditorMusicEffectImpl;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import dmt.av.video.editorfactory.VEVideoEditorNLEModelImpl;
import dmt.av.video.editorfactory.VEVideoEditorStaticImageImpl;
import dmt.av.video.editorfactory.VEVideoEditorStickPointImpl;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717060Rxl {
    public static final VEVideoEditor LIZ(int i, VideoEditorConfigure configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLE createVideoEditor-> type: ");
        sb.append(i);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        switch (i) {
            case 2:
                EditorMobHelper.LJ = "VEVideoEditorMvImpl";
                return new VEVideoEditorMvImpl(configure);
            case 3:
                EditorMobHelper.LJ = "VEVideoEditorMusicEffectImpl";
                return new VEVideoEditorMusicEffectImpl(configure);
            case 4:
                EditorMobHelper.LJ = "VEVideoEditorStickPointImpl";
                return new VEVideoEditorStickPointImpl(configure);
            case 5:
            case 7:
            case 9:
            case 12:
            case 14:
            default:
                configure.LIZLLL = true;
                EditorMobHelper.LJ = "DMTVEVideoEditorDefaultImpl";
                ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
                Intrinsics.checkNotNullExpressionValue(scheduledExecutor, "getScheduledExecutor(...)");
                return new C717110Rxq(configure, scheduledExecutor);
            case 6:
                configure.LIZLLL = true;
                EditorMobHelper.LJ = "VEVideoEditorMultiEditImpl";
                return new VEVideoEditorMultiEditImpl(configure);
            case 8:
                EditorMobHelper.LJ = "VEVideoEditorStaticImageImpl";
                return new VEVideoEditorStaticImageImpl(configure);
            case 10:
                configure.LIZLLL = true;
                EditorMobHelper.LJ = "VEVideoEditorCutVideoImpl";
                return new VEVideoEditorCutVideoImpl(configure);
            case 11:
                configure.LIZLLL = true;
                EditorMobHelper.LJ = "VEVideoEditorCanvasImpl";
                return new VEVideoEditorCanvasImpl(configure);
            case 13:
                EditorMobHelper.LJ = "VEVideoEditorCutSameImpl";
                return new VEVideoEditorCutSameImpl(configure);
            case 15:
                EditorMobHelper.LJ = "VEVideoEditorNLEModelImpl";
                return new VEVideoEditorNLEModelImpl(configure);
            case 16:
                EditorMobHelper.LJ = "VEVideoEditorLivePhotoImpl";
                return new VEVideoEditorLivePhotoImpl(configure);
        }
    }
}
