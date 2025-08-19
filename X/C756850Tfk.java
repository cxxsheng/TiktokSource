package X;

import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756850Tfk {
    @JvmStatic
    public static NLEMediaSessionPublic LIZ(NLEMediaConfig mediaConfig, SurfaceView surfaceView, NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        C1766520vxf.LIZ.LIZ();
        return new NLEMediaSessionPublic(mediaConfig, surfaceView, nLEEditor);
    }
}
