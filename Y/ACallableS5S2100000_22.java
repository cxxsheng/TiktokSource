package Y;

import X.C1007470cDO;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feelgood.FeelGoodApi;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public class ACallableS5S2100000_22 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS5S2100000_22 aCallableS5S2100000_22) {
        C1007470cDO c1007470cDO = new C1007470cDO();
        String str = aCallableS5S2100000_22.s0;
        Aweme aweme = (Aweme) aCallableS5S2100000_22.l2;
        String str2 = aCallableS5S2100000_22.s1;
        c1007470cDO.LIZLLL("enter_from", str);
        c1007470cDO.LIZLLL("group_id", aweme.getAid());
        c1007470cDO.LIZJ(aweme.authorUserId, "author_id");
        c1007470cDO.LIZLLL("function_name", str2);
        c1007470cDO.LIZ(aweme.getAwemeType(), "aweme_type");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_middle_status_click", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayControlMobHelper", "com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayControlMobHelper$mobLongPressMiddleStatusClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS5S2100000_22 aCallableS5S2100000_22) {
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), aCallableS5S2100000_22.s0);
        FeelGoodApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needInterceptor(false).build().create(FeelGoodApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        String str = aCallableS5S2100000_22.s1;
        Map<String, String> map = (Map) aCallableS5S2100000_22.l2;
        Intrinsics.checkNotNull(requestBodyCreate);
        return ((FeelGoodApi) objCreate).doPost(str, map, requestBodyCreate).execute();
    }

    public ACallableS5S2100000_22(String str, Object obj, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.s1 = str2;
    }
}
