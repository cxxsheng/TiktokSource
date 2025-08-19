package X;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21070017Qp implements InterfaceC21069517Qk {
    public final Context LIZ;

    @Override // X.InterfaceC21069517Qk
    public final void onUnload() {
    }

    @Override // X.InterfaceC21069517Qk
    public final void LIZIZ(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // X.InterfaceC21069517Qk
    public final boolean LIZJ(InterfaceC1476180oPN lottery) {
        Intrinsics.checkNotNullParameter(lottery, "lottery");
        return false;
    }

    public C21070017Qp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC21069517Qk
    public final void LIZ(C21070117Qq lotteryContext) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        lotteryContext.al1().LIZJ().LIZ(new ALambdaS927S0100000_43(this, 198));
    }
}
