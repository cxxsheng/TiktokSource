package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OT implements InterfaceC21069517Qk {
    public static final /* synthetic */ int LIZIZ = 0;
    public final DataCenter LIZ;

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

    public C07OT(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
    }

    @Override // X.InterfaceC21069517Qk
    public final void LIZ(C21070117Qq lotteryContext) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        lotteryContext.al1().LIZJ().LIZ(new ALambdaS887S0100000_3(this, 204));
    }
}
