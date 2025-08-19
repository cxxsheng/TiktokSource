package X;

import Y.ACListenerS53S0100000_16;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guide.ui.MusicDiversionCanvasBanner;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1AjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191601AjD extends AbstractC2190221Agz {
    public final InterfaceC2190251Ah2 a;
    public final MusicDiversionCanvasBanner b;
    public final BulletCardView c;
    public final HunterContainerView d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2190221Agz
    public final void h2(AbstractC2190231Ah0 showInfo) {
        boolean z;
        String strLIZ;
        PageContext pageContextLJIILIIL;
        String str;
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        ILunaPayService iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaPayService.class));
        if (iLunaPayService != null && iLunaPayService.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.d.setVisibility(0);
            this.b.setVisibility(8);
            String str2 = "";
            if (this.d.getTag() == null) {
                HunterContainerView hunterContainerView = this.d;
                String strLIZ2 = C500380Jd3.LIZ();
                strLIZ2.toString();
                hunterContainerView.setTag(strLIZ2);
                InterfaceC2190251Ah2 interfaceC2190251Ah2 = this.a;
                if (interfaceC2190251Ah2 != null) {
                    Object tag = this.d.getTag();
                    if (!(tag instanceof String) || (str = (String) tag) == null) {
                        str = "";
                    }
                    interfaceC2190251Ah2.co(str, false);
                }
            }
            Object tag2 = this.d.getTag();
            if ((tag2 instanceof String) && tag2 != 0) {
                str2 = tag2;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Lazy<VipRefresher> lazy = VipRefresher.f;
            linkedHashMap.put("subscription", C2191661AjJ.LIZ().LJ());
            Lazy lazy2 = JSONUtil.LIZ;
            Lazy<UpsellInfoReresher> lazy3 = UpsellInfoReresher.c;
            linkedHashMap.put("upsells", JSONUtil.LIZJ(C2191671AjK.LIZ().b, ""));
            linkedHashMap.put("commerce_info", C2191661AjJ.LIZ().LIZLLL());
            linkedHashMap.put("show_mini_luna_guide_banner", Boolean.valueOf(VipQuitUtil.d.getValue().c));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            InterfaceC2190251Ah2 interfaceC2190251Ah22 = this.a;
            if (interfaceC2190251Ah22 != null && (pageContextLJIILIIL = interfaceC2190251Ah22.LJIILIIL()) != null) {
                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, miniLunaCommonParamsLIZ);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("purchase_id", str2);
            linkedHashMap.put("eventParams", mapBuilder);
            linkedHashMap.put("disableMiniDiversion", Long.valueOf(DisableMiniDiversion.LIZ()));
            HunterContainerView hunterContainerView2 = this.d;
            if ((hunterContainerView2 instanceof HunterContainerView) && hunterContainerView2 != null) {
                C21288818Ct.LIZ.getClass();
                C21289318Cy c21289318CyLIZIZ = C21288818Ct.LIZIZ().LIZIZ();
                if (c21289318CyLIZIZ != null && (strLIZ = c21289318CyLIZIZ.LIZ()) != null) {
                    Uri uri = Uri.parse(strLIZ);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, linkedHashMap, null, 959);
                    Uri uri2 = Uri.parse(strLIZ);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    C1678790tgA c1678790tgA = new C1678790tgA(uri2);
                    c1678790tgA.LIZIZ = true;
                    HunterConfig hunterConfig = new HunterConfig(null, null, c1678790tgA, null, false, null, null, 123);
                    hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0teJ
                        @Override // X.InterfaceC2322921FpX
                        public final Boolean LIZ(HunterContext newHunterContext) {
                            Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                            return null;
                        }

                        @Override // X.InterfaceC2322921FpX
                        public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                            Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                            Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                            return Boolean.FALSE;
                        }

                        @Override // X.InterfaceC2322921FpX
                        public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                            Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                            Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                            return Boolean.valueOf(Intrinsics.areEqual(oldHunterContext.LIZIZ, newHunterContext.LIZIZ));
                        }

                        @Override // X.InterfaceC2322921FpX
                        public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                            Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                            Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                            return Boolean.valueOf(Intrinsics.areEqual(oldHunterContext, newHunterContext));
                        }
                    };
                    HunterContainerView.bind$default(hunterContainerView2, uri, hunterDynamicData, hunterConfig, null, 8, null);
                }
            }
        } else {
            this.c.setVisibility(8);
            this.d.setVisibility(8);
            this.b.setVisibility(0);
            C2189971Aga c2189971AgaLIZ = C807740Vfd.LIZ();
            MusicDiversionCanvasBanner musicDiversionCanvasBanner = this.b;
            String strLJIIJ = c2189971AgaLIZ.LJIIJ();
            if (strLJIIJ == null) {
                strLJIIJ = "去下载";
            }
            String strLJIIL = c2189971AgaLIZ.LJIIL();
            if (strLJIIL == null) {
                strLJIIL = "下载汽水音乐，免费送 VIP";
            }
            String strLJIIJJI = c2189971AgaLIZ.LJIIJJI();
            if (strLJIIJJI == null) {
                strLJIIJJI = "畅听更多高品质歌曲";
            }
            musicDiversionCanvasBanner.bindData(new C1033520ctP(strLJIIJ, strLJIIL, strLJIIJJI));
            this.b.bindDiversionClick(new ACListenerS53S0100000_16(this, 170));
            InterfaceC2190251Ah2 interfaceC2190251Ah23 = this.a;
            if (interfaceC2190251Ah23 != null) {
                interfaceC2190251Ah23.rf();
            }
        }
        InterfaceC2190251Ah2 interfaceC2190251Ah24 = this.a;
        if (interfaceC2190251Ah24 != null) {
            interfaceC2190251Ah24.jS();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2191601AjD(InterfaceC2190251Ah2 interfaceC2190251Ah2, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC2190251Ah2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_8_res_0x7f0a2c8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (MusicDiversionCanvasBanner) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_5_res_0x7f0a6be4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (BulletCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_6_res_0x7f0a6be5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
