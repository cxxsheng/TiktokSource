package Y;

import X.C2265751DfW;
import X.C471180ISz;
import X.C800460VLl;
import X.C804190VZu;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.dislike.ab.FeedRightAreaZoomInV2;
import com.ss.android.ugc.aweme.experiment.FeedRightAreaZoomInAB;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class AObjectS28S0000000_19 implements Function0 {
    public final int $t;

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
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static final Object invoke$13(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.TRUE;
    }

    public static final Object invoke$2(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.FALSE;
    }

    public static final Object invoke$4(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.FALSE;
    }

    public static final Object invoke$5(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.TRUE;
    }

    public static final Object invoke$6(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.TRUE;
    }

    public static final Object invoke$7(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return Boolean.FALSE;
    }

    public static final Object invoke$11(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return new ArrayList();
    }

    public static final Object invoke$12(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        return new StringBuilder();
    }

    public AObjectS28S0000000_19(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        boolean z;
        if (C804190VZu.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$15(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        EventBusWrapper.post(new Object() { // from class: X.0UEP
        });
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS28S0000000_19 r2) {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = X.C800460VLl.LIZ()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L1e
            java.lang.String r2 = r0.getRegisterFrom()
            if (r2 == 0) goto L1e
            java.lang.String r0 = "hotsoon"
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r2, r0, r1)
            if (r0 != r1) goto L1e
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1e:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS28S0000000_19.invoke$1(Y.AObjectS28S0000000_19):java.lang.Object");
    }

    public static final Object invoke$8(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("AppLogAttribution", 1);
        boolean z = false;
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
            z = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("appLog_json_copy", false);
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$9(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("AppLogAttribution", 1);
        boolean z = false;
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
            z = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("appLog_attribution", false);
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$10(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        if (!C471180ISz.LIZJ() && !FeedRightAreaZoomInAB.LJ && !C2265751DfW.LIZIZ.LIZJ() && !FeedRightAreaZoomInV2.LIZLLL && !FeedLargeScreenAdaption.LIZJ()) {
            return new Pair(Float.valueOf(1.0f), Float.valueOf(1.0f));
        }
        return new Pair(Float.valueOf(1.25f), Float.valueOf(1.25f));
    }

    public static final Object invoke$14(AObjectS28S0000000_19 aObjectS28S0000000_19) {
        Iterator it = ((CopyOnWriteArrayList) C800460VLl.LIZ).iterator();
        while (it.hasNext()) {
            IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = (IAccountService.ILoginOrLogoutListener) it.next();
            AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
            AccountLoginConsumeSettings.LIZIZ("module_store_switch_logout_listener", iLoginOrLogoutListener.getListenerTag(), iLoginOrLogoutListener.getListenerParam().LIZ.toString(), new AObjectS499S0100000_19(iLoginOrLogoutListener, 18));
        }
        return null;
    }

    public AObjectS28S0000000_19(boolean z, int i) {
        this.$t = i;
    }
}
