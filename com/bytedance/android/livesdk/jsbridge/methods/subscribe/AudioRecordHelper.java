package com.bytedance.android.livesdk.jsbridge.methods.subscribe;

import android.media.MediaRecorder;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

/* loaded from: classes30.dex */
public final class AudioRecordHelper {
    public static long LIZIZ;
    public static MediaRecorder LIZJ;
    public static int LIZLLL;
    public static File LJ;
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-vip_request_record_permission");
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(39));

    public static void LIZ(MediaRecorder mediaRecorder) throws IllegalStateException, IOException {
        if (HeliosOptimize.shouldSkip(100500, mediaRecorder)) {
            mediaRecorder.prepare();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100500, mediaRecorder, objArr)) {
            mediaRecorder.prepare();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(454848013);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.prepare();
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    public static void LIZIZ() {
        try {
            MediaRecorder mediaRecorder = LIZJ;
            if (mediaRecorder != null) {
                mediaRecorder.reset();
            }
            MediaRecorder mediaRecorder2 = LIZJ;
            if (mediaRecorder2 != null) {
                MediaRecorderEntry.Companion.release(mediaRecorder2, LIZ);
            }
            LIZJ = null;
            LJ = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.sub.aud27", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
