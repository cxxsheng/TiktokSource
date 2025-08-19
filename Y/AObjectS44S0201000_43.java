package Y;

import X.C14P7;
import X.C20962216tl;
import X.InterfaceC20957416sz;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS44S0201000_43 implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS44S0201000_43 aObjectS44S0201000_43, Object obj) {
        C20962216tl c20962216tl = (C20962216tl) aObjectS44S0201000_43.l0;
        C14P7 c14p7 = (C14P7) aObjectS44S0201000_43.l1;
        int i = aObjectS44S0201000_43.i2;
        ExtraResponse<IAnchorJoinChannelResultBridge, Extra> extraResponse = (ExtraResponse) obj;
        InterfaceC20957416sz interfaceC20957416sz = c20962216tl.LIZ;
        if (interfaceC20957416sz != null) {
            Intrinsics.checkNotNull(extraResponse);
            interfaceC20957416sz.F(c14p7, extraResponse);
        }
        c20962216tl.LJFF.LJIL(i, "linkmic/join_channel/", System.currentTimeMillis() - c20962216tl.LIZJ, extraResponse.LIZ, new AObjectS134S0000000_43(6));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS44S0201000_43 aObjectS44S0201000_43, Object obj) {
        C20962216tl c20962216tl = (C20962216tl) aObjectS44S0201000_43.l0;
        C14P7 c14p7 = (C14P7) aObjectS44S0201000_43.l1;
        int i = aObjectS44S0201000_43.i2;
        Throwable th = (Throwable) obj;
        InterfaceC20957416sz interfaceC20957416sz = c20962216tl.LIZ;
        if (interfaceC20957416sz != null) {
            interfaceC20957416sz.o(c14p7, th);
        }
        c20962216tl.LJFF.LJIJI(i, "linkmic/join_channel/", th, System.currentTimeMillis() - c20962216tl.LIZJ, new AObjectS134S0000000_43(5));
        return Unit.INSTANCE;
    }

    public AObjectS44S0201000_43(C20962216tl c20962216tl, C14P7 c14p7, int i, int i2) {
        this.$t = i2;
        this.l0 = c20962216tl;
        this.l1 = c14p7;
        this.i2 = i;
    }
}
