package X;

import Y.ACListenerS51S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585300Mqj extends C583180MnJ {
    public View b;
    public C585320Mql c;
    public final C585310Mqk d = new ECJsEventSubscriber() { // from class: X.0Mqk
        @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
        public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
            Object obj;
            Map map;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (this.LIZ.LJIILIIL().LJIJJ()) {
                Map<String, Object> params = jsEvent.getParams();
                Number number = null;
                if (params != null) {
                    obj = params.get("changedStyle");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty()) {
                    Object obj2 = map.get("bottom");
                    if (obj2 instanceof Number) {
                        number = (Number) obj2;
                    }
                    C585330Mqm c585330Mqm = new C585330Mqm(number);
                    InterfaceC585340Mqn interfaceC585340MqnLIZIZ = C585360Mqp.LIZIZ();
                    if (interfaceC585340MqnLIZIZ != null) {
                        interfaceC585340MqnLIZIZ.ne(c585330Mqm);
                    }
                }
            }
        }
    };
    public boolean e;

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LIZ() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onDestroy() {
        InterfaceC585340Mqn interfaceC585340MqnLIZIZ;
        ECEventCenter.unregisterJsEventSubscriber("ec.event.mallBackTopStyleChanged", this.d);
        C585320Mql c585320Mql = this.c;
        if (c585320Mql != null && (interfaceC585340MqnLIZIZ = C585360Mqp.LIZIZ()) != null) {
            interfaceC585340MqnLIZIZ.Tg(c585320Mql);
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ECMallFeed eCMallFeed = LJIILIIL().LIZLLL;
        if (eCMallFeed != null) {
            eCMallFeed.LJJJI(new ASListenerS7S0100000_14(this, 6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0Mql, X.0N66] */
    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout.LayoutParams layoutParams;
        C585330Mqm c585330MqmHO;
        Number number;
        FrameLayout.LayoutParams layoutParams2;
        boolean zLJIIJJI;
        IHybridHostABService hostAB;
        Boolean boolLJIIIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        ECEventCenter.registerJsEventSubscriber$default("ec.event.mallBackTopStyleChanged", this.d, LJIILIIL().LJIILLIIL(), 0L, null, 24, null);
        if (!LJIILIIL().LJIJI()) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (boolLJIIIZ = hostAB.LJIIIZ()) != null) {
                zLJIIJJI = boolLJIIIZ.booleanValue();
            } else {
                HybridAppInfoService.INSTANCE.getClass();
                zLJIIJJI = HybridAppInfoService.LJIIJJI();
            }
            if (zLJIIJJI) {
                return;
            }
        }
        if (LJIILIIL().LJIJI()) {
            ?? r1 = new C0N66() { // from class: X.0Mql
                @Override // X.C0N66
                public final void LIZ(C585330Mqm style) {
                    FrameLayout.LayoutParams layoutParams3;
                    Intrinsics.checkNotNullParameter(style, "style");
                    View view2 = this.LIZ.b;
                    ViewGroup.LayoutParams layoutParams4 = null;
                    if (view2 != null) {
                        layoutParams4 = view2.getLayoutParams();
                    }
                    if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                        C585300Mqj c585300Mqj = this.LIZ;
                        Number number2 = style.LIZ;
                        if (number2 != null) {
                            layoutParams3.bottomMargin = ECDensityUtil.INSTANCE.getDp(number2);
                            View view3 = c585300Mqj.b;
                            if (view3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
                            }
                        }
                    }
                }
            };
            InterfaceC585340Mqn interfaceC585340MqnLIZIZ = C585360Mqp.LIZIZ();
            if (interfaceC585340MqnLIZIZ != 0) {
                interfaceC585340MqnLIZIZ.ru(r1);
            }
            this.c = r1;
        }
        Context context = LJIIL().getContext();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            if (LJIILIIL().LJIJI()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e13, viewGroup, false);
                InterfaceC585340Mqn interfaceC585340MqnLIZIZ2 = C585360Mqp.LIZIZ();
                if (interfaceC585340MqnLIZIZ2 != null && (c585330MqmHO = interfaceC585340MqnLIZIZ2.hO()) != null && (number = c585330MqmHO.LIZ) != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.bottomMargin = ECDensityUtil.INSTANCE.getDp(number);
                    }
                }
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wza);
            }
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Map<String, Object> mapLJIILIIL = LJIILIIL().LJIILIIL();
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIL()) {
                    if (Intrinsics.areEqual(mapLJIILIIL.get("position_type"), "page")) {
                        ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                            layoutParams.bottomMargin = ECDensityUtil.INSTANCE.getDp(72);
                        }
                    }
                    if (Intrinsics.areEqual(mapLJIILIIL.get("big_font_enabled"), Boolean.TRUE)) {
                        BigFontAdapter.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 6);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS51S0100000_14(this, 17));
            }
        }
    }
}
