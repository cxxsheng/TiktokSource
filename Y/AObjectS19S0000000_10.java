package Y;

import X.C0HEY;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class AObjectS19S0000000_10 implements Function0 {
    public final int $t;

    public static final Object invoke$5(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return "com.ss.android.ugc.aweme.fileprovider";
    }

    public static final Object invoke$7(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return Json.gson_delegate$lambda$0();
    }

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
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$2(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return Boolean.FALSE;
    }

    public static final Object invoke$4(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return Boolean.FALSE;
    }

    public AObjectS19S0000000_10(int i) {
        this.$t = i;
    }

    public static final Object invoke$8(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        return new C0HEY();
    }

    public static final Object invoke$1(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static final Object invoke$6(AObjectS19S0000000_10 aObjectS19S0000000_10) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getHostApplication().getPackageName());
        sb.append(".fileprovider");
        return StringBuilderCache.release(sb);
    }
}
