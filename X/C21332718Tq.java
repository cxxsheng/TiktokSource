package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.commercialize.abtest.TopViewNonUIDownloadOrRequestAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21332718Tq implements InterfaceC1271930j5w {
    public static final C21332718Tq LIZ = new C21332718Tq();
    public static boolean LIZIZ;
    public static String LIZJ;
    public static InterfaceC1569450qpo LIZLLL;

    @Override // X.InterfaceC1271930j5w
    public final void LIZ() {
        LIZJ = null;
    }

    @Override // X.InterfaceC1271930j5w
    public final void LJIIL() {
        LIZIZ = true;
    }

    @Override // X.InterfaceC1271930j5w
    public final String LJI() {
        return LIZJ;
    }

    @Override // X.InterfaceC1271930j5w
    public final boolean LJIIJJI() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1271930j5w
    public final void LIZLLL() {
        SplashAdDataManagerSelector.LIZ.LIZLLL();
    }

    public final void LJIIZILJ() {
        SplashAdDataManagerSelector.LIZ.LJ();
    }

    @Override // X.InterfaceC1271930j5w
    public final String LJII() {
        C18U6 c18u6 = SplashStateMachine.LIZLLL.getValue().LIZ.LIZIZ.LJIIL;
        if (c18u6 != null) {
            return c18u6.LIZJ;
        }
        return null;
    }

    @Override // X.InterfaceC1271930j5w
    public final Aweme LJIIIIZZ(String str) {
        return SplashAdDataManagerSelector.LIZ.LJIILIIL(str, false);
    }

    public final String LJIILJJIL(JSONObject jSONObject) {
        return SplashAdDataManagerSelector.LIZ.LJIIJ(jSONObject);
    }

    @Override // X.InterfaceC1271930j5w
    public final String LIZJ(VideoUrlModel videoUrlModel) {
        String strLIZJ = SplashAdDataManagerSelector.LIZ.LIZJ(videoUrlModel);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    @Override // X.InterfaceC1271930j5w
    public final String LJ(AwemeRawAd awemeRawAd) {
        AwemeSplashInfo splashInfo;
        String str;
        if (awemeRawAd == null || (splashInfo = awemeRawAd.getSplashInfo()) == null || (str = splashInfo.splashLogExtra) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1271930j5w
    public final Long LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return SplashAdDataManagerSelector.LIZ.LIZIZ(str);
        }
        return null;
    }

    @Override // X.InterfaceC1271930j5w
    public final Integer LJIIJ(Aweme aweme) {
        int i;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            i = splashInfo.splashLoadType;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    @Override // X.InterfaceC1271930j5w
    public final Long LJIILIIL(AwemeRawAd awemeRawAd) {
        long j;
        AwemeSplashInfo splashInfo;
        if (awemeRawAd != null && (splashInfo = awemeRawAd.getSplashInfo()) != null) {
            j = splashInfo.splashCreateId;
        } else {
            j = 0;
        }
        return Long.valueOf(j);
    }

    public final void LJIILLIIL(List awesomeSplashAds) {
        Intrinsics.checkNotNullParameter(awesomeSplashAds, "awesomeSplashAds");
        if (!SplashAdInterceptorManager.LJI(awesomeSplashAds)) {
            SplashAdDataManagerSelector.LIZ.preload(awesomeSplashAds);
        }
    }

    @Override // X.InterfaceC1271930j5w
    public final void LJIIIZ(Context context) {
        if (!SplashAdInterceptorManager.LJIIIZ(false) || context == null) {
            return;
        }
        int iIntValue = ((Number) TopViewNonUIDownloadOrRequestAb.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                SplashAdServices.getSplashServiceV2().LJIJI();
                return;
            }
            return;
        }
        List<C18YD> list = C18W1.LIZIZ().LIZ;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C18YD> it = list.iterator();
        while (it.hasNext()) {
            String str = it.next().M;
            Intrinsics.checkNotNullExpressionValue(str, "getSplashAdId(...)");
            arrayList.add(str);
        }
        SplashAdDataManagerSelector.LIZ.LJIIZILJ(context, arrayList);
    }

    public final boolean LJIILL(String str, List<String> list) {
        return SplashAdDataManagerSelector.LIZ.LJIIIIZZ(str, list);
    }

    @Override // X.InterfaceC1271930j5w
    public final String LJFF(Boolean bool, String str, String str2, String str3) {
        String strLJIIJJI = SplashAdDataManagerSelector.LIZ.LJIIJJI(str, str2, str3, bool.booleanValue());
        if (strLJIIJJI == null) {
            return "";
        }
        return strLJIIJJI;
    }
}
