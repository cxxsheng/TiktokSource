package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565150qis {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Aweme aweme) {
        AwemeSplashInfo splashInfo;
        if (context == null) {
            return false;
        }
        AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
        if (awemeRawAd != null) {
            splashInfo = awemeRawAd.getSplashInfo();
        } else {
            splashInfo = null;
        }
        if (splashInfo != null && splashInfo.isEnableSplashOpen()) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIL = iAdRouterTaskFactoryService.LJIIL(aweme);
            c1554520qRjLJIIL.LIZ.LJI = 42;
            return iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIL, context).execute();
        }
        C1554520qRj c1554520qRjLJIIL2 = C1555220qSr.LIZ.LJIIL(aweme);
        c1554520qRjLJIIL2.LIZ.LJI = 42;
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(c1554520qRjLJIIL2);
        AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
        c1564850qiO.LIZ(adRouterHandlerDepend.LJJIIZ());
        c1564850qiO.LIZ(adRouterHandlerDepend.LJJIFFI());
        return c1564850qiO.LIZ.execute();
    }

    public static boolean LIZIZ(final Context context, final Aweme aweme, final String str, final Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (context == null || aweme == null || !CommonAdDataBaseUtils.LJJJ(aweme)) {
            return false;
        }
        AnonymousClass1980.onRawAdEvent(context, "splash_click", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, map, false));
        if (C143500Zy.LIZ) {
            AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
            return LIZ(context, aweme);
        }
        if (!CommonAdDataBaseUtils.LJJLIIJ(aweme)) {
            AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
        }
        if (!C934450aJc.LIZJ(context, aweme, null, 42, new InterfaceC934420aJZ() { // from class: X.0qit
            @Override // X.InterfaceC934420aJZ
            public final void LIZ() {
                AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
            }

            @Override // X.InterfaceC934420aJZ
            public final void LIZJ() {
                AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
            }

            @Override // X.InterfaceC934420aJZ
            public final void LIZIZ() {
                AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
                C1565150qis.LIZ(context, aweme);
            }
        })) {
            return LIZ(context, aweme);
        }
        return true;
    }
}
