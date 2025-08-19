package X;

import bolts.Task;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070760drT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "str");
        LIZ("DetailPagePanelLogger", str, z);
    }

    public static void LIZ(final String tag, final String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        if (!z) {
            final int i = 4;
            Task.callInBackground(new Callable() { // from class: X.0FVE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i2 = i;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    if (i2 == 6) {
                                        ALog.e(tag, str);
                                        return null;
                                    }
                                    return null;
                                }
                                ALog.w(tag, str);
                                return null;
                            }
                            ALog.i(tag, str);
                            return null;
                        }
                        ALog.d(tag, str);
                        return null;
                    }
                    ALog.v(tag, str);
                    return null;
                }
            });
        }
    }
}
