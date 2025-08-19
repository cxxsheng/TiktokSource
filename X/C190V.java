package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiDataServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190V, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190V extends BaseProfilePageDelegate {
    public final Aweme LIZJ;
    public InterfaceC215114190j LIZLLL;
    public InterfaceC21506818zP LJ;

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZJ() {
        super.LIZJ();
        InterfaceC21506818zP interfaceC21506818zP = this.LJ;
        if (interfaceC21506818zP != null) {
            interfaceC21506818zP.destroy();
        }
        this.LJ = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJ() {
        InterfaceC21506818zP interfaceC21506818zP = this.LJ;
        if (interfaceC21506818zP != null) {
            interfaceC21506818zP.destroy();
        }
        this.LJ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIIZ() {
        int i;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        View viewRealView;
        ViewGroup viewGroupInvoke;
        Function0<ViewGroup> function0;
        final Activity activity = this.LIZ.LIZ;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
        if (awemeRawAdLIZIZ == null) {
            return;
        }
        AwemeAdData awemeAdData = awemeRawAdLIZIZ.adData;
        String logExtra = awemeRawAdLIZIZ.getLogExtra();
        StyleTemplate styleTemplate = awemeRawAdLIZIZ.styleTemplate;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "douyin_landpage";
        }
        String str = (String) callScope.getCallResult().value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Class<? extends InterfaceC1519340pWz>> mapU1 = LokiDataServiceImpl.LIZIZ().u1();
        MannorContextProviderFactory mannorContextProviderFactory = new MannorContextProviderFactory();
        if (activity != null) {
            mannorContextProviderFactory.LIZJ(InterfaceC21504018yx.class, new InterfaceC21504018yx() { // from class: X.197j
                @Override // X.InterfaceC21504018yx
                public final IMannorDownloadHandler LIZ(final ILokiBus lokiBus) {
                    Intrinsics.checkNotNullParameter(lokiBus, "lokiBus");
                    return CommercializeFeedServiceImpl.LJJJJZI().LJJII(AdDownloadServiceProvider.getIMPL().createBridgeDownloadHandler(activity, new JsDownloadListener() { // from class: X.197l
                        @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
                        public final void sendJsMsg(String str2, JSONObject jSONObject) {
                            ILokiBus iLokiBus = lokiBus;
                            Intrinsics.checkNotNull(str2);
                            iLokiBus.LIZIZ(new C21507818zZ(str2, null, null, jSONObject));
                        }
                    }));
                }
            });
        }
        C21510218zx c21510218zx = new C21510218zx(mapU1, mannorContextProviderFactory, null, 4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("value", awemeRawAdLIZIZ.getCreativeIdStr()), TuplesKt.to("rit", Integer.valueOf(awemeRawAdLIZIZ.getRit())), TuplesKt.to("container_type", "mannor"));
        Pair[] pairArr = new Pair[1];
        Pair[] pairArr2 = new Pair[1];
        C1569690qqC c1569690qqC = this.LIZ.LJIIIIZZ;
        if (c1569690qqC != null) {
            i = c1569690qqC.LIZIZ;
        } else {
            i = 0;
        }
        pairArr2[0] = TuplesKt.to("is_common_entrance", Integer.valueOf(i));
        pairArr[0] = TuplesKt.to("1271", MapsKt__MapsKt.mutableMapOf(pairArr2));
        InterfaceC215114190j interfaceC215114190jLIZJ = C21505118z8.LIZ.LIZJ(new C21505918zG(activity, awemeAdData, logExtra, styleTemplate, str, linkedHashMap, null, c21510218zx, mapMutableMapOf, null, null, MapsKt__MapsKt.mutableMapOf(pairArr), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("1271", new InterfaceC21504618z3() { // from class: X.190W
            @Override // X.InterfaceC21504618z3
            public final void LIZ(InterfaceC21506818zP interfaceC21506818zP) {
                C879220YUj.LIZJ(this, interfaceC21506818zP);
            }

            @Override // X.InterfaceC21504618z3
            public final void LIZIZ(InterfaceC21506818zP interfaceC21506818zP) {
                C879220YUj.LJIIJ(this, interfaceC21506818zP);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJII(InterfaceC21506818zP interfaceC21506818zP) {
                C879220YUj.LJII(this, interfaceC21506818zP);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJIIIIZZ(InterfaceC21506818zP interfaceC21506818zP) {
                C879220YUj.LJFF(this, interfaceC21506818zP);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJIIJ(InterfaceC21506818zP interfaceC21506818zP) {
                C879220YUj.LIZIZ(this, interfaceC21506818zP);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJ(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                C879220YUj.LJIIL(this, interfaceC21506818zP, jSONObject);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJFF(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                C879220YUj.LJI(this, interfaceC21506818zP, jSONObject);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJI(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                C879220YUj.LJIIIIZZ(this, interfaceC21506818zP, jSONObject);
            }

            @Override // X.InterfaceC21504618z3
            public final void LJIIIZ(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                C879220YUj.LJIIJJI(this, interfaceC21506818zP, jSONObject);
            }

            @Override // X.InterfaceC21504618z3
            public final void LIZLLL(InterfaceC21506818zP interfaceC21506818zP, String str2, JSONObject jSONObject) {
                C879220YUj.LIZ(this, interfaceC21506818zP, str2, jSONObject);
            }

            @Override // X.InterfaceC21504618z3
            public final void LIZJ(InterfaceC21506818zP mannorComponent, int i2, int i3, String str2, JSONObject extra) {
                int i4;
                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C879220YUj.LIZLLL(this, mannorComponent, extra);
                C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("landing_ad", "othershow_fail", AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZJ), "landing_button");
                C1569690qqC c1569690qqC2 = this.LIZ.LIZ.LJIIIIZZ;
                if (c1569690qqC2 != null) {
                    i4 = c1569690qqC2.LIZIZ;
                } else {
                    i4 = 0;
                }
                c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(i4), "is_common_entrance");
                c19818112ZcOnAdEventWithRefer.LJIIIZ();
            }
        })), null, null, false, 2078208));
        this.LIZLLL = interfaceC215114190jLIZJ;
        if (interfaceC215114190jLIZJ != null && (interfaceC21506818zPLIZLLL = interfaceC215114190jLIZJ.LIZLLL("1271")) != null) {
            this.LJ = interfaceC21506818zPLIZLLL;
            InterfaceC877700YOn interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ();
            if (interfaceC877700YOnLJIIJ == null || (viewRealView = interfaceC877700YOnLJIIJ.realView()) == null || (viewGroupInvoke = this.LIZ.LIZJ.invoke()) == null) {
                return;
            }
            C1569690qqC c1569690qqC2 = this.LIZ.LJIIIIZZ;
            if (c1569690qqC2 != null && c1569690qqC2.LIZIZ == 1 && ((function0 = c1569690qqC2.LIZJ) == null || (viewGroupInvoke = function0.invoke()) == null)) {
                return;
            }
            viewGroupInvoke.addView(viewRealView, new ViewGroup.LayoutParams(-1, -1));
            InterfaceC21506818zP interfaceC21506818zP = this.LJ;
            if (interfaceC21506818zP != null) {
                interfaceC21506818zP.render();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C190V(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LIZJ = AwemeService.LJIJI().LJIIJJI(String.valueOf(delegateModel.LIZIZ.getLong("ad_id")));
    }
}
