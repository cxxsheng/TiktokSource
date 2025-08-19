package X;

import com.ss.android.agilelogger.ALog;
import java.util.concurrent.Callable;

/* renamed from: X.0O9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class CallableC618870O9a<V> implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b = 4;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public CallableC618870O9a(boolean z, String str, String str2) {
        this.a = z;
        this.c = str;
        this.d = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (!this.a) {
            int i = this.b;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6) {
                                ALog.e(this.c, this.d);
                                return null;
                            }
                            return null;
                        }
                        ALog.w(this.c, this.d);
                        return null;
                    }
                    ALog.i(this.c, this.d);
                    return null;
                }
                ALog.d(this.c, this.d);
                return null;
            }
            ALog.v(this.c, this.d);
            return null;
        }
        return null;
    }
}
