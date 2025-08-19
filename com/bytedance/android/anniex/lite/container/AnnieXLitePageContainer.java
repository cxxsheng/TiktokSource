package com.bytedance.android.anniex.lite.container;

import X.AbstractC1535220pwb;
import X.AbstractC1539970q4G;
import X.C1002960c67;
import X.C1299504w2;
import X.C1534960pwB;
import X.C1534970pwC;
import X.C1535100pwP;
import X.C1535200pwZ;
import X.C1535550px8;
import X.C1535570pxA;
import X.C1535600pxD;
import X.C1535610pxE;
import X.C1535880pxf;
import X.C2287611EZg;
import X.InterfaceC1498490ozM;
import X.InterfaceC1535210pwa;
import X.InterfaceC1535520px5;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLitePageContainer extends AnnieXLiteContainer implements IPopupContainer {
    public Window a;
    public DialogFragment b;
    public View c;
    public Dialog d;
    public final Lazy e;
    public final Lazy f;
    public InterfaceC1535520px5 g;
    public C1535880pxf h;
    public C1534970pwC i;
    public C1299504w2 j;
    public boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public SmartRefreshLayout f5277m;
    public final C1535600pxD n;

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LIZLLL(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJFF(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJII(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIIIZ(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final Integer LJIIJJI() {
        return null;
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final String getViewType() {
        return "page";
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

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void onShow(DialogInterface dialogInterface) {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownClose(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void setPullDownHeight(int i) {
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void enterBackground() {
        super.enterBackground();
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void enterForeground() {
        super.enterForeground();
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStop() {
        onVisibleChange(false, Boolean.FALSE);
    }

    @Override // X.InterfaceC1535680pxL
    public final void onPause() {
        InterfaceC1535520px5 interfaceC1535520px5 = this.g;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LJ(false);
        }
        onVisibleChange(false, Boolean.FALSE);
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final boolean canBackPress() {
        boolean zAreEqual;
        BooleanParam booleanParamLIZLLL;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null && (booleanParamLIZLLL = containerModel.LIZLLL()) != null) {
            zAreEqual = Intrinsics.areEqual(booleanParamLIZLLL.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return !zAreEqual;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
        C1535570pxA c1535570pxA = (C1535570pxA) this.e.getValue();
        if (c1535570pxA != null) {
            this.h = C1534960pwB.LIZJ(getBid(), this, this.a, this.c, getContext(), c1535570pxA);
        }
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void release() {
        super.release();
        if (!this.l) {
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            AnnieXJSWorkerManager.LJI(getCurrentUrl());
            this.k = false;
        }
        this.l = true;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onResume() {
        InterfaceC1535520px5 interfaceC1535520px5 = this.g;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LJ(true);
        }
        onVisibleChange(true, Boolean.FALSE);
        if (!this.k) {
            this.k = true;
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            AnnieXJSWorkerManager.LJII(getKitType(), getCurrentUrl(), getBid());
        }
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final void addKitView() {
        View viewLIZIZ;
        BooleanParam enablePullToRefresh;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===addKitView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXLitePageContainer", StringBuilderCache.release(sb), null, null);
        InterfaceC1535210pwa engine = getEngine();
        if (engine != null && (viewLIZIZ = engine.LIZIZ()) != null) {
            BDXPageModel bDXPageModel = (BDXPageModel) this.f.getValue();
            if (bDXPageModel != null && (enablePullToRefresh = bDXPageModel.getEnablePullToRefresh()) != null && Intrinsics.areEqual(enablePullToRefresh.getValue(), Boolean.TRUE)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("===addLottieSwipeRefreshLayout: ");
                sb2.append(getUrl());
                hybridLogger.i("AnnieXLitePageContainer", StringBuilderCache.release(sb2), null, null);
                if (this.f5277m != null) {
                    hybridLogger.i("AnnieXLitePageContainer", "===addLottieSwipeRefreshLayout: remove old swipeRefreshLayout", null, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getParentViewGroup(), this.f5277m);
                }
                SmartRefreshLayout smartRefreshLayout = new SmartRefreshLayout(getParentViewGroup().getContext(), null);
                smartRefreshLayout.setEnableRefresh(true);
                smartRefreshLayout.addView(viewLIZIZ, new ViewGroup.LayoutParams(-1, -1));
                smartRefreshLayout.LIZ(new C2287611EZg(getContext()));
                smartRefreshLayout.LJJ(50.0f);
                smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.0pxC
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) throws JSONException {
                        Intrinsics.checkNotNullParameter(it, "it");
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reload: ");
                        sb3.append(this.a.getUrl());
                        hybridLogger2.i("AnnieXLitePageContainer", StringBuilderCache.release(sb3), null, null);
                        this.a.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("refresh_reload", Boolean.TRUE)));
                        hybridLogger2.i("AnnieXLitePageContainer", "updateGlobalProps: refresh_reload is true", null, null);
                        this.a.reload(null);
                        AnnieXLitePageContainer.LJIILLIIL(this.a.getUrl(), "pull_refresh", null);
                    }
                };
                getParentViewGroup().addView(smartRefreshLayout, -1, -1);
                this.f5277m = smartRefreshLayout;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getParentViewGroup());
                getParentViewGroup().addView(viewLIZIZ);
            }
            getLifecycleDispatcher().LIZ(getUrl(), this);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void onDismiss(DialogInterface dialogInterface) {
        release();
    }

    @Override // X.InterfaceC1498490ozM
    public final void LIZJ(boolean z) {
        C1534970pwC c1534970pwC = this.i;
        if (c1534970pwC != null) {
            c1534970pwC.LJFF(z);
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final void LJIIJ(boolean z) {
        C1534970pwC c1534970pwC = this.i;
        if (c1534970pwC != null) {
            c1534970pwC.LJ(z);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIILIIL(DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.b = dialogFragment;
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final Dialog LIZIZ(Bundle bundle) {
        return new AppCompatDialog(getContext());
    }

    @Override // com.bytedance.android.anniex.base.container.IPopupContainer
    public final void LJIIL(AbstractC1539970q4G popupComponent) {
        Intrinsics.checkNotNullParameter(popupComponent, "popupComponent");
        setUiComponent(popupComponent);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void onEngineReady(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        InterfaceC1535520px5 interfaceC1535520px5 = this.g;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LIZIZ(contextProviderFactory);
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        C1534970pwC c1534970pwC = this.i;
        if (c1534970pwC != null) {
            c1534970pwC.LIZJ(title);
        }
    }

    @Override // X.InterfaceC1498500ozN
    public final void LJ(boolean z) {
        FrameLayout frameLayout;
        int i;
        C1535880pxf c1535880pxf = this.h;
        if (c1535880pxf != null && (frameLayout = c1535880pxf.LIZIZ) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            frameLayout.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIIIIZZ(String titleBarBgColor) {
        Intrinsics.checkNotNullParameter(titleBarBgColor, "titleBarBgColor");
        Integer numLIZ = C1002960c67.LIZ(titleBarBgColor, true);
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            C1534970pwC c1534970pwC = this.i;
            if (c1534970pwC != null) {
                c1534970pwC.LIZIZ(iIntValue);
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIILL(String titleColor) {
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        Integer numLIZ = C1002960c67.LIZ(titleColor, true);
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            C1534970pwC c1534970pwC = this.i;
            if (c1534970pwC != null) {
                c1534970pwC.LIZLLL(iIntValue);
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusBarBgColor(String statusBarBgColor) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        Integer numLIZ = C1002960c67.LIZ(statusBarBgColor, true);
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            C1535880pxf c1535880pxf = this.h;
            if (c1535880pxf != null && (frameLayout = c1535880pxf.LIZIZ) != null) {
                frameLayout.setBackgroundColor(iIntValue);
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusFontMode(String statusFontMode) {
        Intrinsics.checkNotNullParameter(statusFontMode, "statusFontMode");
        StatusFontMode.Companion.getClass();
        StatusFontMode statusFontModeLIZ = C1535550px8.LIZ(statusFontMode);
        if (statusFontModeLIZ != null) {
            C1535880pxf c1535880pxf = this.h;
            if (c1535880pxf != null) {
                c1535880pxf.LIZ(statusFontModeLIZ);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1535680pxL
    public final void setUserVisibleHint(boolean z) {
        if (z && getContainerVisible()) {
            setContainerVisible(false);
        }
        onVisibleChange(z, Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0pxD] */
    public AnnieXLitePageContainer(C1535100pwP builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 42));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 43));
        this.n = new AbstractC1535220pwb() { // from class: X.0pxD
            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) throws JSONException {
                RefreshState state;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onLoadSuccess: ");
                sb.append(this.LIZ.getUrl());
                hybridLogger.i("AnnieXLitePageContainer", StringBuilderCache.release(sb), null, null);
                SmartRefreshLayout smartRefreshLayout = this.LIZ.f5277m;
                if (smartRefreshLayout != null) {
                    state = smartRefreshLayout.getState();
                } else {
                    state = null;
                }
                if (state == RefreshState.Refreshing) {
                    SmartRefreshLayout smartRefreshLayout2 = this.LIZ.f5277m;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishRefresh();
                    }
                    AnnieXLitePageContainer.LJIILLIIL(this.LIZ.getUrl(), "refresh success", null);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJI(String schema, IContainer container, Throwable throwable) throws JSONException {
                RefreshState state;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LJI(schema, container, throwable);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onLoadFail: ");
                sb.append(this.LIZ.getUrl());
                hybridLogger.i("AnnieXLitePageContainer", StringBuilderCache.release(sb), null, null);
                SmartRefreshLayout smartRefreshLayout = this.LIZ.f5277m;
                if (smartRefreshLayout != null) {
                    state = smartRefreshLayout.getState();
                } else {
                    state = null;
                }
                if (state == RefreshState.Refreshing) {
                    SmartRefreshLayout smartRefreshLayout2 = this.LIZ.f5277m;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishRefresh();
                    }
                    AnnieXLitePageContainer.LJIILLIIL(this.LIZ.getUrl(), "refresh failed", throwable.getMessage());
                }
            }
        };
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onConfigurationChanged: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXLitePageContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
        OutAnimationParam needOutAnimation;
        OutAnimation value;
        setContainerVisible(true);
        registerWeakHolder(InterfaceC1498490ozM.class, this);
        C1535200pwZ lifecycleDispatcher = getLifecycleDispatcher();
        C1535600pxD lifecycle = this.n;
        lifecycleDispatcher.getClass();
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        lifecycleDispatcher.LIZ.add(lifecycle);
        DialogFragment dialogFragment = null;
        if ((getBuilder() instanceof C1535100pwP) && ((C1535100pwP) getBuilder()).LJIIJJI) {
            DialogFragment dialogFragment2 = this.b;
            if (dialogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
            } else {
                dialogFragment = dialogFragment2;
            }
            dialogFragment.setStyle(1, R.style.__res_0x7f1205fd);
            return;
        }
        BDXPageModel bDXPageModel = (BDXPageModel) this.f.getValue();
        if (bDXPageModel != null && (needOutAnimation = bDXPageModel.getNeedOutAnimation()) != null && (value = needOutAnimation.getValue()) != null) {
            int i = C1535610pxE.LIZ[value.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        DialogFragment dialogFragment3 = this.b;
                        if (dialogFragment3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
                        } else {
                            dialogFragment = dialogFragment3;
                        }
                        dialogFragment.setStyle(1, R.style.__res_0x7f1205fb);
                        return;
                    }
                    if (IConditionCallKt.enableFixNeedOutAnimation()) {
                        DialogFragment dialogFragment4 = this.b;
                        if (dialogFragment4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
                        } else {
                            dialogFragment = dialogFragment4;
                        }
                        dialogFragment.setStyle(1, R.style.__res_0x7f120600);
                        return;
                    }
                    DialogFragment dialogFragment5 = this.b;
                    if (dialogFragment5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
                    } else {
                        dialogFragment = dialogFragment5;
                    }
                    dialogFragment.setStyle(1, R.style.__res_0x7f1205fe);
                    return;
                }
                DialogFragment dialogFragment6 = this.b;
                if (dialogFragment6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
                } else {
                    dialogFragment = dialogFragment6;
                }
                dialogFragment.setStyle(1, R.style.__res_0x7f1205fc);
                return;
            }
            DialogFragment dialogFragment7 = this.b;
            if (dialogFragment7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
            } else {
                dialogFragment = dialogFragment7;
            }
            dialogFragment.setStyle(1, R.style.__res_0x7f1205fd);
            return;
        }
        DialogFragment dialogFragment8 = this.b;
        if (dialogFragment8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
        } else {
            dialogFragment = dialogFragment8;
        }
        dialogFragment.setStyle(1, R.style.__res_0x7f1205fb);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // X.InterfaceC1535680pxL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer.LIZ(android.view.View):void");
    }

    public static void LJIILLIIL(String str, String str2, String str3) throws JSONException {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("anniex_pull_refresh", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("refresh_state", str2);
            if (str3 != null) {
                jSONObject.put("error_msg", str3);
            }
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final void onWebScrollChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onWebScrollChanged(i, i2, i3, i4);
        SmartRefreshLayout smartRefreshLayout = this.f5277m;
        if (smartRefreshLayout != null) {
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            smartRefreshLayout.setEnabled(z);
        }
    }
}
