package Y;

import X.C1147760frf;
import X.C20878916gK;
import X.C936910aNa;
import android.os.SystemClock;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* loaded from: classes27.dex */
public class AObjectS1S0101100_32 implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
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

    public static final Object invoke$0(AObjectS1S0101100_32 aObjectS1S0101100_32, Object obj) {
        long j = aObjectS1S0101100_32.j2;
        List list = (List) aObjectS1S0101100_32.l0;
        int i = aObjectS1S0101100_32.i1;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        HashMap map = new HashMap();
        C1147760frf.LIZ(map);
        map.put("cost", String.valueOf(jUptimeMillis));
        map.put("from", String.valueOf(i));
        map.put("price_list", new JSONArray((Collection) list).toString());
        map.put("status", "0");
        C936910aNa.LJII("ttlive_recharge_query_pre_pay_cashier_info_all", 0, map);
        C20878916gK.LIZLLL("ttlive_recharge_query_pre_pay_cashier_info_all", map);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S0101100_32 aObjectS1S0101100_32, Object obj) {
        long j = aObjectS1S0101100_32.j2;
        List list = (List) aObjectS1S0101100_32.l0;
        int i = aObjectS1S0101100_32.i1;
        Throwable th = (Throwable) obj;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        HashMap map = new HashMap();
        map.put("cost", String.valueOf(jUptimeMillis));
        map.put("from", String.valueOf(i));
        map.put("price_list", new JSONArray((Collection) list).toString());
        map.put("status", ProfileManager.VERSION);
        C1147760frf.LIZ(map);
        if (th != null) {
            if (th instanceof ApiException) {
                map.put("error_code", String.valueOf(((ApiException) th).getErrorCode()));
            }
            map.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(th.getMessage()));
        }
        C936910aNa.LJII("ttlive_recharge_query_pre_pay_cashier_info_all", 1, map);
        C20878916gK.LIZLLL("ttlive_recharge_query_pre_pay_cashier_info_all", map);
        return Unit.INSTANCE;
    }

    public AObjectS1S0101100_32(int i, long j, List list, int i2) {
        this.$t = i2;
        this.j2 = j;
        this.l0 = list;
        this.i1 = i;
    }
}
