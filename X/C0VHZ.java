package X;

import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHZ, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VHZ {
    public abstract String LIZ();

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AccountLog.LIZJ(LIZ(), msg);
    }
}
