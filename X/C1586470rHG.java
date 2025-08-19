package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_LIGHT_FEEDBACK_ENABLE;
import com.bytedance.android.livesdk.feedback.light.LightPublicScreenFeedbackWidget;
import com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService;
import com.bytedance.android.livesdk.interactivity.api.IPSContainerService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.PublicScreenBottomWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586470rHG implements InterfaceC1578960r59 {
    public ViewGroup LIZIZ;
    public FrameLayout LIZJ;
    public FrameLayout LIZLLL;
    public FrameLayout LJ;
    public FrameLayout LJFF;
    public FrameLayout LJI;
    public final PublicScreenAreaPageType LIZ = PublicScreenAreaPageType.PublicScreen;
    public final String LJII = "公屏";

    @Override // X.InterfaceC1578960r59
    public final String LLLZI() {
        return this.LJII;
    }

    @Override // X.InterfaceC1578960r59
    public final PublicScreenAreaPageType getPageType() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLLLIL() {
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("public screen page, onSwitchToOtherPage");
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLLZLLLI() {
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("public screen page, onSwitchToCurrentPage");
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLZIL(InterfaceC1586480rHH bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("public screen page, onViewRemoved");
    }

    @Override // X.InterfaceC1578960r59
    public final View LLLZ(InterfaceC1586480rHH bridge) throws Throwable {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("public screen page, createView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(bridge.getActivity()), R.layout.__res_0x7f0d4197, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        this.LIZJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u5g);
        this.LIZLLL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.als);
        this.LJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u_q_res_0x7f0a8bc1);
        this.LJFF = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.org);
        this.LJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_x_res_0x7f0a0c61);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLZIIL(InterfaceC1586480rHH bridge) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("public screen page, onViewCreated");
        FrameLayout frameLayout3 = this.LIZJ;
        if (frameLayout3 != null) {
            Class<? extends LiveRecyclableWidget> textWidget = ((IPublicScreenService) ServiceManager.LJIIJ(IPublicScreenService.class)).getTextWidget(bridge.getDataCenter());
            LiveTetris liveTetrisLIZ = bridge.LIZ();
            if (liveTetrisLIZ != null) {
                liveTetrisLIZ.LJJIL(frameLayout3, textWidget, WidgetFrameworkOptHelper.LIZ(), WidgetFrameworkOptHelper.LIZ(), null);
            }
        }
        if (C07Y3.LIZJ(null) && (frameLayout2 = this.LIZLLL) != null) {
            bridge.LIZ().LJJIL(frameLayout2, ((IAnchorAsrService) ServiceManager.LJIIJ(IAnchorAsrService.class)).getAnchorAsrHintWidget(), WidgetFrameworkOptHelper.LIZ(), WidgetFrameworkOptHelper.LIZ(), null);
        }
        FrameLayout frameLayout4 = this.LJ;
        if (frameLayout4 != null) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LJIIJJI(bridge.getDataCenter())) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
            } else if (!C1576630r1O.LIZ && !C1576610r1M.LIZ) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
            } else {
                UtilityKotlinExtentionsKt.LJIL(frameLayout4);
                LiveTetris liveTetrisLIZ2 = bridge.LIZ();
                if (liveTetrisLIZ2 != null) {
                    Class<? extends Widget> quickCommentWidgetClass = ((IQuickCommentService) ServiceManager.LJIIJ(IQuickCommentService.class)).getQuickCommentWidgetClass();
                    Boolean value = InterfaceC1698006e7.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    liveTetrisLIZ2.LJJIL(frameLayout4, quickCommentWidgetClass, value.booleanValue(), false, null);
                }
            }
        }
        FrameLayout frameLayout5 = this.LJFF;
        if (frameLayout5 != null) {
            Boolean value2 = LIVE_LIGHT_FEEDBACK_ENABLE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            if (value2.booleanValue()) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout5);
                LiveTetris liveTetrisLIZ3 = bridge.LIZ();
                if (liveTetrisLIZ3 != null) {
                    liveTetrisLIZ3.LJJIL(frameLayout5, LightPublicScreenFeedbackWidget.class, true, false, null);
                }
            } else {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout5);
            }
        }
        if (C0ZW6.LIZ.getValue().booleanValue() && (frameLayout = this.LJI) != null) {
            C1641106Ny.f.getClass();
            C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(null);
            if (c1641106NyLIZ != null) {
                Map<InterfaceC15989067s, InterfaceC1939807c1> value3 = c1641106NyLIZ.bl1().getValue();
                PublicScreenBottomWidget publicScreenBottomWidget = PublicScreenBottomWidget.INSTANCE;
                if (!value3.containsKey(publicScreenBottomWidget) && ServiceManager.getService(IPSContainerService.class) != null) {
                    Object objLJFF = bridge.LIZ().LJJIL(frameLayout, ((IPSContainerService) ServiceManager.LJIIJ(IPSContainerService.class)).getPublicScreenBottomPlaceHolder(), true, false, null).LJFF(InterfaceC1939807c1.class);
                    if (objLJFF != null) {
                        c1641106NyLIZ.bl1().setValue(MapsKt__MapsKt.plus(value3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(publicScreenBottomWidget, objLJFF))));
                    }
                }
            }
        }
    }
}
