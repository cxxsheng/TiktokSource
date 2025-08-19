package com.bytedance.android.anniex.lite.container;

import X.AbstractC1535220pwb;
import X.AbstractC1539970q4G;
import X.C1535200pwZ;
import X.C1535480px1;
import X.C1535560px9;
import X.C1535570pxA;
import X.C1539500q3V;
import X.C1539940q4D;
import X.C1539980q4H;
import X.C1540080q4R;
import X.C184M;
import X.C184N;
import X.C184O;
import X.C184S;
import X.C362790E4c;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.container.popup.AnnieXLynxViewNestedScrollUtil;
import com.bytedance.android.anniex.container.popup.PopupCloseType;
import com.bytedance.android.anniex.container.popup.SheetBaseDialog;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.container.view.RadiusFrameLayout;
import com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.schema.param.GravityType;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.PercentParam;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AnnieXFlowPopupContainer extends AnnieXLiteContainer implements IPopupContainer {
    public int A;
    public int B;
    public int C;
    public final FragmentActivity a;
    public final boolean b;
    public final boolean c;
    public AbstractC1539970q4G d;
    public DialogFragment e;
    public View f;
    public Dialog g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5275m;
    public final Lazy n;
    public C1535560px9 o;
    public int p;
    public Integer q;
    public int r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f5276t;
    public int u;
    public FrameLayout v;
    public final C1539500q3V w;
    public Boolean x;
    public int y;
    public View z;

    @Override // X.InterfaceC1498490ozM
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1498500ozN
    public final void LJ(boolean z) {
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final String getViewType() {
        return "popup";
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS
    public final void observerKeyboardStatusChange() {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityCreated(Bundle bundle) {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onPause() {
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final Scenes getScenes() {
        return Scenes.PopupFragment;
    }

    public final boolean LJIJJLI() {
        return C362790E4c.LIZ(this.a);
    }

    public final C1539940q4D LJIIZILJ() {
        return (C1539940q4D) this.f5275m.getValue();
    }

    public final C1535570pxA LJIJ() {
        return (C1535570pxA) this.n.getValue();
    }

    @Override // X.InterfaceC1535680pxL
    public final void onResume() {
        enterForeground();
        if (AnnieXContainerManager.LJ(this)) {
            onVisibleChange(true, Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStop() {
        enterBackground();
        onVisibleChange(false, Boolean.TRUE);
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final Integer LJIIJJI() {
        SheetBaseDialog sheetBaseDialog;
        Integer collapsedPxHeight;
        Dialog dialog = this.g;
        if (!(dialog instanceof SheetBaseDialog) || (sheetBaseDialog = (SheetBaseDialog) dialog) == null || (collapsedPxHeight = sheetBaseDialog.getCollapsedPxHeight()) == null) {
            return this.q;
        }
        return collapsedPxHeight;
    }

    public final void LJIJI() {
        Window window;
        Window window2;
        Dialog dialog = this.g;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Dialog dialog2 = this.g;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
    }

    public final boolean LJJ() {
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ == null || c1539940q4DLJIIZILJ.LJIIL() <= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
        try {
            LJJIFFI();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer", "ost", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJIJJ() {
        int iLJ;
        if (this.b || this.c) {
            return false;
        }
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null && c1539940q4DLJIIZILJ.LJIL()) {
            C1539940q4D c1539940q4DLJIIZILJ2 = LJIIZILJ();
            if (c1539940q4DLJIIZILJ2 == null || !c1539940q4DLJIIZILJ2.LJJI()) {
                return false;
            }
        } else {
            C1539940q4D c1539940q4DLJIIZILJ3 = LJIIZILJ();
            if (c1539940q4DLJIIZILJ3 != null) {
                iLJ = c1539940q4DLJIIZILJ3.LJ();
            } else {
                iLJ = 0;
            }
            if (RangesKt___RangesKt.coerceAtMost(iLJ / 100.0f, 1.0f) < 1.0f) {
                return false;
            }
        }
        return true;
    }

    public final void LJJI() {
        Window window;
        Window window2;
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null) {
            Dialog dialog = this.g;
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
            }
            Dialog dialog2 = this.g;
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setDimAmount(c1539940q4DLJIIZILJ.LJIIL());
            }
        }
    }

    public final void LJJIFFI() {
        C1539940q4D c1539940q4DLJIIZILJ;
        PopupType value;
        Dialog dialog = this.g;
        if (dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        Boolean bool = this.x;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && window != null && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            BooleanParam booleanParam = c1539940q4DLJIIZILJ.LJJI;
            if (booleanParam != null && Intrinsics.areEqual(booleanParam.getValue(), bool2)) {
                ResUtil.INSTANCE.getClass();
                if (ResUtil.LJ().getConfiguration().orientation == 2) {
                    attributes.windowAnimations = R.style.__res_0x7f12060a;
                } else {
                    C1540080q4R c1540080q4R = c1539940q4DLJIIZILJ.LJJIII;
                    if (c1540080q4R != null) {
                        value = c1540080q4R.getValue();
                    } else {
                        value = null;
                    }
                    if (value == PopupType.RIGHT) {
                        attributes.windowAnimations = R.style.__res_0x7f12060a;
                    } else {
                        attributes.windowAnimations = R.style.__res_0x7f12060c;
                    }
                }
            }
            window.setAttributes(attributes);
        }
        if (this.x == null) {
            this.x = bool2;
        }
    }

    public final void LJIILLIIL() {
        C1539940q4D c1539940q4DLJIIZILJ;
        if (IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch() && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null) {
            if (c1539940q4DLJIIZILJ.LJIJJ() > 0) {
                ResUtil resUtil = ResUtil.INSTANCE;
                resUtil.getClass();
                int iLIZ = ResUtil.LIZ(375.0f);
                c1539940q4DLJIIZILJ.LJJIJ((int) resUtil.px2Dp((int) ((c1539940q4DLJIIZILJ.LJIJJ() * iLIZ) / 375.0d)));
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adaptVoSizeParamOnPadOrFoldScreen: rateHeight: ");
                sb.append(c1539940q4DLJIIZILJ.LJIJJ());
                sb.append("; containerWidth: ");
                sb.append(iLIZ);
                sb.append("; this.height1: ");
                sb.append(c1539940q4DLJIIZILJ.LIZLLL());
                hybridLogger.i("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
            }
            if (c1539940q4DLJIIZILJ.LJ() > 0 && this.b) {
                ResUtil resUtil2 = ResUtil.INSTANCE;
                resUtil2.getClass();
                c1539940q4DLJIIZILJ.LJJIJ((int) resUtil2.px2Dp((int) (ResUtil.LIZ(700.0f) * (c1539940q4DLJIIZILJ.LJ() / 100.0f))));
            }
        }
    }

    public final void LJJIIJ() {
        C1539940q4D c1539940q4DLJIIZILJ;
        int iIntValue;
        int iIntValue2;
        double dLIZLLL;
        int iLIZLLL;
        if (this.c && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null) {
            BooleanParam booleanParam = c1539940q4DLJIIZILJ.LJJIFFI;
            if (booleanParam != null && Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                return;
            }
            ISchemaData schemaData = getSchemaData();
            if (schemaData != null) {
                Integer value = new IntegerParam(schemaData, "margin_bottom", 0).getValue();
                if (value != null) {
                    iIntValue2 = value.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer value2 = new IntegerParam(schemaData, "margin_right", 0).getValue();
                if (value2 != null) {
                    iIntValue = value2.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
                iIntValue2 = 0;
            }
            if (!IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                dLIZLLL = c1539940q4DLJIIZILJ.LIZLLL() * (375.0d / c1539940q4DLJIIZILJ.LJJII());
            } else {
                LJIILLIIL();
                dLIZLLL = c1539940q4DLJIIZILJ.LIZLLL();
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width: ");
            sb.append(c1539940q4DLJIIZILJ.LJJII());
            sb.append(";  height: ");
            sb.append(c1539940q4DLJIIZILJ.LIZLLL());
            sb.append("; isLandscape: ");
            sb.append(LJIJJLI());
            hybridLogger.e("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
            if (LJIJJLI()) {
                ResUtil resUtil = ResUtil.INSTANCE;
                FragmentActivity fragmentActivity = this.a;
                resUtil.getClass();
                iLIZLLL = ResUtil.LIZLLL(fragmentActivity);
            } else {
                ResUtil resUtil2 = ResUtil.INSTANCE;
                FragmentActivity fragmentActivity2 = this.a;
                resUtil2.getClass();
                iLIZLLL = ResUtil.LIZJ(fragmentActivity2).widthPixels;
            }
            int iLIZLLL2 = -1;
            if (ResUtil.INSTANCE.px2Dp(iLIZLLL) <= 395.0f) {
                if (!LJIJJLI()) {
                    c1539940q4DLJIIZILJ.LJJIJL(-1);
                } else {
                    c1539940q4DLJIIZILJ.LJJIJ(-1);
                }
                BooleanParam booleanParam2 = c1539940q4DLJIIZILJ.LJJII;
                if (booleanParam2 != null && Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) {
                    AbstractC1539970q4G abstractC1539970q4G = this.d;
                    AbstractC1539970q4G abstractC1539970q4G2 = null;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    abstractC1539970q4G.LJFF(MapsKt__MapsKt.emptyMap());
                    AbstractC1539970q4G abstractC1539970q4G3 = this.d;
                    if (abstractC1539970q4G3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                    } else {
                        abstractC1539970q4G2 = abstractC1539970q4G3;
                    }
                    Integer numLJFF = abstractC1539970q4G2.LJFF(MapsKt__MapsKt.emptyMap());
                    if (numLJFF != null) {
                        numLJFF.intValue();
                        c1539940q4DLJIIZILJ.LJJIJ((int) (r6.px2Dp(numLJFF.intValue()) + 0.5d));
                        c1539940q4DLJIIZILJ.LJJIJIIJIL(0);
                        c1539940q4DLJIIZILJ.LJJIJIL(0);
                    }
                }
                c1539940q4DLJIIZILJ.LJIJJ = new IntegerParam(0);
                c1539940q4DLJIIZILJ.LJIJJLI = new IntegerParam(0);
            } else {
                c1539940q4DLJIIZILJ.LJJIJL(375);
                BooleanParam booleanParam3 = c1539940q4DLJIIZILJ.LJIIZILJ;
                if ((booleanParam3 == null || !Intrinsics.areEqual(booleanParam3.getValue(), Boolean.TRUE)) && !IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                    if (0.0d < dLIZLLL && dLIZLLL < 480.0d) {
                        iLIZLLL2 = c1539940q4DLJIIZILJ.LIZLLL();
                    } else if (!LJIJJLI()) {
                        iLIZLLL2 = 700;
                    }
                    c1539940q4DLJIIZILJ.LJJIJ(iLIZLLL2);
                }
                c1539940q4DLJIIZILJ.LJIJJ = new IntegerParam(Integer.valueOf(iIntValue2));
                c1539940q4DLJIIZILJ.LJIJJLI = new IntegerParam(Integer.valueOf(iIntValue));
            }
            c1539940q4DLJIIZILJ.LJJJJLI = new PercentParam(0);
            c1539940q4DLJIIZILJ.LJIIIZ = new PercentParam(0);
        }
    }

    public final void LJJIIJZLJL() {
        C1539940q4D c1539940q4DLJIIZILJ;
        double dLIZLLL;
        int i;
        if (this.b && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null) {
            BooleanParam booleanParam = c1539940q4DLJIIZILJ.LJJIFFI;
            if (booleanParam != null && Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                return;
            }
            if (!IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                dLIZLLL = c1539940q4DLJIIZILJ.LIZLLL() * (375.0d / c1539940q4DLJIIZILJ.LJJII());
            } else {
                LJIILLIIL();
                dLIZLLL = c1539940q4DLJIIZILJ.LIZLLL();
            }
            c1539940q4DLJIIZILJ.LJJIJL(375);
            BooleanParam booleanParam2 = c1539940q4DLJIIZILJ.LJJII;
            if (booleanParam2 != null && Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) {
                if (LJIJJLI()) {
                    c1539940q4DLJIIZILJ.LJJIJ((int) ResUtil.INSTANCE.px2Dp((int) ((r2.getScreenHeight() * 2) / 3.0f)));
                } else {
                    AbstractC1539970q4G abstractC1539970q4G = this.d;
                    Boolean value = null;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    Pair[] pairArr = new Pair[2];
                    BooleanParam booleanParam3 = c1539940q4DLJIIZILJ.LJJII;
                    if (booleanParam3 != null) {
                        value = booleanParam3.getValue();
                    }
                    pairArr[0] = TuplesKt.to("pad_use_player_bottom_height", String.valueOf(value));
                    pairArr[1] = TuplesKt.to("margin_bottom", Integer.valueOf(c1539940q4DLJIIZILJ.LJIIJ()));
                    if (abstractC1539970q4G.LJFF(MapsKt__MapsKt.mapOf(pairArr)) != null) {
                        c1539940q4DLJIIZILJ.LJJIJ((int) (ResUtil.INSTANCE.px2Dp(r0.intValue()) + 0.5d));
                        c1539940q4DLJIIZILJ.LJJIJIIJIL(0);
                        c1539940q4DLJIIZILJ.LJJIJIL(0);
                    }
                }
            } else {
                BooleanParam booleanParam4 = c1539940q4DLJIIZILJ.LJIIZILJ;
                if ((booleanParam4 == null || !Intrinsics.areEqual(booleanParam4.getValue(), Boolean.TRUE)) && !IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                    if (0.0d < dLIZLLL && dLIZLLL < 480.0d) {
                        i = (int) dLIZLLL;
                    } else if (LJIJJLI()) {
                        i = -1;
                    } else {
                        i = 700;
                    }
                    c1539940q4DLJIIZILJ.LJJIJ(i);
                }
            }
            c1539940q4DLJIIZILJ.LJJJJLI = new PercentParam(0);
            c1539940q4DLJIIZILJ.LJIIIZ = new PercentParam(0);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LIZLLL(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJII(boolean z) {
        this.l = z;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIIIZ(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIILIIL(DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.e = dialogFragment;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIIL(AbstractC1539970q4G popupComponent) {
        Intrinsics.checkNotNullParameter(popupComponent, "popupComponent");
        this.d = popupComponent;
        setUiComponent(popupComponent);
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIIIIZZ(String titleBarBgColor) {
        Intrinsics.checkNotNullParameter(titleBarBgColor, "titleBarBgColor");
        C1535560px9 c1535560px9 = this.o;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJ(titleBarBgColor);
        return true;
    }

    @Override // X.InterfaceC1498490ozM
    public final void LJIIJ(boolean z) {
        C1535560px9 c1535560px9 = null;
        if (z) {
            C1535560px9 c1535560px92 = this.o;
            if (c1535560px92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            } else {
                c1535560px9 = c1535560px92;
            }
            c1535560px9.LJIIJJI();
            return;
        }
        C1535560px9 c1535560px93 = this.o;
        if (c1535560px93 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
        } else {
            c1535560px9 = c1535560px93;
        }
        c1535560px9.LIZ();
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIILL(String titleColor) {
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        C1535560px9 c1535560px9 = this.o;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJIIJ(titleColor);
        return true;
    }

    public final void LJIL(int i) throws JSONException {
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            sendEvent(new IEvent(jSONObject) { // from class: X.0q4L
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "H5_halfFullStatusChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer", "senhalfusta", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownClose(boolean z) {
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null) {
            c1539940q4DLJIIZILJ.LJJIIZ = new BooleanParam(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownHeight(int i) {
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null) {
            c1539940q4DLJIIZILJ.LJJIIJ = new IntegerParam(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusBarBgColor(String statusBarBgColor) {
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        C1535560px9 c1535560px9 = this.o;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJI(statusBarBgColor);
        return true;
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusFontMode(String statusFontMode) {
        Intrinsics.checkNotNullParameter(statusFontMode, "statusFontMode");
        C1535560px9 c1535560px9 = this.o;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJIIIIZZ(statusFontMode);
        return true;
    }

    @Override // X.InterfaceC1498490ozM
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        C1535560px9 c1535560px9 = this.o;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJIIIZ(title);
    }

    @Override // X.InterfaceC1535680pxL
    public final void setUserVisibleHint(boolean z) {
        if (z && getContainerVisible()) {
            setContainerVisible(false);
        }
        onVisibleChange(z, Boolean.FALSE);
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void onShow(DialogInterface dialogInterface) {
        Dialog dialog;
        Window window;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onShow: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
        if (LJIJJLI() && (dialog = this.g) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0q3V] */
    public AnnieXFlowPopupContainer(C1535480px1 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        FragmentActivity fragmentActivity = builder.LJIIJ;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentActivity");
            fragmentActivity = null;
        }
        this.a = fragmentActivity;
        this.b = AnnieXRuntime.LIZIZ().LJFF();
        this.c = AnnieXRuntime.LIZIZ().LJ();
        this.h = ViewCompat.MEASURED_STATE_MASK;
        this.j = true;
        this.k = true;
        this.l = true;
        this.f5275m = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 37));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 38));
        this.p = 400;
        this.r = -1;
        this.u = -1;
        this.w = new AbstractC1535220pwb() { // from class: X.0q3V
            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                final AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                final View kitView = annieXFlowPopupContainer.getKitView();
                if (kitView != null && (kitView instanceof WebView)) {
                    TimonTransmit.android_app_Activity_runOnUiThread(annieXFlowPopupContainer.a, new Runnable() { // from class: X.0q3W
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1535560px9 c1535560px9 = null;
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack((WebView) kitView)) {
                                C1535560px9 c1535560px92 = annieXFlowPopupContainer.o;
                                if (c1535560px92 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                                } else {
                                    c1535560px9 = c1535560px92;
                                }
                                c1535560px9.LJFF(annieXFlowPopupContainer.LJIJ(), 0);
                                return;
                            }
                            C1535560px9 c1535560px93 = annieXFlowPopupContainer.o;
                            if (c1535560px93 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                            } else {
                                c1535560px9 = c1535560px93;
                            }
                            c1535560px9.LJFF(annieXFlowPopupContainer.LJIJ(), 8);
                        }
                    });
                }
            }
        };
        this.A = 1024;
        this.B = 2048;
        this.C = -1;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJFF(boolean z) {
        ImageView imageView;
        C1539940q4D c1539940q4DLJIIZILJ;
        BooleanParam booleanParam;
        Boolean value;
        View view = this.f;
        ImageView imageView2 = null;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay__res_0x7f0a0a89);
        } else {
            imageView = null;
        }
        View view2 = this.f;
        if (view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ayw);
        }
        int i = 0;
        if (canGoBack() && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null && (booleanParam = c1539940q4DLJIIZILJ.LJJJLZIJ) != null && (value = booleanParam.getValue()) != null && value.booleanValue()) {
            if (imageView2 != null) {
                if (!z) {
                    i = 8;
                }
                imageView2.setVisibility(i);
                return;
            }
            return;
        }
        if (imageView == null) {
            return;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void LJJII(Configuration configuration) throws Resources.NotFoundException {
        int iLIZ;
        int iLIZLLL;
        if (configuration != null) {
            ResUtil resUtil = ResUtil.INSTANCE;
            float f = configuration.screenWidthDp;
            resUtil.getClass();
            iLIZ = ResUtil.LIZ(f);
        } else {
            iLIZ = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        ResUtil resUtil2 = ResUtil.INSTANCE;
        FragmentActivity fragmentActivity = this.a;
        resUtil2.getClass();
        int i = ResUtil.LIZJ(fragmentActivity).heightPixels;
        if (this.c) {
            if (this.r == -1) {
                this.r = UIUtils.INSTANCE.LIZLLL(this.a);
            }
            iLIZLLL = this.r;
        } else {
            iLIZLLL = UIUtils.INSTANCE.LIZLLL(this.a);
        }
        int i2 = i - iLIZLLL;
        if (this.b) {
            if (LJIJJLI() && iLIZ < i2) {
                LJJIII(false, i2, iLIZ);
                return;
            } else {
                LJJIII(false, iLIZ, i2);
                return;
            }
        }
        boolean zLJIJJLI = LJIJJLI();
        if (!zLJIJJLI) {
            i = i2;
        }
        LJJIII(zLJIJJLI, iLIZ, i);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
        C1535200pwZ lifecycleDispatcher = getLifecycleDispatcher();
        C1539500q3V lifecycle = this.w;
        lifecycleDispatcher.getClass();
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        lifecycleDispatcher.LIZ.add(lifecycle);
        setContainerVisible(true);
        DialogFragment dialogFragment = null;
        if (LJIJJLI()) {
            DialogFragment dialogFragment2 = this.e;
            if (dialogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
            } else {
                dialogFragment = dialogFragment2;
            }
            dialogFragment.setStyle(1, R.style.__res_0x7f120601);
            return;
        }
        DialogFragment dialogFragment3 = this.e;
        if (dialogFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
        } else {
            dialogFragment = dialogFragment3;
        }
        dialogFragment.setStyle(1, R.style.__res_0x7f1205fa);
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final Dialog LIZIZ(Bundle bundle) {
        boolean zAreEqual;
        Dialog sheetBaseDialog;
        BooleanParam booleanParam;
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null && (booleanParam = c1539940q4DLJIIZILJ.LIZJ) != null) {
            zAreEqual = Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        DialogFragment dialogFragment = null;
        boolean zLIZIZ = true;
        if (zAreEqual && !this.b && !this.c) {
            AbstractC1539970q4G abstractC1539970q4G = this.d;
            if (abstractC1539970q4G == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                abstractC1539970q4G = null;
            }
            sheetBaseDialog = abstractC1539970q4G.LJI(bundle);
            if (sheetBaseDialog != null) {
                Window window = sheetBaseDialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
                }
            } else {
                sheetBaseDialog = null;
            }
        } else {
            Context context = getContext();
            boolean zLJIJJLI = LJIJJLI();
            boolean z = this.b;
            boolean zLJIJJLI2 = LJIJJLI();
            if (LJIJJ() && !zLJIJJLI2 && !this.b) {
                zLJIJJLI2 = true;
            }
            sheetBaseDialog = new SheetBaseDialog(context, zLJIJJLI, z, zLJIJJLI2, false, 0);
            Window window2 = sheetBaseDialog.getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawable(new ColorDrawable(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 256);
            }
        }
        this.g = sheetBaseDialog;
        C1539940q4D c1539940q4DLJIIZILJ2 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ2 != null) {
            zLIZIZ = c1539940q4DLJIIZILJ2.LIZIZ();
        }
        DialogFragment dialogFragment2 = this.e;
        if (dialogFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
        } else {
            dialogFragment = dialogFragment2;
        }
        dialogFragment.setCancelable(zLIZIZ);
        Dialog dialog = this.g;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(zLIZIZ);
        }
        Dialog dialog2 = this.g;
        Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type android.app.Dialog");
        return dialog2;
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException {
        GravityType value;
        Integer value2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onConfigurationChanged: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
        LJJIIJZLJL();
        if (this.c) {
            ISchemaData schemaData = getSchemaData();
            int iIntValue = 0;
            if (schemaData != null && (value2 = new IntegerParam(schemaData, "is_already_adaptation_ui", 0).getValue()) != null) {
                iIntValue = value2.intValue();
            }
            ISchemaData schemaData2 = getSchemaData();
            if (schemaData2 == null || (value = new C1539980q4H(schemaData2, GravityType.CENTER).getValue()) == null) {
                value = GravityType.CENTER;
            }
            C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
            if (c1539940q4DLJIIZILJ != null) {
                if (iIntValue == 0) {
                    c1539940q4DLJIIZILJ.LJJIJL(newConfig.screenWidthDp);
                } else {
                    c1539940q4DLJIIZILJ.LJJIJL(300);
                }
                c1539940q4DLJIIZILJ.LJJIJ(this.p);
                c1539940q4DLJIIZILJ.LJJIIZI(value.getClientValue());
            }
            LJJII(newConfig);
            LJJIIJ();
        }
        C1539940q4D c1539940q4DLJIIZILJ2 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ2 != null) {
            LJJIIZ(this.g, c1539940q4DLJIIZILJ2.LJJII(), c1539940q4DLJIIZILJ2.LIZLLL(), c1539940q4DLJIIZILJ2.LIZJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDismiss(android.content.DialogInterface r5) {
        /*
            r4 = this;
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "AnnieXFlowPopupContainer"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "===onDismiss: "
            r1.append(r0)
            java.lang.String r0 = r4.getUrl()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.i(r2, r1, r0, r0)
            X.0pxA r0 = r4.LJIJ()
            if (r0 == 0) goto L32
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LIZLLL
            if (r0 == 0) goto L7c
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4a
        L32:
            X.0pxA r0 = r4.LJIJ()
            if (r0 == 0) goto L68
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LIZIZ()
            if (r0 == 0) goto L68
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L68
        L4a:
            androidx.fragment.app.FragmentActivity r0 = r4.a
            android.view.Window r2 = r0.getWindow()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r2, r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r2)
            int r0 = r4.A
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(r1, r0)
            int r0 = r4.B
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r2, r0)
            int r0 = r4.C
            r2.setStatusBarColor(r0)
        L68:
            androidx.fragment.app.FragmentActivity r0 = r4.a
            android.view.Window r2 = r0.getWindow()
            if (r2 == 0) goto L7b
            int r1 = r2.getStatusBarColor()
            int r0 = r4.h
            if (r1 == r0) goto L7b
            r2.setStatusBarColor(r0)
        L7b:
            return
        L7c:
            java.lang.String r0 = "hideStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer.onDismiss(android.content.DialogInterface):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    @Override // X.InterfaceC1535680pxL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r7) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer.LIZ(android.view.View):void");
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        BooleanParam booleanParam;
        String value;
        Boolean value2;
        RadiusFrameLayout radiusFrameLayout;
        BooleanParam booleanParam2;
        BooleanParam booleanParam3;
        int iLJJII;
        SheetBaseDialog sheetBaseDialog;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Integer value3;
        PopupType value4;
        Boolean value5;
        RadiusFrameLayout radiusFrameLayout2;
        BooleanParam booleanParam4;
        View view2;
        ImageView imageView;
        SheetBaseDialog sheetBaseDialog2;
        SheetBaseDialog sheetBaseDialog3;
        SheetBaseDialog sheetBaseDialog4;
        SheetBaseDialog sheetBaseDialog5;
        Intrinsics.checkNotNullParameter(view, "view");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onViewCreated: ");
        sb.append(getUrl());
        Window window = null;
        hybridLogger.i("AnnieXFlowPopupContainer", StringBuilderCache.release(sb), null, null);
        Dialog dialog = this.g;
        Integer numValueOf = null;
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog5 = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog5.setLiveBottomSheetOutsideListener(new C184O() { // from class: X.0WFE
                @Override // X.C184O
                public final void LIZ() {
                }

                @Override // X.C184O
                public final void LIZIZ(boolean z, PopupCloseType popupCloseType) {
                    Intrinsics.checkNotNullParameter(popupCloseType, "popupCloseType");
                    if (!z) {
                        this.LIZ.sendEvent(new IEvent() { // from class: X.0WFH
                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "H5_tapWebMaskView";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return null;
                            }
                        });
                        AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                        annieXFlowPopupContainer.getClass();
                        annieXFlowPopupContainer.sendEvent(new C0WFC(popupCloseType));
                    }
                }
            });
        }
        View view3 = this.f;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS57S0100000_20(this, 13));
        }
        Dialog dialog2 = this.g;
        if ((dialog2 instanceof SheetBaseDialog) && (sheetBaseDialog4 = (SheetBaseDialog) dialog2) != null) {
            sheetBaseDialog4.setBottomSheetPullUpProcessor(new C184S() { // from class: X.0q3S
                @Override // X.C184S
                public final boolean inIgnoreArea(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.C184S
                public final boolean LIZJ() {
                    return this.LIZ.k;
                }

                @Override // X.C184S
                public final boolean LIZLLL() {
                    return this.LIZ.l;
                }

                @Override // X.C184S
                public final boolean LIZ() {
                    C1539940q4D c1539940q4DLJIIZILJ;
                    AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                    if (annieXFlowPopupContainer.b || (c1539940q4DLJIIZILJ = annieXFlowPopupContainer.LJIIZILJ()) == null || !c1539940q4DLJIIZILJ.LJIL() || !this.LIZ.j) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C184S
                public final boolean LIZIZ() {
                    BooleanParam booleanParam5;
                    C1539940q4D c1539940q4DLJIIZILJ = this.LIZ.LJIIZILJ();
                    if (c1539940q4DLJIIZILJ != null && (booleanParam5 = c1539940q4DLJIIZILJ.LIZLLL) != null) {
                        return Intrinsics.areEqual(booleanParam5.getValue(), Boolean.TRUE);
                    }
                    return false;
                }

                @Override // X.C184S
                public final boolean LJ() {
                    boolean z;
                    InterfaceC1535210pwa engine;
                    View viewLIZIZ;
                    AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                    if (annieXFlowPopupContainer.z == null && (engine = annieXFlowPopupContainer.getEngine()) != null && (viewLIZIZ = engine.LIZIZ()) != null) {
                        if (annieXFlowPopupContainer.getKitType() != KitType.WEB) {
                            viewLIZIZ = AnnieXLynxViewNestedScrollUtil.LIZ(viewLIZIZ, AFLambdaS358S0000000_6.get$arr$(7));
                        }
                        annieXFlowPopupContainer.z = viewLIZIZ;
                    }
                    View view4 = annieXFlowPopupContainer.z;
                    if (view4 != null && view4.canScrollVertically(-1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return !z;
                }
            });
        }
        C1539940q4D c1539940q4DLJIIZILJ = LJIIZILJ();
        if (c1539940q4DLJIIZILJ != null && c1539940q4DLJIIZILJ.LJIL()) {
            LJIL(1);
        }
        Dialog dialog3 = this.g;
        if ((dialog3 instanceof SheetBaseDialog) && (sheetBaseDialog3 = (SheetBaseDialog) dialog3) != null) {
            sheetBaseDialog3.setSheetSlideProcessor(new C184N() { // from class: X.0q40
                @Override // X.C184N
                public final boolean LIZIZ() {
                    BooleanParam booleanParam5;
                    Boolean value6;
                    C1539940q4D c1539940q4DLJIIZILJ2;
                    C1539940q4D c1539940q4DLJIIZILJ3 = this.LIZ.LJIIZILJ();
                    if ((c1539940q4DLJIIZILJ3 != null && !c1539940q4DLJIIZILJ3.LJIILIIL() && ((c1539940q4DLJIIZILJ2 = this.LIZ.LJIIZILJ()) == null || c1539940q4DLJIIZILJ2.LJIILJJIL() <= 0)) || this.LIZ.LJIJJLI()) {
                        return true;
                    }
                    AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                    C1539940q4D c1539940q4DLJIIZILJ4 = annieXFlowPopupContainer.LJIIZILJ();
                    if (c1539940q4DLJIIZILJ4 != null && (booleanParam5 = c1539940q4DLJIIZILJ4.LJJJLIIL) != null && (value6 = booleanParam5.getValue()) != null && value6.booleanValue()) {
                        if (annieXFlowPopupContainer.y > 0 || annieXFlowPopupContainer.getKitView() == null || !(annieXFlowPopupContainer.getKitView() instanceof LynxView)) {
                            return true;
                        }
                        View kitView = annieXFlowPopupContainer.getKitView();
                        Intrinsics.checkNotNull(kitView);
                        if (kitView.canScrollVertically(-1)) {
                            return true;
                        }
                    } else if (annieXFlowPopupContainer.y > 0) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:3:0x0003, B:5:0x000a, B:7:0x0010, B:9:0x0014, B:12:0x002d, B:16:0x003a, B:21:0x0047, B:10:0x001d, B:13:0x0032, B:15:0x0036), top: B:30:0x0003 }] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:3:0x0003, B:5:0x000a, B:7:0x0010, B:9:0x0014, B:12:0x002d, B:16:0x003a, B:21:0x0047, B:10:0x001d, B:13:0x0032, B:15:0x0036), top: B:30:0x0003 }] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
                @Override // X.C184N
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(int r7) {
                    /*
                        r6 = this;
                        com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer r3 = r6.LIZ
                        r5 = 1
                        X.0q4D r0 = r3.LJIIZILJ()     // Catch: java.lang.Throwable -> L4f
                        r2 = 0
                        if (r0 == 0) goto L32
                        int r0 = r0.LJIILJJIL()     // Catch: java.lang.Throwable -> L4f
                        if (r0 != 0) goto L1d
                        android.widget.FrameLayout r0 = r3.v     // Catch: java.lang.Throwable -> L4f
                        if (r0 == 0) goto L32
                        int r0 = r0.getHeight()     // Catch: java.lang.Throwable -> L4f
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4f
                        goto L2b
                    L1d:
                        com.bytedance.android.anniex.container.util.ResUtil r1 = com.bytedance.android.anniex.container.util.ResUtil.INSTANCE     // Catch: java.lang.Throwable -> L4f
                        float r0 = (float) r0     // Catch: java.lang.Throwable -> L4f
                        r1.getClass()     // Catch: java.lang.Throwable -> L4f
                        int r0 = com.bytedance.android.anniex.container.util.ResUtil.LIZ(r0)     // Catch: java.lang.Throwable -> L4f
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4f
                    L2b:
                        if (r0 == 0) goto L32
                        int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L4f
                        goto L3a
                    L32:
                        android.widget.FrameLayout r0 = r3.v     // Catch: java.lang.Throwable -> L4f
                        if (r0 == 0) goto L44
                        int r1 = r0.getHeight()     // Catch: java.lang.Throwable -> L4f
                    L3a:
                        com.bytedance.android.anniex.container.util.ResUtil r0 = com.bytedance.android.anniex.container.util.ResUtil.INSTANCE     // Catch: java.lang.Throwable -> L4f
                        int r0 = r0.getScreenHeight()     // Catch: java.lang.Throwable -> L4f
                        int r0 = r0 - r1
                        if (r7 <= r0) goto L47
                        goto L46
                    L44:
                        r1 = 0
                        goto L3a
                    L46:
                        r2 = 1
                    L47:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L4f
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4f
                        goto L62
                    L4f:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer$bindSlideProcessor$1$1"
                        java.lang.String r2 = "shouldInterceptSlide"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L62:
                        boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
                        if (r0 == 0) goto L6f
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        boolean r0 = r1.booleanValue()
                        return r0
                    L6f:
                        kotlin.Result.m1869exceptionOrNullimpl(r1)
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1539810q40.LIZ(int):boolean");
                }

                @Override // X.C184N
                public final boolean LIZJ(MotionEvent event) {
                    FrameLayout frameLayout;
                    Intrinsics.checkNotNullParameter(event, "event");
                    try {
                        View view4 = this.LIZ.f;
                        if (view4 != null) {
                            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.azb);
                        } else {
                            frameLayout = null;
                        }
                        Rect rect = new Rect();
                        if (frameLayout != null) {
                            frameLayout.getGlobalVisibleRect(rect);
                        }
                        if (event.getRawX() < rect.left || event.getRawX() > rect.right || event.getRawY() < rect.top) {
                            return false;
                        }
                        if (event.getRawY() > rect.bottom) {
                            return false;
                        }
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer$bindSlideProcessor$1$1", "inIndicatorArea", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            });
        }
        Dialog dialog4 = this.g;
        if ((dialog4 instanceof SheetBaseDialog) && (sheetBaseDialog2 = (SheetBaseDialog) dialog4) != null) {
            sheetBaseDialog2.addStateCallback(new C184M() { // from class: X.0q4J
                @Override // X.C184M
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C184M
                public final void LIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    AbstractC1539970q4G abstractC1539970q4G = this.LIZ.d;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    abstractC1539970q4G.LJIIJ(f);
                }
            });
        }
        C1539940q4D c1539940q4DLJIIZILJ2 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ2 != null && (booleanParam4 = c1539940q4DLJIIZILJ2.LJJJJIZL) != null && Intrinsics.areEqual(booleanParam4.getValue(), Boolean.TRUE) && (view2 = this.f) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ay__res_0x7f0a0a89)) != null) {
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 48));
        }
        Dialog dialog5 = this.g;
        if (dialog5 != null) {
            window = dialog5.getWindow();
        }
        C1539940q4D c1539940q4DLJIIZILJ3 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ3 != null) {
            LJJIIZ(this.g, c1539940q4DLJIIZILJ3.LJJII(), c1539940q4DLJIIZILJ3.LIZLLL(), c1539940q4DLJIIZILJ3.LIZJ());
            if (c1539940q4DLJIIZILJ3.LJIILL() > 0) {
                ResUtil resUtil = ResUtil.INSTANCE;
                float fLJIILL = c1539940q4DLJIIZILJ3.LJIILL();
                resUtil.getClass();
                float fLIZ = ResUtil.LIZ(fLJIILL);
                View view4 = this.f;
                if (view4 != null && (radiusFrameLayout2 = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ay8)) != null) {
                    radiusFrameLayout2.setRadius(fLIZ);
                }
            } else {
                ResUtil resUtil2 = ResUtil.INSTANCE;
                float fLJIJ = c1539940q4DLJIIZILJ3.LJIJ();
                resUtil2.getClass();
                float fLIZ2 = ResUtil.LIZ(fLJIJ);
                float fLIZ3 = ResUtil.LIZ(c1539940q4DLJIIZILJ3.LJIJI());
                float fLIZ4 = ResUtil.LIZ(c1539940q4DLJIIZILJ3.LJIIZILJ());
                float fLIZ5 = ResUtil.LIZ(c1539940q4DLJIIZILJ3.LJIILLIIL());
                View view5 = this.f;
                if (view5 != null && (radiusFrameLayout = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ay8)) != null) {
                    radiusFrameLayout.LIZ(fLIZ2, fLIZ3, fLIZ4, fLIZ5);
                }
            }
            if (window != null) {
                BooleanParam booleanParam5 = c1539940q4DLJIIZILJ3.LJJJJZI;
                if (booleanParam5 != null && (value5 = booleanParam5.getValue()) != null && !value5.booleanValue()) {
                    window.setSoftInputMode(48);
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                BooleanParam booleanParam6 = c1539940q4DLJIIZILJ3.LJJI;
                if (booleanParam6 != null && Intrinsics.areEqual(booleanParam6.getValue(), Boolean.TRUE)) {
                    ResUtil.INSTANCE.getClass();
                    if (ResUtil.LJ().getConfiguration().orientation == 2) {
                        attributes.windowAnimations = R.style.__res_0x7f120607;
                    } else {
                        C1540080q4R c1540080q4R = c1539940q4DLJIIZILJ3.LJJIII;
                        if (c1540080q4R != null) {
                            value4 = c1540080q4R.getValue();
                        } else {
                            value4 = null;
                        }
                        if (value4 == PopupType.RIGHT) {
                            attributes.windowAnimations = R.style.__res_0x7f120607;
                        } else {
                            attributes.windowAnimations = R.style.__res_0x7f120608;
                        }
                    }
                } else {
                    attributes.windowAnimations = R.style.__res_0x7f120609;
                }
                try {
                    window.setAttributes(attributes);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer", "condiwi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (LJJ()) {
                    LJJI();
                } else {
                    C1539940q4D c1539940q4DLJIIZILJ4 = LJIIZILJ();
                    if (c1539940q4DLJIIZILJ4 == null || (((booleanParam2 = c1539940q4DLJIIZILJ4.LJJIL) == null || !Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) && ((booleanParam3 = c1539940q4DLJIIZILJ4.LJJIZ) == null || !Intrinsics.areEqual(booleanParam3.getValue(), Boolean.TRUE)))) {
                        LJIJI();
                    }
                }
                try {
                    UIColorParam uIColorParam = c1539940q4DLJIIZILJ3.LJJ;
                    if (uIColorParam != null && (value3 = uIColorParam.getValue()) != null) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = value3.intValue();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF");
                    }
                    window.setBackgroundDrawable(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer", "condiwi", "java/lang/Exception", ProfileManager.VERSION);
                    HybridLogger.INSTANCE.e("AnnieXFlowPopupContainer", "maskBgColor: " + e.getMessage(), null, null);
                }
                if (this.b) {
                    AbstractC1539970q4G abstractC1539970q4G = this.d;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    abstractC1539970q4G.getClass();
                } else if (!this.c) {
                    if (c1539940q4DLJIIZILJ3.LJJII() > 0) {
                        ResUtil.INSTANCE.getClass();
                        iLJJII = ResUtil.LIZ(c1539940q4DLJIIZILJ3.LJJII() + c1539940q4DLJIIZILJ3.LJIIJJI());
                    } else {
                        iLJJII = c1539940q4DLJIIZILJ3.LJJII();
                    }
                    window.setLayout(iLJJII, -1);
                    if (!LJIJJ()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                    }
                }
                C1539940q4D c1539940q4DLJIIZILJ5 = LJIIZILJ();
                if (c1539940q4DLJIIZILJ5 == null || (c1539940q4DLJIIZILJ5.LJJII() == 0 && c1539940q4DLJIIZILJ5.LIZLLL() == 0)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
                    window.getAttributes().dimAmount = 0.0f;
                }
                if (c1539940q4DLJIIZILJ3.LJIL()) {
                    Dialog dialog6 = this.g;
                    C184M c184m = new C184M() { // from class: X.0q4E
                        @Override // X.C184M
                        public final void LIZ(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                            annieXFlowPopupContainer.getClass();
                            C1535570pxA c1535570pxALJIJ = annieXFlowPopupContainer.LJIJ();
                            if (c1535570pxALJIJ != null) {
                                BooleanParam booleanParam7 = c1535570pxALJIJ.LJI;
                                if (booleanParam7 != null) {
                                    if (Intrinsics.areEqual(booleanParam7.getValue(), Boolean.TRUE)) {
                                        return;
                                    }
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("showClosealways");
                                }
                            }
                            View view6 = annieXFlowPopupContainer.f5276t;
                            if (view6 != null) {
                                view6.setAlpha(f);
                            }
                        }

                        @Override // X.C184M
                        public final void onStateChanged(View bottomSheet, int i) throws JSONException {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            Window window2 = this.LIZ.a.getWindow();
                            if (window2 != null) {
                                AnnieXFlowPopupContainer annieXFlowPopupContainer = this.LIZ;
                                annieXFlowPopupContainer.u = i;
                                AbstractC1539970q4G abstractC1539970q4G2 = null;
                                if (i != 3) {
                                    if (i == 4) {
                                        View view6 = annieXFlowPopupContainer.s;
                                        if (view6 != null) {
                                            view6.setVisibility(0);
                                        }
                                        AbstractC1539970q4G abstractC1539970q4G3 = annieXFlowPopupContainer.d;
                                        if (abstractC1539970q4G3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                                            abstractC1539970q4G3 = null;
                                        }
                                        abstractC1539970q4G3.LJII();
                                    }
                                } else {
                                    View view7 = annieXFlowPopupContainer.s;
                                    if (view7 != null) {
                                        view7.setVisibility(8);
                                    }
                                    AbstractC1539970q4G abstractC1539970q4G4 = annieXFlowPopupContainer.d;
                                    if (abstractC1539970q4G4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                                        abstractC1539970q4G4 = null;
                                    }
                                    abstractC1539970q4G4.LJIIIIZZ();
                                }
                                AbstractC1539970q4G abstractC1539970q4G5 = annieXFlowPopupContainer.d;
                                if (abstractC1539970q4G5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                                } else {
                                    abstractC1539970q4G2 = abstractC1539970q4G5;
                                }
                                abstractC1539970q4G2.LJIIIZ(i);
                                if (i != 1) {
                                    if (i != 3) {
                                        if (i != 4) {
                                            if (i == 5) {
                                                this.LIZ.LJIL(3);
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (this.LIZ.LJJ()) {
                                                this.LIZ.LJJI();
                                            }
                                            this.LIZ.LJIL(1);
                                            return;
                                        }
                                    }
                                    if (this.LIZ.LJJ()) {
                                        this.LIZ.LJIJI();
                                    }
                                    this.LIZ.LJIL(2);
                                    C1539940q4D c1539940q4DLJIIZILJ6 = this.LIZ.LJIIZILJ();
                                    if (c1539940q4DLJIIZILJ6 == null || c1539940q4DLJIIZILJ6.LJJI()) {
                                        return;
                                    }
                                    window2.setStatusBarColor(this.LIZ.i);
                                    return;
                                }
                                int statusBarColor = window2.getStatusBarColor();
                                int i2 = this.LIZ.h;
                                if (statusBarColor == i2) {
                                    return;
                                }
                                window2.setStatusBarColor(i2);
                            }
                        }
                    };
                    if ((dialog6 instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog6) != null) {
                        sheetBaseDialog.setStateCallback(c184m);
                    }
                }
            }
        }
        C1539940q4D c1539940q4DLJIIZILJ6 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ6 != null && ((c1539940q4DLJIIZILJ6.LJIILIIL() || c1539940q4DLJIIZILJ6.LJIL()) && (((booleanParam = c1539940q4DLJIIZILJ6.LJJIIZI) == null || (value2 = booleanParam.getValue()) == null || !value2.booleanValue()) && !C362790E4c.LIZ(this.a)))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.azb);
            StringParam stringParam = c1539940q4DLJIIZILJ6.LJJIIJZLJL;
            if (stringParam == null || (value = stringParam.getValue()) == null) {
                value = "";
            }
            this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aza);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (Intrinsics.areEqual("white", value)) {
                View view6 = this.s;
                if (view6 != null) {
                    view6.setBackgroundResource(R.drawable.__res_0x7f08047a);
                }
            } else if (Intrinsics.areEqual("dark", value)) {
                View view7 = this.s;
                if (view7 != null) {
                    view7.setBackgroundResource(R.drawable.__res_0x7f080479);
                }
            } else {
                View view8 = this.s;
                if (view8 != null) {
                    view8.setBackgroundResource(R.drawable.__res_0x7f08047a);
                }
            }
        }
        FrameLayout frameLayout = this.v;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            numValueOf = Integer.valueOf(layoutParams.height);
        }
        this.q = numValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(boolean r16, int r17, int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer.LJJIII(boolean, int, int):void");
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final void onWebScrollChanged(int i, int i2, int i3, int i4) {
        C1539940q4D c1539940q4DLJIIZILJ;
        super.onWebScrollChanged(i, i2, i3, i4);
        this.y = i2;
        if (i2 > 0) {
            C1539940q4D c1539940q4DLJIIZILJ2 = LJIIZILJ();
            if (c1539940q4DLJIIZILJ2 != null && c1539940q4DLJIIZILJ2.LIZ()) {
                if (this.u == 3 || LJIJJ()) {
                    LJIIJ(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 0 || (c1539940q4DLJIIZILJ = LJIIZILJ()) == null || !c1539940q4DLJIIZILJ.LIZ()) {
            return;
        }
        LJIIJ(false);
    }

    public final void LJJIIZ(Dialog dialog, int i, int i2, int i3) {
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        C1539940q4D c1539940q4DLJIIZILJ;
        C1539940q4D c1539940q4DLJIIZILJ2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BooleanParam booleanParam;
        Window window;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (this.b) {
                AbstractC1539970q4G abstractC1539970q4G = this.d;
                if (abstractC1539970q4G == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                    abstractC1539970q4G = null;
                }
                abstractC1539970q4G.getClass();
            } else if (!this.c && LJIIZILJ() != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = i3;
                if (i > 0) {
                    ResUtil.INSTANCE.getClass();
                    attributes.width = ResUtil.LIZ(i);
                }
                C1539940q4D c1539940q4DLJIIZILJ3 = LJIIZILJ();
                if (c1539940q4DLJIIZILJ3 != null) {
                    if (c1539940q4DLJIIZILJ3.LJJIIJ() > 0) {
                        attributes.x = c1539940q4DLJIIZILJ3.LJJIIJ();
                    }
                    if (c1539940q4DLJIIZILJ3.LJJIIJZLJL() > 0) {
                        attributes.y = c1539940q4DLJIIZILJ3.LJJIIJZLJL();
                    }
                    if (c1539940q4DLJIIZILJ3.LJJIII() > 0) {
                        ResUtil.INSTANCE.getClass();
                        if (ResUtil.LJ().getConfiguration().orientation != 2) {
                            attributes.width = (int) (UIUtils.INSTANCE.getScreenWidth(this.a) * (c1539940q4DLJIIZILJ3.LJJIII() / 100.0f));
                        }
                    }
                }
                try {
                    window.setAttributes(attributes);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.con.AnnieXFlowPopupContainer", "uwiatt3", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        View view = this.f;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay_);
        } else {
            frameLayout = null;
        }
        this.v = frameLayout;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
        if (i > 0) {
            ResUtil.INSTANCE.getClass();
            i = ResUtil.LIZ(i);
        }
        layoutParams3.width = i;
        if (i2 > 0) {
            ResUtil.INSTANCE.getClass();
            i2 = ResUtil.LIZ(i2);
        }
        layoutParams3.height = i2;
        C1539940q4D c1539940q4DLJIIZILJ4 = LJIIZILJ();
        if (c1539940q4DLJIIZILJ4 != null) {
            ResUtil resUtil = ResUtil.INSTANCE;
            resUtil.getClass();
            if (ResUtil.LJ().getConfiguration().orientation != 2) {
                if (LJIJJ()) {
                    FragmentActivity fragmentActivity = this.a;
                    resUtil.getClass();
                    layoutParams3.height = ResUtil.LIZJ(fragmentActivity).heightPixels - UIUtils.INSTANCE.LIZLLL(this.a);
                } else if (!c1539940q4DLJIIZILJ4.LJJIFFI()) {
                    if (c1539940q4DLJIIZILJ4.LJ() > 0 && ((booleanParam = c1539940q4DLJIIZILJ4.LJJJJJ) == null || !Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE))) {
                        layoutParams3.height = (int) (resUtil.getScreenHeight() * RangesKt___RangesKt.coerceAtMost(c1539940q4DLJIIZILJ4.LJ() / 100.0f, 1.0f));
                    }
                } else if (c1539940q4DLJIIZILJ4.LJ() > 0) {
                    layoutParams3.height = (int) (ResUtil.LIZJ(getContext()).heightPixels * RangesKt___RangesKt.coerceAtMost(c1539940q4DLJIIZILJ4.LJ() / 100.0f, 1.0f));
                }
            }
            if (c1539940q4DLJIIZILJ4.LJIIJ() > 0) {
                layoutParams3.bottomMargin = ResUtil.LIZ(c1539940q4DLJIIZILJ4.LJIIJ() * 1.0f);
            }
            if (c1539940q4DLJIIZILJ4.LJIIJJI() > 0) {
                layoutParams3.rightMargin = ResUtil.LIZ(c1539940q4DLJIIZILJ4.LJIIJJI() * 1.0f);
            }
            if (this.c) {
                if (c1539940q4DLJIIZILJ4.LJIIJ() == 0) {
                    layoutParams3.bottomMargin = 0;
                }
                if (c1539940q4DLJIIZILJ4.LJIIJJI() == 0) {
                    layoutParams3.rightMargin = 0;
                    layoutParams3.setMarginEnd(0);
                }
            }
        }
        if (i3 != 0 && (i3 & 17) != 17) {
            if ((i3 & 80) == 80) {
                layoutParams3.addRule(12);
                layoutParams3.addRule(11);
            } else if ((i3 & 5) == 5) {
                layoutParams3.addRule(11);
            } else if ((i3 & 8388613) == 8388613) {
                layoutParams3.addRule(21);
            }
        } else {
            layoutParams3.addRule(13);
        }
        FrameLayout frameLayout2 = this.v;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
        }
        int i4 = layoutParams3.height;
        if (IConditionCallKt.enableAnnieXPopupLoopMeasureFix() && (c1539940q4DLJIIZILJ = LJIIZILJ()) != null && c1539940q4DLJIIZILJ.LIZJ() == 80 && (c1539940q4DLJIIZILJ2 = LJIIZILJ()) != null && !c1539940q4DLJIIZILJ2.LJIL()) {
            View view2 = this.f;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ay8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams4.height = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
        }
        FrameLayout frameLayout3 = this.v;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
    }
}
