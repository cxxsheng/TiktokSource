package com.bytedance.android.livesdk.arch.container;

import X.AbstractC1622330sD6;
import X.AbstractC1941107cE;
import X.C078V;
import X.C078W;
import X.C079C;
import X.C1295704vQ;
import X.C1606520rnb;
import X.C1621630sBy;
import X.C1621880sCN;
import X.C1621900sCP;
import X.C1622030sCc;
import X.C1622160sCp;
import X.C1622200sCt;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1673506aA;
import X.C1808706vy;
import X.InterfaceC1358940lMH;
import X.InterfaceC1617180s4n;
import X.InterfaceC1621890sCO;
import X.InterfaceC1621920sCR;
import X.InterfaceC1621940sCT;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622170sCq;
import X.InterfaceC1702206en;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.ENABLE_DYNAMIC_TOOLBAR_BUTTON;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TbCompContentHelper implements InterfaceC1622170sCq {
    public final InterfaceC1621920sCR LIZ;
    public final InterfaceC1622060sCf LIZIZ;
    public final ViewGroup LIZJ;
    public final Map<ToolbarButton, View> LIZLLL = new HashMap();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 61));
    public InterfaceC1621940sCT LJI;

    @Override // X.InterfaceC1622170sCq
    public final void onDestroy() {
        this.LJ.clear();
        ((HashMap) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC1622170sCq
    public final void LIZ(C1622160sCp c1622160sCp) {
        this.LJI = c1622160sCp;
    }

    public static ViewGroup LIZLLL(AbstractC1622330sD6 abstractC1622330sD6) {
        ViewGroup viewGroup;
        View view = abstractC1622330sD6.LIZLLL;
        if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null || viewGroup.getTag(R.id._1gh_res_0x7f0ab2c5) == null) {
            return null;
        }
        return viewGroup;
    }

    public static ToolbarButton LJ(AbstractC1622330sD6 abstractC1622330sD6) {
        AbstractC1941107cE abstractC1941107cELIZJ = abstractC1622330sD6.LIZJ();
        if (abstractC1941107cELIZJ != null) {
            boolean z = false;
            boolean zLIZ = C079C.LIZ(abstractC1622330sD6.LIZ.getDataCenter(), false);
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = abstractC1622330sD6.LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.LJ()) {
                z = true;
            }
            return abstractC1941107cELIZJ.LJIIJJI(zLIZ, z);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    @Override // X.InterfaceC1622170sCq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.AbstractC1622330sD6 r14, final android.view.ViewGroup r15) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.arch.container.TbCompContentHelper.LIZIZ(X.0sD6, android.view.ViewGroup):void");
    }

    public TbCompContentHelper(InterfaceC1621920sCR interfaceC1621920sCR, InterfaceC1622060sCf interfaceC1622060sCf, ViewGroup viewGroup) {
        this.LIZ = interfaceC1621920sCR;
        this.LIZIZ = interfaceC1622060sCf;
        this.LIZJ = viewGroup;
    }

    public final View LIZJ(LayoutInflater layoutInflater, AbstractC1622330sD6 comp, ViewGroup viewGroup, InterfaceC1358940lMH content) {
        InterfaceC1617180s4n tbPreloadInPlayFragmentManager;
        View viewTryNitaInflate;
        boolean z;
        int i;
        float f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        Intrinsics.checkNotNullParameter(comp, "comp");
        Intrinsics.checkNotNullParameter(content, "content");
        ToolbarButton toolbarButtonLJ = LJ(comp);
        if (toolbarButtonLJ == null) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("创建view失败，configToView toolbarBtn为空");
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("创建view失败，configToView toolbarBtn为空");
                c1622230sCw.LIZJ = true;
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
            return null;
        }
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null) {
            tbPreloadInPlayFragmentManager = iToolbarService.getTbPreloadInPlayFragmentManager(comp.LIZ.getDataCenter());
        } else {
            tbPreloadInPlayFragmentManager = null;
        }
        Boolean fixAddViewError = C1622200sCt.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(fixAddViewError, "fixAddViewError");
        if (!fixAddViewError.booleanValue()) {
            viewTryNitaInflate = (View) ((HashMap) this.LIZLLL).get(toolbarButtonLJ);
        } else {
            viewTryNitaInflate = null;
        }
        if (C1622030sCc.LIZ() && tbPreloadInPlayFragmentManager != null) {
            if (comp.LIZJ() != null) {
                viewTryNitaInflate = tbPreloadInPlayFragmentManager.lW(toolbarButtonLJ);
                if (viewTryNitaInflate != null && viewTryNitaInflate.getParent() != null && (viewTryNitaInflate.getParent() instanceof ViewGroup)) {
                    ViewParent parent = viewTryNitaInflate.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewTryNitaInflate);
                    C1606520rnb c1606520rnb = (C1606520rnb) this.LJFF.getValue();
                    if (c1606520rnb != null) {
                        c1606520rnb.LIZJ(C1621900sCP.LIZ(comp, "预加载组件，从原来的预加载容器中移除view"));
                    }
                    z = true;
                }
            } else {
                viewTryNitaInflate = null;
            }
            z = false;
            if (viewTryNitaInflate == null) {
                viewTryNitaInflate = (View) ((HashMap) this.LIZLLL).get(toolbarButtonLJ);
            }
        } else {
            z = false;
            if (viewTryNitaInflate == null && fixAddViewError.booleanValue()) {
                viewTryNitaInflate = (View) ((HashMap) this.LIZLLL).get(toolbarButtonLJ);
            }
        }
        int iIntValue = content.LIZ(Unit.INSTANCE).intValue();
        boolean zLIZ = C079C.LIZ(comp.LIZ.getDataCenter(), false);
        boolean zLIZJ = C079C.LIZJ(comp.LIZ.getDataCenter(), true);
        if (viewTryNitaInflate == null) {
            String strName = toolbarButtonLJ.name();
            ILiveExperienceProxyService iLiveExperienceProxyService = (ILiveExperienceProxyService) ServiceManager.getService(ILiveExperienceProxyService.class);
            if (iLiveExperienceProxyService != null) {
                Activity activityLIZ = C1295704vQ.LIZ(comp.LIZ.getContext());
                i = R.layout.__res_0x7f0d42ef;
                viewTryNitaInflate = iLiveExperienceProxyService.tryNitaInflate(strName, iIntValue, strName, activityLIZ, viewGroup, false, layoutInflater);
            } else {
                i = R.layout.__res_0x7f0d42ef;
                viewTryNitaInflate = null;
            }
            if (C1808706vy.LIZIZ(Boolean.valueOf(zLIZ)) && viewTryNitaInflate != null && (layoutParams = viewTryNitaInflate.getLayoutParams()) != null && (i2 = layoutParams.width) == layoutParams.height && i2 == C1621630sBy.LIZJ(36.0f)) {
                UIUtils.setLayoutParams(viewTryNitaInflate, C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f));
            }
            Boolean optViewCache = C1622200sCt.LIZJ;
            Intrinsics.checkNotNullExpressionValue(optViewCache, "optViewCache");
            if (!optViewCache.booleanValue() && iIntValue == i && toolbarButtonLJ != ToolbarButton.VS_ACTIVITY_ONE) {
                ((HashMap) this.LIZLLL).put(toolbarButtonLJ, viewTryNitaInflate);
            }
        } else {
            i = R.layout.__res_0x7f0d42ef;
        }
        if (!z) {
            if (iIntValue == i && viewTryNitaInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewTryNitaInflate, R.id.icon)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(toolbarButtonLJ.getDrawableUnfolded());
            }
            if (toolbarButtonLJ.isPureText()) {
                if (viewTryNitaInflate != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewTryNitaInflate, R.id.tv_content);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                String strLJI = toolbarButtonLJ.extended().LJI();
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && !TextUtils.isEmpty(strLJI)) {
                    LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LIZJ(36.0f));
                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    textView.setPadding(0, 0, 0, 0);
                    textView.setText(strLJI);
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                }
            }
            if (viewTryNitaInflate != null) {
                C078V c078vLJFF = C1673506aA.LJFF();
                if ((c078vLJFF instanceof C078V) && c078vLJFF != null && ENABLE_DYNAMIC_TOOLBAR_BUTTON.INSTANCE.getValue().booleanValue()) {
                    C078W c078wLJIILIIL = c078vLJFF.LJIILIIL(toolbarButtonLJ);
                    if (c078wLJIILIIL instanceof InterfaceC1702206en) {
                        InterfaceC1702206en interfaceC1702206en = (InterfaceC1702206en) c078wLJIILIIL;
                        Maybe<String> title = interfaceC1702206en.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                        this.LJ.add(title.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS911S0100000_27(viewTryNitaInflate, 1), 99)));
                        Maybe<Drawable> icon = interfaceC1702206en.getIcon();
                        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                        this.LJ.add(icon.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(viewTryNitaInflate, 129), 99)));
                    }
                }
                viewTryNitaInflate.setTag(toolbarButtonLJ);
                viewTryNitaInflate.setVisibility(8);
            }
        }
        boolean zLIZJ2 = VSMediaUIConfigHelper.LIZJ(comp.LIZ.getDataCenter());
        if (zLIZJ2) {
            f = 16.0f;
        } else {
            f = 14.0f;
        }
        if ((!zLIZJ) && !zLIZ) {
            UIUtils.updateLayoutMargin(viewTryNitaInflate, C1621630sBy.LIZJ(f), -3, 0, -3);
        } else if (zLIZJ2 && viewTryNitaInflate != null && LayoutParamExtensionsKt.LJFF(viewTryNitaInflate) == C1621630sBy.LIZJ(f)) {
            UIUtils.updateLayoutMargin(viewTryNitaInflate, C1621630sBy.LIZJ(8.0f), -3, 0, -3);
        }
        LiveAccessibilityHelper.LJI(toolbarButtonLJ, viewTryNitaInflate);
        if (viewTryNitaInflate != null) {
            InterfaceC1621920sCR interfaceC1621920sCR = this.LIZ;
            if (interfaceC1621920sCR != null) {
                interfaceC1621920sCR.putView2ToolbarManager(toolbarButtonLJ, viewTryNitaInflate);
            }
            Boolean optViewCache2 = C1622200sCt.LIZJ;
            Intrinsics.checkNotNullExpressionValue(optViewCache2, "optViewCache");
            if (!optViewCache2.booleanValue()) {
                ((HashMap) this.LIZLLL).put(toolbarButtonLJ, viewTryNitaInflate);
            }
        }
        return viewTryNitaInflate;
    }
}
