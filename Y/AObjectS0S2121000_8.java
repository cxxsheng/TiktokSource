package Y;

import X.C0F5S;
import X.C385010EwS;
import X.C388550F5e;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManageDetailPageComposeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS0S2121000_8 implements Function2 {
    public final int $t;
    public int i5;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S2121000_8 aObjectS0S2121000_8, Object obj, Object obj2) {
        String str = aObjectS0S2121000_8.s0;
        String str2 = aObjectS0S2121000_8.s1;
        boolean z = aObjectS0S2121000_8.z3;
        boolean z2 = aObjectS0S2121000_8.z4;
        Function1 function1 = (Function1) aObjectS0S2121000_8.l2;
        int i = aObjectS0S2121000_8.i5;
        ((Integer) obj2).intValue();
        CommonSubscribeManageDetailPageComposeKt.LIZJ(str, str2, z, z2, function1, (C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S2121000_8 aObjectS0S2121000_8, Object obj, Object obj2) {
        String str = aObjectS0S2121000_8.s0;
        String str2 = aObjectS0S2121000_8.s1;
        boolean z = aObjectS0S2121000_8.z3;
        boolean z2 = aObjectS0S2121000_8.z4;
        Function0 function0 = (Function0) aObjectS0S2121000_8.l2;
        int i = aObjectS0S2121000_8.i5;
        ((Integer) obj2).intValue();
        C388550F5e.LIZLLL(str, str2, z, z2, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public AObjectS0S2121000_8(int i, String str, String str2, Object obj, boolean z, boolean z2, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.z3 = z;
        this.z4 = z2;
        this.l2 = obj;
        this.i5 = i;
    }
}
