package Y;

import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class AObjectS42S0110000_28 implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final Object invoke$0(AObjectS42S0110000_28 aObjectS42S0110000_28, Object obj) {
        DetailActivity detailActivity = (DetailActivity) aObjectS42S0110000_28.l0;
        boolean z = aObjectS42S0110000_28.z1;
        CallScope callScope = (CallScope) obj;
        detailActivity.getClass();
        callScope.on(3, new ARunnableS18S0110000_28(detailActivity, z, 0));
        return callScope.onDefault(new ARunnableS18S0110000_28(detailActivity, z, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS42S0110000_28 r42, java.lang.Object r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS42S0110000_28.invoke$1(Y.AObjectS42S0110000_28, java.lang.Object):java.lang.Object");
    }

    public AObjectS42S0110000_28(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
