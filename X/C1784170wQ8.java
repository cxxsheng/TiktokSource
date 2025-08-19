package X;

import android.content.Context;
import android.media.MediaRecorder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveMediaRecordActivity;
import com.ss.android.ugc.aweme.live.avrecord.AVRecordGLSurfaceView;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784170wQ8 {
    public final Context LIZ;
    public MediaRecorder LIZIZ;
    public AVRecordGLSurfaceView LIZJ;

    public static void LIZ(MediaRecorder mediaRecorder) {
        if (HeliosOptimize.shouldSkip(100501, mediaRecorder)) {
            mediaRecorder.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100501, mediaRecorder, objArr)) {
            mediaRecorder.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(848601613);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.release();
            heliosApiHook.postInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    public static void LIZIZ(MediaRecorder mediaRecorder) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100503, mediaRecorder)) {
            mediaRecorder.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100503, mediaRecorder, objArr)) {
            mediaRecorder.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(848601613);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.stop();
            heliosApiHook.postInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    public final void LIZJ() {
        try {
            MediaRecorder mediaRecorder = this.LIZIZ;
            if (mediaRecorder != null) {
                LIZIZ(mediaRecorder);
            }
            MediaRecorder mediaRecorder2 = this.LIZIZ;
            if (mediaRecorder2 != null) {
                LIZ(mediaRecorder2);
            }
            AVRecordGLSurfaceView aVRecordGLSurfaceView = this.LIZJ;
            if (aVRecordGLSurfaceView != null) {
                aVRecordGLSurfaceView.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.avrecord.LiveMediaRecorder", "stopRecording", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZLLL("LiveMediaRecorder", "stopRecording", e);
        }
    }

    public C1784170wQ8(LiveMediaRecordActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
