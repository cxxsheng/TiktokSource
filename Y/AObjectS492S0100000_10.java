package Y;

import X.C0H3Y;
import X.C441820HEb;
import X.C441860HEf;
import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.router.RoutesConfig;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class AObjectS492S0100000_10 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        return new C441820HEb(new AObjectS492S0100000_10((C441860HEf) aObjectS492S0100000_10.l0, 7));
    }

    public static final Object invoke$0(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        RoutesConfig routesConfig = (RoutesConfig) aObjectS492S0100000_10.l0;
        routesConfig.withOtherSchemes(new String[]{"aweme", "sslocal", "http", "https", "snssdk392139"});
        return routesConfig;
    }

    public static final Object invoke$1(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        RoutesConfig routesConfig = (RoutesConfig) aObjectS492S0100000_10.l0;
        LegouBizServiceDefault.LJJIJLIJ().LJJIJIL();
        routesConfig.withOtherSchemes(new String[]{"aweme", "sslocal", "http", "https"});
        return routesConfig;
    }

    public static final Object invoke$2(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        RoutesConfig routesConfig = (RoutesConfig) aObjectS492S0100000_10.l0;
        routesConfig.withOtherSchemes(new String[]{"aweme", "sslocal", "http", "https"});
        return routesConfig;
    }

    public static final Object invoke$3(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        C441820HEb c441820HEb = (C441820HEb) aObjectS492S0100000_10.l0;
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        return new C0H3Y(INTERNAL_CONTENT_URI, new AObjectS735S0100000_10(c441820HEb, 1));
    }

    public static final Object invoke$4(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        C441820HEb c441820HEb = (C441820HEb) aObjectS492S0100000_10.l0;
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        return new C0H3Y(EXTERNAL_CONTENT_URI, new AObjectS735S0100000_10(c441820HEb, 0));
    }

    public static final Object invoke$5(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        C441860HEf c441860HEf = (C441860HEf) aObjectS492S0100000_10.l0;
        c441860HEf.getClass();
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ActivityStack.isAppBackGround()) {
            c441860HEf.LIZIZ.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS492S0100000_10 aObjectS492S0100000_10) {
        C441860HEf c441860HEf = (C441860HEf) aObjectS492S0100000_10.l0;
        c441860HEf.getClass();
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ActivityStack.isAppBackGround()) {
            c441860HEf.LIZIZ.invoke();
        }
        return Unit.INSTANCE;
    }

    public AObjectS492S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
