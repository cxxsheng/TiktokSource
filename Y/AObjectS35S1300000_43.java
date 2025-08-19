package Y;

import X.C17W6;
import X.C210200177j;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.lang.reflect.Type;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AObjectS35S1300000_43 implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS35S1300000_43 aObjectS35S1300000_43) {
        C210200177j c210200177j = (C210200177j) aObjectS35S1300000_43.l1;
        c210200177j.j.Ir((IRoom) aObjectS35S1300000_43.l2, c210200177j.d, (IRivalExtraInfo) aObjectS35S1300000_43.l3, c210200177j.i, aObjectS35S1300000_43.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS35S1300000_43 aObjectS35S1300000_43) {
        C17W6 c17w6 = (C17W6) aObjectS35S1300000_43.l1;
        String str = aObjectS35S1300000_43.s0;
        Type type = (Type) aObjectS35S1300000_43.l2;
        Object obj = aObjectS35S1300000_43.l3;
        Object objIg = c17w6.a.ig(str, type);
        if (objIg != null) {
            return objIg;
        }
        return obj;
    }

    public AObjectS35S1300000_43(C17W6 c17w6, String str, Type type, Object obj, int i) {
        this.$t = i;
        this.l1 = c17w6;
        this.s0 = str;
        this.l2 = type;
        this.l3 = obj;
    }

    public AObjectS35S1300000_43(C210200177j c210200177j, IRoom iRoom, IRivalExtraInfo iRivalExtraInfo, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = c210200177j;
        this.l2 = iRoom;
        this.l3 = iRivalExtraInfo;
        this.s0 = str;
    }
}
