package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FV4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FV4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        LIZ(4, tag, str, false);
    }

    public static void LIZ(final int i, final String tag, final String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        if (!z) {
            LegoExecutor.INSTANCE.workExecutor(true).submit(new Runnable() { // from class: X.0FV5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    if (i2 != 6) {
                                        ALog.d(tag, str);
                                        return;
                                    } else {
                                        ALog.e(tag, str);
                                        return;
                                    }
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
            });
        }
    }
}
