package X;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19VL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "str");
        LIZIZ("VisualSpeechLogger", str, z);
    }

    public static void LIZIZ(String tag, String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        LIZ(4, tag, str, z);
    }

    public static void LIZ(int i, String tag, String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        if (!z) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6) {
                                ALog.e(tag, str);
                                return;
                            }
                            return;
                        }
                        ALog.w(tag, str);
                        return;
                    }
                    ALog.i(tag, str);
                    return;
                }
                ALog.d(tag, str);
                return;
            }
            ALog.v(tag, str);
        }
    }
}
