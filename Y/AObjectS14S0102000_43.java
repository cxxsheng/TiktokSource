package Y;

import X.C20981116wo;
import X.C21200817r9;
import com.bytedance.android.live.recharge.widget.TreasureBoxCircleProgressView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.math.BigDecimal;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS14S0102000_43 implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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

    public static final Object invoke$1(AObjectS14S0102000_43 aObjectS14S0102000_43, Object obj) throws JSONException {
        long id;
        C20981116wo c20981116wo = (C20981116wo) aObjectS14S0102000_43.l0;
        int i = aObjectS14S0102000_43.i1;
        int i2 = aObjectS14S0102000_43.i2;
        IRoom iRoom = c20981116wo.LJFF;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        c20981116wo.LJ(id, i, false, i2, false, null, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS14S0102000_43 aObjectS14S0102000_43, Object obj) {
        C21200817r9 c21200817r9 = (C21200817r9) aObjectS14S0102000_43.l0;
        int i = aObjectS14S0102000_43.i1;
        int i2 = aObjectS14S0102000_43.i2;
        Long l = (Long) obj;
        c21200817r9.h = (int) (l.longValue() / 1000);
        Intrinsics.checkNotNull(l);
        double d = i2;
        double d2 = 1000;
        BigDecimal scale = new BigDecimal(String.valueOf((((d - i) * d2) + ((i * 1000) - l.longValue())) / (d * d2))).setScale(8, 4);
        TreasureBoxCircleProgressView treasureBoxCircleProgressView = c21200817r9.e;
        if (treasureBoxCircleProgressView != null) {
            treasureBoxCircleProgressView.setProgress(scale.floatValue());
        }
        return Unit.INSTANCE;
    }

    public AObjectS14S0102000_43(int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
