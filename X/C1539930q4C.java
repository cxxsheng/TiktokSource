package X;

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
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.container.popup.PopupCloseType;
import com.bytedance.android.anniex.container.popup.SheetBaseDialog;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.container.view.RadiusFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.base.core.common.PadAdapterStyle;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.schema.param.GravityType;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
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
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0q4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539930q4C extends AnnieXContainer implements IPopupContainer {
    public final FragmentActivity a;
    public final boolean b;
    public final boolean c;
    public AbstractC1539970q4G d;
    public DialogFragment e;
    public Dialog f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public C1539940q4D l;

    /* renamed from: m, reason: collision with root package name */
    public C1535570pxA f3404m;
    public C1535560px9 n;
    public int o;
    public Integer p;
    public int q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public int f3405t;
    public FrameLayout u;
    public Boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    @Override // X.InterfaceC1498490ozM
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1498500ozN
    public final void LJ(boolean z) {
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final String getViewType() {
        return "popup";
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
        Dialog dialog = this.f;
        if (!(dialog instanceof SheetBaseDialog) || (sheetBaseDialog = (SheetBaseDialog) dialog) == null || (collapsedPxHeight = sheetBaseDialog.getCollapsedPxHeight()) == null) {
            return this.p;
        }
        return collapsedPxHeight;
    }

    public final boolean LJIIZILJ() {
        ISchemaData schemaData;
        if ((this.b || this.c) && (schemaData = getBulletContext().getSchemaData()) != null && C1534950pwA.LJI(schemaData) == PadAdapterStyle.UNIFORM_STYLE) {
            return true;
        }
        return false;
    }

    public final void LJIJ() {
        Window window;
        Window window2;
        Dialog dialog = this.f;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Dialog dialog2 = this.f;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
        try {
            LJJIFFI();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann12", "ost", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJIJI() {
        int iLJ;
        if (this.b || this.c) {
            return false;
        }
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null && c1539940q4D.LJIL()) {
            C1539940q4D c1539940q4D2 = this.l;
            if (c1539940q4D2 == null || !c1539940q4D2.LJJI()) {
                return false;
            }
        } else {
            C1539940q4D c1539940q4D3 = this.l;
            if (c1539940q4D3 != null) {
                iLJ = c1539940q4D3.LJ();
            } else {
                iLJ = 0;
            }
            if (RangesKt___RangesKt.coerceAtMost(iLJ / 100.0f, 1.0f) < 1.0f) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJIJJ() {
        Resources resources;
        Configuration configuration;
        if (LJIIZILJ() && (resources = this.a.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.screenWidthDp < 480) {
            return false;
        }
        return C362790E4c.LIZ(this.a);
    }

    public final void LJJI() {
        Window window;
        Window window2;
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null) {
            Dialog dialog = this.f;
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
            }
            Dialog dialog2 = this.f;
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setDimAmount(c1539940q4D.LJIIL());
            }
        }
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void observerKeyboardStatusChange() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.observerKeyboardStatusChange();
        Dialog dialog = this.f;
        if (dialog != null) {
            Function1<Boolean, Unit> onSoftInputChangeListener$anniex_release = getOnSoftInputChangeListener$anniex_release();
            Window window = dialog.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                C21647119gw.LIZ(window2, null, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, null, 0, false, onSoftInputChangeListener$anniex_release);
            }
        }
    }

    public final void LJJIFFI() {
        C1539940q4D c1539940q4D;
        PopupType value;
        Dialog dialog = this.f;
        if (dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        Boolean bool = this.v;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && window != null && (c1539940q4D = this.l) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            BooleanParam booleanParam = c1539940q4D.LJJI;
            if (booleanParam != null && Intrinsics.areEqual(booleanParam.getValue(), bool2)) {
                ResUtil.INSTANCE.getClass();
                if (ResUtil.LJ().getConfiguration().orientation == 2) {
                    attributes.windowAnimations = R.style.__res_0x7f12060a;
                } else {
                    C1540080q4R c1540080q4R = c1539940q4D.LJJIII;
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
        if (this.v == null) {
            this.v = bool2;
        }
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void parseSchema() throws InterruptedException {
        ISchemaData schemaData = getBulletContext().getSchemaData();
        if (schemaData != null) {
            SchemaService.Companion companion = SchemaService.Companion;
            C1539940q4D c1539940q4D = (C1539940q4D) companion.getInstance().generateSchemaModel(schemaData, C1539940q4D.class);
            this.l = c1539940q4D;
            if (c1539940q4D != null) {
                c1539940q4D.LIZIZ = getContext();
            }
            this.f3404m = (C1535570pxA) companion.getInstance().generateSchemaModel(schemaData, C1535570pxA.class);
        }
        getBulletContext().setScene(Scenes.PopupFragment);
        getBulletContext().setClientComponent(Components.DialogFragment);
        super.parseSchema();
    }

    public final void LJIILLIIL() {
        C1539940q4D c1539940q4D;
        if (IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch() && (c1539940q4D = this.l) != null) {
            if (c1539940q4D.LJIJJ() > 0) {
                ResUtil resUtil = ResUtil.INSTANCE;
                resUtil.getClass();
                int iLIZ = ResUtil.LIZ(375.0f);
                c1539940q4D.LJJIJ((int) resUtil.px2Dp((int) ((c1539940q4D.LJIJJ() * iLIZ) / 375.0d)));
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adaptVoSizeParamOnPadOrFoldScreen: rateHeight: ");
                sb.append(c1539940q4D.LJIJJ());
                sb.append("; containerWidth: ");
                sb.append(iLIZ);
                sb.append("; this.height1: ");
                sb.append(c1539940q4D.LIZLLL());
                hybridLogger.i("AnnieXPopupContainer", StringBuilderCache.release(sb), null, null);
            }
            if (c1539940q4D.LJ() > 0 && this.b) {
                ResUtil resUtil2 = ResUtil.INSTANCE;
                resUtil2.getClass();
                c1539940q4D.LJJIJ((int) resUtil2.px2Dp((int) (ResUtil.LIZ(700.0f) * (c1539940q4D.LJ() / 100.0f))));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539930q4C.LJJIIJZLJL():void");
    }

    public final void LJJIIZ() {
        C1539940q4D c1539940q4D;
        double dLIZLLL;
        int i;
        if (this.b && !LJIIZILJ() && (c1539940q4D = this.l) != null) {
            BooleanParam booleanParam = c1539940q4D.LJJIFFI;
            if (booleanParam != null && Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                return;
            }
            if (!IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                dLIZLLL = c1539940q4D.LIZLLL() * (375.0d / c1539940q4D.LJJII());
            } else {
                LJIILLIIL();
                dLIZLLL = c1539940q4D.LIZLLL();
            }
            c1539940q4D.LJJIJL(375);
            BooleanParam booleanParam2 = c1539940q4D.LJJII;
            if (booleanParam2 != null && Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) {
                if (LJIJJ()) {
                    c1539940q4D.LJJIJ((int) ResUtil.INSTANCE.px2Dp((int) ((r2.getScreenHeight() * 2) / 3.0f)));
                } else {
                    AbstractC1539970q4G abstractC1539970q4G = this.d;
                    Boolean value = null;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    Pair[] pairArr = new Pair[2];
                    BooleanParam booleanParam3 = c1539940q4D.LJJII;
                    if (booleanParam3 != null) {
                        value = booleanParam3.getValue();
                    }
                    pairArr[0] = TuplesKt.to("pad_use_player_bottom_height", String.valueOf(value));
                    pairArr[1] = TuplesKt.to("margin_bottom", Integer.valueOf(c1539940q4D.LJIIJ()));
                    if (abstractC1539970q4G.LJFF(MapsKt__MapsKt.mapOf(pairArr)) != null) {
                        c1539940q4D.LJJIJ((int) (ResUtil.INSTANCE.px2Dp(r0.intValue()) + 0.5d));
                        c1539940q4D.LJJIJIIJIL(0);
                        c1539940q4D.LJJIJIL(0);
                    }
                }
            } else {
                BooleanParam booleanParam4 = c1539940q4D.LJIIZILJ;
                if ((booleanParam4 == null || !Intrinsics.areEqual(booleanParam4.getValue(), Boolean.TRUE)) && !IConditionCallKt.annieXWebcastPadFoldPopupHeightSwitch()) {
                    if (0.0d < dLIZLLL && dLIZLLL < 480.0d) {
                        i = (int) dLIZLLL;
                    } else if (LJIJJ()) {
                        i = -1;
                    } else {
                        i = 700;
                    }
                    c1539940q4D.LJJIJ(i);
                }
            }
            c1539940q4D.LJJJJLI = new PercentParam(0);
            c1539940q4D.LJIIIZ = new PercentParam(0);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LIZLLL(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJII(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIIIZ(boolean z) {
        this.j = z;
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

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownClose(boolean z) {
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null) {
            c1539940q4D.LJJIIZ = new BooleanParam(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownHeight(int i) {
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null) {
            c1539940q4D.LJJIIJ = new IntegerParam(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIIIIZZ(String titleBarBgColor) {
        Intrinsics.checkNotNullParameter(titleBarBgColor, "titleBarBgColor");
        C1535560px9 c1535560px9 = this.n;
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
            C1535560px9 c1535560px92 = this.n;
            if (c1535560px92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            } else {
                c1535560px9 = c1535560px92;
            }
            c1535560px9.LJIIJJI();
            return;
        }
        C1535560px9 c1535560px93 = this.n;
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
        C1535560px9 c1535560px9 = this.n;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJIIJ(titleColor);
        return true;
    }

    public final boolean LJIJJLI(Configuration configuration) {
        Resources resources;
        if (!LJIIZILJ()) {
            return false;
        }
        if ((configuration == null && ((resources = this.a.getResources()) == null || (configuration = resources.getConfiguration()) == null)) || configuration.screenWidthDp < 480) {
            return false;
        }
        return true;
    }

    public final void LJIL(int i) throws JSONException {
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            sendEvent(new IEvent(jSONObject) { // from class: X.0q4K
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
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.ann12", "senhalfusta", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LJJ(boolean z) {
        DialogFragment dialogFragment = this.e;
        if (dialogFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
            dialogFragment = null;
        }
        dialogFragment.setCancelable(z);
        Dialog dialog = this.f;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(z);
        }
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusBarBgColor(String statusBarBgColor) {
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        C1535560px9 c1535560px9 = this.n;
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
        C1535560px9 c1535560px9 = this.n;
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
        C1535560px9 c1535560px9 = this.n;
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
        hybridLogger.i("AnnieXPopupContainer", StringBuilderCache.release(sb), null, null);
        if (LJIJJ() && (dialog = this.f) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1539930q4C(C1535480px1 builder) {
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
        this.g = ViewCompat.MEASURED_STATE_MASK;
        this.i = true;
        this.j = true;
        this.k = true;
        this.o = 400;
        this.q = -1;
        this.f3405t = -1;
        this.x = 1024;
        this.y = 2048;
        this.z = -1;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJFF(boolean z) {
        ImageView imageView;
        C1539940q4D c1539940q4D;
        BooleanParam booleanParam;
        Boolean value;
        View rootView = getRootView();
        ImageView imageView2 = null;
        if (rootView != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ay__res_0x7f0a0a89);
        } else {
            imageView = null;
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.ayw);
        }
        int i = 0;
        if (canGoBack() && (c1539940q4D = this.l) != null && (booleanParam = c1539940q4D.LJJJLZIJ) != null && (value = booleanParam.getValue()) != null && value.booleanValue()) {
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

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onCreate: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXPopupContainer", StringBuilderCache.release(sb), null, null);
        setContainerVisible(true);
        DialogFragment dialogFragment = null;
        if (LJIJJ()) {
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDismiss(android.content.DialogInterface r5) {
        /*
            r4 = this;
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "AnnieXPopupContainer"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "===onDismiss: "
            r1.append(r0)
            java.lang.String r0 = r4.getUrl()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.i(r2, r1, r0, r0)
            X.0pxA r0 = r4.f3404m
            if (r0 == 0) goto L30
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LIZLLL
            if (r0 == 0) goto L78
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L46
        L30:
            X.0pxA r0 = r4.f3404m
            if (r0 == 0) goto L64
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LIZIZ()
            if (r0 == 0) goto L64
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
        L46:
            androidx.fragment.app.FragmentActivity r0 = r4.a
            android.view.Window r2 = r0.getWindow()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r2, r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r2)
            int r0 = r4.x
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(r1, r0)
            int r0 = r4.y
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r2, r0)
            int r0 = r4.z
            r2.setStatusBarColor(r0)
        L64:
            androidx.fragment.app.FragmentActivity r0 = r4.a
            android.view.Window r2 = r0.getWindow()
            if (r2 == 0) goto L77
            int r1 = r2.getStatusBarColor()
            int r0 = r4.g
            if (r1 == r0) goto L77
            r2.setStatusBarColor(r0)
        L77:
            return
        L78:
            java.lang.String r0 = "hideStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539930q4C.onDismiss(android.content.DialogInterface):void");
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final Dialog LIZIZ(Bundle bundle) {
        boolean zAreEqual;
        Dialog sheetBaseDialog;
        int width;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        BooleanParam booleanParam;
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null && (booleanParam = c1539940q4D.LIZJ) != null) {
            zAreEqual = Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean zLIZIZ = true;
        if (zAreEqual && !this.b && !this.c) {
            AbstractC1539970q4G abstractC1539970q4G = this.d;
            sheetBaseDialog = null;
            if (abstractC1539970q4G == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                abstractC1539970q4G = null;
            }
            Dialog dialogLJI = abstractC1539970q4G.LJI(bundle);
            if (dialogLJI != null) {
                Window window = dialogLJI.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
                }
                sheetBaseDialog = dialogLJI;
            }
        } else {
            Context context = getContext();
            boolean zLJIJJ = LJIJJ();
            boolean z = this.b;
            boolean zLJIJJ2 = LJIJJ();
            if (LJIJI() && !zLJIJJ2 && !this.b) {
                zLJIJJ2 = true;
            }
            boolean zLJIIZILJ = LJIIZILJ();
            Window window2 = this.a.getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                width = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth();
            } else {
                width = 0;
            }
            sheetBaseDialog = new SheetBaseDialog(context, zLJIJJ, z, zLJIJJ2, zLJIIZILJ, width);
            Window window3 = sheetBaseDialog.getWindow();
            if (window3 != null) {
                window3.setBackgroundDrawable(new ColorDrawable(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 256);
            }
        }
        this.f = sheetBaseDialog;
        C1539940q4D c1539940q4D2 = this.l;
        if (c1539940q4D2 != null) {
            zLIZIZ = c1539940q4D2.LIZIZ();
        }
        LJJ(zLIZIZ);
        Dialog dialog = this.f;
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        return dialog;
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) {
        GravityType value;
        Integer value2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onConfigurationChanged: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXPopupContainer", StringBuilderCache.release(sb), null, null);
        if (LJIIZILJ()) {
            LJJIII(newConfig);
            C1539940q4D c1539940q4D = this.l;
            if (c1539940q4D != null) {
                LJJIIZI(this.f, c1539940q4D.LJJII(), c1539940q4D.LIZLLL(), c1539940q4D.LIZJ());
                LJJII(c1539940q4D.LJIILL(), c1539940q4D.LJIJ(), c1539940q4D.LJIJI(), c1539940q4D.LJIIZILJ(), c1539940q4D.LJIILLIIL());
                return;
            }
            return;
        }
        LJJIIZ();
        if (this.c) {
            ISchemaData schemaData = getBulletContext().getSchemaData();
            int iIntValue = 0;
            if (schemaData != null && (value2 = new IntegerParam(schemaData, "is_already_adaptation_ui", 0).getValue()) != null) {
                iIntValue = value2.intValue();
            }
            ISchemaData schemaData2 = getBulletContext().getSchemaData();
            if (schemaData2 == null || (value = new C1539980q4H(schemaData2, GravityType.CENTER).getValue()) == null) {
                value = GravityType.CENTER;
            }
            C1539940q4D c1539940q4D2 = this.l;
            if (c1539940q4D2 != null) {
                if (iIntValue == 0) {
                    c1539940q4D2.LJJIJL(newConfig.screenWidthDp);
                } else {
                    c1539940q4D2.LJJIJL(300);
                }
                c1539940q4D2.LJJIJ(this.o);
                c1539940q4D2.LJJIIZI(value.getClientValue());
            }
            LJJIII(newConfig);
            LJJIIJZLJL();
        }
        C1539940q4D c1539940q4D3 = this.l;
        if (c1539940q4D3 != null) {
            LJJIIZI(this.f, c1539940q4D3.LJJII(), c1539940q4D3.LIZLLL(), c1539940q4D3.LIZJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    @Override // X.InterfaceC1535680pxL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539930q4C.LIZ(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(android.content.res.Configuration r12) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539930q4C.LJJIII(android.content.res.Configuration):void");
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void onWebPageFinish(final WebView webView, String str) {
        super.onWebPageFinish(webView, str);
        TimonTransmit.android_app_Activity_runOnUiThread(this.a, new Runnable() { // from class: X.0q3X
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r4 = this;
                    android.webkit.WebView r0 = r1
                    r3 = 0
                    if (r0 == 0) goto L24
                    boolean r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(r0)
                    r0 = 1
                    if (r1 != r0) goto L24
                Lc:
                    r2 = 0
                    java.lang.String r1 = "statusBarAndNavImp"
                    if (r0 == 0) goto L26
                    X.0q4C r0 = r2
                    X.0px9 r0 = r0.n
                    if (r0 != 0) goto L22
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                L1a:
                    X.0q4C r0 = r2
                    X.0pxA r0 = r0.f3404m
                    r2.LJFF(r0, r3)
                    return
                L22:
                    r2 = r0
                    goto L1a
                L24:
                    r0 = 0
                    goto Lc
                L26:
                    X.0q4C r0 = r2
                    X.0px9 r0 = r0.n
                    if (r0 != 0) goto L39
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                L2f:
                    X.0q4C r0 = r2
                    X.0pxA r1 = r0.f3404m
                    r0 = 8
                    r2.LJFF(r1, r0)
                    return
                L39:
                    r2 = r0
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1539520q3X.run():void");
            }
        });
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        BooleanParam booleanParam;
        String value;
        Boolean value2;
        BooleanParam booleanParam2;
        BooleanParam booleanParam3;
        int iLJJII;
        SheetBaseDialog sheetBaseDialog;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Integer value3;
        PopupType value4;
        Boolean value5;
        BooleanParam booleanParam4;
        View rootView;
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
        hybridLogger.i("AnnieXPopupContainer", StringBuilderCache.release(sb), null, null);
        Dialog dialog = this.f;
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog5 = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog5.setLiveBottomSheetOutsideListener(new C184O() { // from class: X.0WFF
                @Override // X.C184O
                public final void LIZ() {
                }

                @Override // X.C184O
                public final void LIZIZ(boolean z, PopupCloseType popupCloseType) {
                    Intrinsics.checkNotNullParameter(popupCloseType, "popupCloseType");
                    if (!z) {
                        this.LIZ.sendEvent(new IEvent() { // from class: X.0WFG
                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "H5_tapWebMaskView";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return null;
                            }
                        });
                        C1539930q4C c1539930q4C = this.LIZ;
                        c1539930q4C.getClass();
                        c1539930q4C.sendEvent(new C0WFB(popupCloseType));
                    }
                }
            });
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView2, new ACListenerS57S0100000_20(this, 12));
        }
        Dialog dialog2 = this.f;
        if ((dialog2 instanceof SheetBaseDialog) && (sheetBaseDialog4 = (SheetBaseDialog) dialog2) != null) {
            sheetBaseDialog4.setBottomSheetPullUpProcessor(new C184S() { // from class: X.0q3Y
                @Override // X.C184S
                public final boolean inIgnoreArea(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.C184S
                public final boolean LIZJ() {
                    return this.LIZ.j;
                }

                @Override // X.C184S
                public final boolean LIZLLL() {
                    return this.LIZ.k;
                }

                @Override // X.C184S
                public final boolean LJ() {
                    return this.LIZ.isKitViewScrollReachTop();
                }

                @Override // X.C184S
                public final boolean LIZ() {
                    C1539940q4D c1539940q4D;
                    C1539930q4C c1539930q4C = this.LIZ;
                    if (c1539930q4C.b || (c1539940q4D = c1539930q4C.l) == null || !c1539940q4D.LJIL() || !this.LIZ.i) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C184S
                public final boolean LIZIZ() {
                    BooleanParam booleanParam5;
                    C1539940q4D c1539940q4D = this.LIZ.l;
                    if (c1539940q4D != null && (booleanParam5 = c1539940q4D.LIZLLL) != null) {
                        return Intrinsics.areEqual(booleanParam5.getValue(), Boolean.TRUE);
                    }
                    return false;
                }
            });
        }
        C1539940q4D c1539940q4D = this.l;
        if (c1539940q4D != null && c1539940q4D.LJIL()) {
            LJIL(1);
        }
        Dialog dialog3 = this.f;
        if ((dialog3 instanceof SheetBaseDialog) && (sheetBaseDialog3 = (SheetBaseDialog) dialog3) != null) {
            sheetBaseDialog3.setSheetSlideProcessor(new C184N() { // from class: X.0q3z
                @Override // X.C184N
                public final boolean LIZIZ() {
                    BooleanParam booleanParam5;
                    Boolean value6;
                    C1539940q4D c1539940q4D2;
                    C1539940q4D c1539940q4D3 = this.LIZ.l;
                    if ((c1539940q4D3 != null && !c1539940q4D3.LJIILIIL() && ((c1539940q4D2 = this.LIZ.l) == null || c1539940q4D2.LJIILJJIL() <= 0)) || this.LIZ.LJIJJ()) {
                        return true;
                    }
                    C1539930q4C c1539930q4C = this.LIZ;
                    C1539940q4D c1539940q4D4 = c1539930q4C.l;
                    if (c1539940q4D4 != null && (booleanParam5 = c1539940q4D4.LJJJLIIL) != null && (value6 = booleanParam5.getValue()) != null && value6.booleanValue()) {
                        if (c1539930q4C.w > 0 || c1539930q4C.getKitView() == null || !(c1539930q4C.getKitView() instanceof LynxView)) {
                            return true;
                        }
                        View kitView = c1539930q4C.getKitView();
                        Intrinsics.checkNotNull(kitView);
                        if (kitView.canScrollVertically(-1)) {
                            return true;
                        }
                    } else if (c1539930q4C.w > 0) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0003, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:12:0x002b, B:16:0x0038, B:21:0x0045, B:10:0x001b, B:13:0x0030, B:15:0x0034), top: B:30:0x0003 }] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0003, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:12:0x002b, B:16:0x0038, B:21:0x0045, B:10:0x001b, B:13:0x0030, B:15:0x0034), top: B:30:0x0003 }] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
                @Override // X.C184N
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(int r7) {
                    /*
                        r6 = this;
                        X.0q4C r3 = r6.LIZ
                        r5 = 1
                        X.0q4D r0 = r3.l     // Catch: java.lang.Throwable -> L4d
                        r2 = 0
                        if (r0 == 0) goto L30
                        int r0 = r0.LJIILJJIL()     // Catch: java.lang.Throwable -> L4d
                        if (r0 != 0) goto L1b
                        android.widget.FrameLayout r0 = r3.u     // Catch: java.lang.Throwable -> L4d
                        if (r0 == 0) goto L30
                        int r0 = r0.getHeight()     // Catch: java.lang.Throwable -> L4d
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4d
                        goto L29
                    L1b:
                        com.bytedance.android.anniex.container.util.ResUtil r1 = com.bytedance.android.anniex.container.util.ResUtil.INSTANCE     // Catch: java.lang.Throwable -> L4d
                        float r0 = (float) r0     // Catch: java.lang.Throwable -> L4d
                        r1.getClass()     // Catch: java.lang.Throwable -> L4d
                        int r0 = com.bytedance.android.anniex.container.util.ResUtil.LIZ(r0)     // Catch: java.lang.Throwable -> L4d
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4d
                    L29:
                        if (r0 == 0) goto L30
                        int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L4d
                        goto L38
                    L30:
                        android.widget.FrameLayout r0 = r3.u     // Catch: java.lang.Throwable -> L4d
                        if (r0 == 0) goto L42
                        int r1 = r0.getHeight()     // Catch: java.lang.Throwable -> L4d
                    L38:
                        com.bytedance.android.anniex.container.util.ResUtil r0 = com.bytedance.android.anniex.container.util.ResUtil.INSTANCE     // Catch: java.lang.Throwable -> L4d
                        int r0 = r0.getScreenHeight()     // Catch: java.lang.Throwable -> L4d
                        int r0 = r0 - r1
                        if (r7 <= r0) goto L45
                        goto L44
                    L42:
                        r1 = 0
                        goto L38
                    L44:
                        r2 = 1
                    L45:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L4d
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4d
                        goto L60
                    L4d:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.ann1.con.AnnieXPopupContainer$bindSlideProcessor$1$1"
                        java.lang.String r2 = "shouldInterceptSlide"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L60:
                        boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
                        if (r0 == 0) goto L6d
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        boolean r0 = r1.booleanValue()
                        return r0
                    L6d:
                        kotlin.Result.m1869exceptionOrNullimpl(r1)
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1539800q3z.LIZ(int):boolean");
                }

                @Override // X.C184N
                public final boolean LIZJ(MotionEvent event) {
                    FrameLayout frameLayout;
                    Intrinsics.checkNotNullParameter(event, "event");
                    try {
                        View rootView3 = this.LIZ.getRootView();
                        if (rootView3 != null) {
                            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.azb);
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
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.AnnieXPopupContainer$bindSlideProcessor$1$1", "inIndicatorArea", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            });
        }
        Dialog dialog4 = this.f;
        if ((dialog4 instanceof SheetBaseDialog) && (sheetBaseDialog2 = (SheetBaseDialog) dialog4) != null) {
            sheetBaseDialog2.addStateCallback(new C184M() { // from class: X.0q4I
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
        C1539940q4D c1539940q4D2 = this.l;
        if (c1539940q4D2 != null && (booleanParam4 = c1539940q4D2.LJJJJIZL) != null && Intrinsics.areEqual(booleanParam4.getValue(), Boolean.TRUE) && (rootView = getRootView()) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ay__res_0x7f0a0a89)) != null) {
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 41));
        }
        Dialog dialog5 = this.f;
        if (dialog5 != null) {
            window = dialog5.getWindow();
        }
        C1539940q4D c1539940q4D3 = this.l;
        if (c1539940q4D3 != null) {
            LJJIIZI(this.f, c1539940q4D3.LJJII(), c1539940q4D3.LIZLLL(), c1539940q4D3.LIZJ());
            LJJII(c1539940q4D3.LJIILL(), c1539940q4D3.LJIJ(), c1539940q4D3.LJIJI(), c1539940q4D3.LJIIZILJ(), c1539940q4D3.LJIILLIIL());
            if (window != null) {
                BooleanParam booleanParam5 = c1539940q4D3.LJJJJZI;
                if (booleanParam5 != null && (value5 = booleanParam5.getValue()) != null && !value5.booleanValue()) {
                    window.setSoftInputMode(48);
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                BooleanParam booleanParam6 = c1539940q4D3.LJJI;
                if (booleanParam6 != null && Intrinsics.areEqual(booleanParam6.getValue(), Boolean.TRUE)) {
                    ResUtil.INSTANCE.getClass();
                    if (ResUtil.LJ().getConfiguration().orientation == 2) {
                        attributes.windowAnimations = R.style.__res_0x7f120607;
                    } else {
                        C1540080q4R c1540080q4R = c1539940q4D3.LJJIII;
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
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann12", "condiwi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C1539940q4D c1539940q4D4 = this.l;
                if (c1539940q4D4 != null && c1539940q4D4.LJIIL() > 0.0f) {
                    LJJI();
                } else {
                    C1539940q4D c1539940q4D5 = this.l;
                    if (c1539940q4D5 == null || (((booleanParam2 = c1539940q4D5.LJJIL) == null || !Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) && ((booleanParam3 = c1539940q4D5.LJJIZ) == null || !Intrinsics.areEqual(booleanParam3.getValue(), Boolean.TRUE)))) {
                        LJIJ();
                    }
                }
                try {
                    UIColorParam uIColorParam = c1539940q4D3.LJJ;
                    if (uIColorParam != null && (value3 = uIColorParam.getValue()) != null) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = value3.intValue();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF");
                    }
                    window.setBackgroundDrawable(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.ann12", "condiwi", "java/lang/Exception", ProfileManager.VERSION);
                    HybridLogger.INSTANCE.e("AnnieXPopupContainer", "maskBgColor: " + e.getMessage(), null, null);
                }
                if (this.b) {
                    AbstractC1539970q4G abstractC1539970q4G = this.d;
                    if (abstractC1539970q4G == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                        abstractC1539970q4G = null;
                    }
                    abstractC1539970q4G.getClass();
                } else if (!this.c) {
                    if (c1539940q4D3.LJJII() > 0) {
                        ResUtil.INSTANCE.getClass();
                        iLJJII = ResUtil.LIZ(c1539940q4D3.LJJII() + c1539940q4D3.LJIIJJI());
                    } else {
                        iLJJII = c1539940q4D3.LJJII();
                    }
                    window.setLayout(iLJJII, -1);
                    if (!LJIJI()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                    }
                }
                C1539940q4D c1539940q4D6 = this.l;
                if (c1539940q4D6 == null || (c1539940q4D6.LJJII() == 0 && c1539940q4D6.LIZLLL() == 0)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
                    window.getAttributes().dimAmount = 0.0f;
                }
                if (c1539940q4D3.LJIL()) {
                    Dialog dialog6 = this.f;
                    C184M c184m = new C184M() { // from class: X.0q4F
                        @Override // X.C184M
                        public final void LIZ(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            C1539930q4C c1539930q4C = this.LIZ;
                            c1539930q4C.getClass();
                            C1535570pxA c1535570pxA = c1539930q4C.f3404m;
                            if (c1535570pxA != null) {
                                BooleanParam booleanParam7 = c1535570pxA.LJI;
                                if (booleanParam7 != null) {
                                    if (Intrinsics.areEqual(booleanParam7.getValue(), Boolean.TRUE)) {
                                        return;
                                    }
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("showClosealways");
                                }
                            }
                            View view2 = c1539930q4C.s;
                            if (view2 != null) {
                                view2.setAlpha(f);
                            }
                        }

                        @Override // X.C184M
                        public final void onStateChanged(View bottomSheet, int i) throws JSONException {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            Window window2 = this.LIZ.a.getWindow();
                            if (window2 != null) {
                                C1539930q4C c1539930q4C = this.LIZ;
                                c1539930q4C.f3405t = i;
                                AbstractC1539970q4G abstractC1539970q4G2 = null;
                                if (i != 3) {
                                    if (i == 4) {
                                        View view2 = c1539930q4C.r;
                                        if (view2 != null) {
                                            view2.setVisibility(0);
                                        }
                                        AbstractC1539970q4G abstractC1539970q4G3 = c1539930q4C.d;
                                        if (abstractC1539970q4G3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                                            abstractC1539970q4G3 = null;
                                        }
                                        abstractC1539970q4G3.LJII();
                                    }
                                } else {
                                    View view3 = c1539930q4C.r;
                                    if (view3 != null) {
                                        view3.setVisibility(8);
                                    }
                                    AbstractC1539970q4G abstractC1539970q4G4 = c1539930q4C.d;
                                    if (abstractC1539970q4G4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("popupComponent");
                                        abstractC1539970q4G4 = null;
                                    }
                                    abstractC1539970q4G4.LJIIIIZZ();
                                }
                                AbstractC1539970q4G abstractC1539970q4G5 = c1539930q4C.d;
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
                                            C1539940q4D c1539940q4D7 = this.LIZ.l;
                                            if (c1539940q4D7 != null && c1539940q4D7.LJIIL() > 0.0f) {
                                                this.LIZ.LJJI();
                                            }
                                            this.LIZ.LJIL(1);
                                            return;
                                        }
                                    }
                                    C1539940q4D c1539940q4D8 = this.LIZ.l;
                                    if (c1539940q4D8 != null && c1539940q4D8.LJIIL() > 0.0f) {
                                        this.LIZ.LJIJ();
                                    }
                                    this.LIZ.LJIL(2);
                                    C1539940q4D c1539940q4D9 = this.LIZ.l;
                                    if (c1539940q4D9 == null || c1539940q4D9.LJJI()) {
                                        return;
                                    }
                                    window2.setStatusBarColor(this.LIZ.h);
                                    return;
                                }
                                int statusBarColor = window2.getStatusBarColor();
                                int i2 = this.LIZ.g;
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
        C1539940q4D c1539940q4D7 = this.l;
        if (c1539940q4D7 != null && ((c1539940q4D7.LJIILIIL() || c1539940q4D7.LJIL()) && (((booleanParam = c1539940q4D7.LJJIIZI) == null || (value2 = booleanParam.getValue()) == null || !value2.booleanValue()) && !C362790E4c.LIZ(this.a)))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.azb);
            StringParam stringParam = c1539940q4D7.LJJIIJZLJL;
            if (stringParam == null || (value = stringParam.getValue()) == null) {
                value = "";
            }
            this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aza);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (Intrinsics.areEqual("white", value)) {
                View view2 = this.r;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.__res_0x7f08047a);
                }
            } else if (Intrinsics.areEqual("dark", value)) {
                View view3 = this.r;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.__res_0x7f080479);
                }
            } else {
                View view4 = this.r;
                if (view4 != null) {
                    view4.setBackgroundResource(R.drawable.__res_0x7f08047a);
                }
            }
        }
        FrameLayout frameLayout = this.u;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            numValueOf = Integer.valueOf(layoutParams.height);
        } else {
            numValueOf = null;
        }
        this.p = numValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(boolean r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539930q4C.LJJIIJ(boolean, int, int):void");
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void onWebScrollChanged(int i, int i2, int i3, int i4) {
        C1539940q4D c1539940q4D;
        super.onWebScrollChanged(i, i2, i3, i4);
        this.w = i2;
        if (i2 > 0) {
            C1539940q4D c1539940q4D2 = this.l;
            if (c1539940q4D2 != null && c1539940q4D2.LIZ()) {
                if (this.f3405t == 3 || LJIJI()) {
                    LJIIJ(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 0 || (c1539940q4D = this.l) == null || !c1539940q4D.LIZ()) {
            return;
        }
        LJIIJ(false);
    }

    public final void LJJIIZI(Dialog dialog, int i, int i2, int i3) {
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        C1539940q4D c1539940q4D;
        C1539940q4D c1539940q4D2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1539940q4D c1539940q4D3;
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
            } else if (!this.c && this.l != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = i3;
                if (i > 0) {
                    ResUtil.INSTANCE.getClass();
                    attributes.width = ResUtil.LIZ(i);
                }
                C1539940q4D c1539940q4D4 = this.l;
                if (c1539940q4D4 != null) {
                    if (c1539940q4D4.LJJIIJ() > 0) {
                        attributes.x = c1539940q4D4.LJJIIJ();
                    }
                    if (c1539940q4D4.LJJIIJZLJL() > 0) {
                        attributes.y = c1539940q4D4.LJJIIJZLJL();
                    }
                    if (c1539940q4D4.LJJIII() > 0) {
                        ResUtil.INSTANCE.getClass();
                        if (ResUtil.LJ().getConfiguration().orientation != 2) {
                            attributes.width = (int) (UIUtils.INSTANCE.getScreenWidth(this.a) * (c1539940q4D4.LJJIII() / 100.0f));
                        }
                    }
                }
                try {
                    window.setAttributes(attributes);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann12", "uwiatt3", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        View rootView = getRootView();
        if (rootView != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ay_);
        } else {
            frameLayout = null;
        }
        this.u = frameLayout;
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
        C1539940q4D c1539940q4D5 = this.l;
        if (c1539940q4D5 != null) {
            ResUtil resUtil = ResUtil.INSTANCE;
            resUtil.getClass();
            if (ResUtil.LJ().getConfiguration().orientation != 2) {
                if (LJIJI()) {
                    FragmentActivity fragmentActivity = this.a;
                    resUtil.getClass();
                    layoutParams3.height = ResUtil.LIZJ(fragmentActivity).heightPixels - getRealNavigationBarHeight();
                } else if (!c1539940q4D5.LJJIFFI()) {
                    if (c1539940q4D5.LJ() > 0 && ((booleanParam = c1539940q4D5.LJJJJJ) == null || !Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE))) {
                        layoutParams3.height = (int) (resUtil.getScreenHeight() * RangesKt___RangesKt.coerceAtMost(c1539940q4D5.LJ() / 100.0f, 1.0f));
                    }
                } else if (c1539940q4D5.LJ() > 0) {
                    float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(c1539940q4D5.LJ() / 100.0f, 1.0f);
                    if (isPadOrFold() && IConditionCallKt.enableAnnieXPadOrFoldPopupHeightFix()) {
                        int i4 = ResUtil.LIZJ(getContext()).heightPixels;
                        UIUtils uIUtils = UIUtils.INSTANCE;
                        Context context = getContext();
                        uIUtils.getClass();
                        layoutParams3.height = (int) (((i4 - UIUtils.LJ(context)) - getRealNavigationBarHeight()) * fCoerceAtMost);
                    } else {
                        layoutParams3.height = (int) (ResUtil.LIZJ(getContext()).heightPixels * fCoerceAtMost);
                    }
                }
            }
            if (c1539940q4D5.LJIIJ() > 0) {
                layoutParams3.bottomMargin = ResUtil.LIZ(c1539940q4D5.LJIIJ() * 1.0f);
            }
            if (c1539940q4D5.LJIIJJI() > 0) {
                layoutParams3.rightMargin = ResUtil.LIZ(c1539940q4D5.LJIIJJI() * 1.0f);
            }
            if (this.c) {
                if (c1539940q4D5.LJIIJ() == 0) {
                    layoutParams3.bottomMargin = 0;
                }
                if (c1539940q4D5.LJIIJJI() == 0) {
                    layoutParams3.rightMargin = 0;
                    layoutParams3.setMarginEnd(0);
                }
            }
        }
        if (LJIIZILJ()) {
            layoutParams3.addRule(13, 0);
            layoutParams3.addRule(12, 0);
            layoutParams3.addRule(11, 0);
            layoutParams3.addRule(21, 0);
            layoutParams3.addRule(14, 0);
        }
        if (LJIJJLI(null)) {
            if (i3 == 17) {
                layoutParams3.addRule(13);
            } else {
                layoutParams3.addRule(12);
                layoutParams3.addRule(11);
            }
        } else if (i3 != 0 && (i3 & 17) != 17) {
            if ((i3 & 80) == 80) {
                layoutParams3.addRule(12);
                if (LJIIZILJ()) {
                    layoutParams3.addRule(14);
                } else {
                    layoutParams3.addRule(11);
                }
            } else if ((i3 & 5) == 5) {
                layoutParams3.addRule(11);
            } else if ((i3 & 8388613) == 8388613) {
                layoutParams3.addRule(21);
            }
        } else {
            layoutParams3.addRule(13);
        }
        FrameLayout frameLayout2 = this.u;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
        }
        int i5 = layoutParams3.height;
        if (IConditionCallKt.enableAnnieXPopupLoopMeasureFix() && (!LJIIZILJ() || (c1539940q4D3 = this.l) == null ? !((c1539940q4D = this.l) == null || c1539940q4D.LIZJ() != 80) : c1539940q4D3.LIZJ() != 17) && (c1539940q4D2 = this.l) != null && !c1539940q4D2.LJIL()) {
            View rootView2 = getRootView();
            if (rootView2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.ay8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams4.height = i5;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
        }
        FrameLayout frameLayout3 = this.u;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
    }

    public final void LJJII(int i, int i2, int i3, int i4, int i5) {
        RadiusFrameLayout radiusFrameLayout;
        RadiusFrameLayout radiusFrameLayout2;
        if (i > 0) {
            ResUtil.INSTANCE.getClass();
            float fLIZ = ResUtil.LIZ(i);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRadius: 窗口圆角 = ");
            sb.append(fLIZ);
            sb.append("px");
            String strRelease = StringBuilderCache.release(sb);
            hybridLogger.getClass();
            HybridLogger.LIZIZ("PopupLog", strRelease, null, null);
            View rootView = getRootView();
            if (rootView != null && (radiusFrameLayout2 = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ay8)) != null) {
                radiusFrameLayout2.setRadius(fLIZ);
                return;
            }
            return;
        }
        ResUtil.INSTANCE.getClass();
        float fLIZ2 = ResUtil.LIZ(i2);
        float fLIZ3 = ResUtil.LIZ(i3);
        float fLIZ4 = ResUtil.LIZ(i4);
        float fLIZ5 = ResUtil.LIZ(i5);
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setRadius: 窗口圆角 = (");
        sb2.append(fLIZ2);
        sb2.append("px, ");
        sb2.append(fLIZ3);
        sb2.append("px, ");
        sb2.append(fLIZ4);
        sb2.append("px, ");
        sb2.append(fLIZ5);
        sb2.append("px)");
        String strRelease2 = StringBuilderCache.release(sb2);
        hybridLogger2.getClass();
        HybridLogger.LIZIZ("PopupLog", strRelease2, null, null);
        View rootView2 = getRootView();
        if (rootView2 == null || (radiusFrameLayout = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.ay8)) == null) {
            return;
        }
        radiusFrameLayout.LIZ(fLIZ2, fLIZ3, fLIZ4, fLIZ5);
    }
}
