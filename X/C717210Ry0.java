package X;

import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nleeditor.NLE;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ry0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717210Ry0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ() {
        NLE.LIZ.LIZIZ(false);
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "Create NLEEditSession");
        }
    }
}
