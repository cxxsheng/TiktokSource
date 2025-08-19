package X;

import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;

/* renamed from: X.0f24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1115770f24 extends NLELoggerListener {
    @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
    public final void onLog(LogLevel logLevel, String str) {
        if (logLevel == LogLevel.LEVEL_INFO) {
            C1145350fnm.LIZJ(C0SR4.LIZIZ, str);
            return;
        }
        if (logLevel == LogLevel.LEVEL_WARNING) {
            C1145350fnm.LJ(C0SR4.LIZIZ, str);
        } else if (logLevel == LogLevel.LEVEL_ERROR) {
            C1145350fnm.LIZIZ(C0SR4.LIZIZ, str);
        } else {
            C1145350fnm.LIZ(C0SR4.LIZIZ, str);
        }
    }
}
