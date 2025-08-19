package Y;

import X.C19759612Cp;
import X.C1EWE;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.main.BaseMainHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class AObjectS749S0100000_39 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS749S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$3(AObjectS749S0100000_39 aObjectS749S0100000_39, Object obj, Object obj2) {
        ((EventMapBuilder) aObjectS749S0100000_39.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS749S0100000_39 aObjectS749S0100000_39, Object obj, Object obj2) {
        UIUtils.displayToast(((BaseMainHelper) aObjectS749S0100000_39.l0).LIZ, ((Integer) obj2).intValue(), 48);
        return null;
    }

    public static final Object invoke$2(AObjectS749S0100000_39 aObjectS749S0100000_39, Object obj, Object obj2) {
        UIUtils.displayToast(((BaseMainHelper) aObjectS749S0100000_39.l0).LIZ, ((Integer) obj2).intValue(), 48);
        return null;
    }

    public static final Object invoke$0(AObjectS749S0100000_39 aObjectS749S0100000_39, Object obj, Object obj2) {
        ((C19759612Cp) aObjectS749S0100000_39.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化时发送信道才能建立长链 sendSesult = ");
        sb.append(obj);
        sb.append(" msgID = ");
        sb.append((String) obj2);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        return null;
    }
}
