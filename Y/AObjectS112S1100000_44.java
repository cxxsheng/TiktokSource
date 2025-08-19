package Y;

import X.C2253651D2q;
import X.C953303hI;
import com.bytedance.android.livesdk.livecommerce.room.coupon.AutoApplyCoupon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AObjectS112S1100000_44 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS112S1100000_44 aObjectS112S1100000_44, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((AutoApplyCoupon) aObjectS112S1100000_44.l1).LIZ(aObjectS112S1100000_44.s0);
        }
    }

    public static final void onChanged$1(AObjectS112S1100000_44 aObjectS112S1100000_44, Object obj) {
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS112S1100000_44.l1;
        String str = aObjectS112S1100000_44.s0;
        c2253651D2q.getClass();
        if (((C953303hI) obj).LIZIZ == 0 && "special_follow".equals(str)) {
            c2253651D2q.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJIIL();
        }
    }

    public AObjectS112S1100000_44(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
