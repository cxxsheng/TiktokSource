package com.bytedance.android.anniex.lite.container;

import X.AbstractC1535220pwb;
import X.AbstractC1535720pxP;
import X.C1002960c67;
import X.C1534960pwB;
import X.C1534970pwC;
import X.C1535540px7;
import X.C1535550px8;
import X.C1535560px9;
import X.C1535570pxA;
import X.C1535620pxF;
import X.C1535880pxf;
import X.InterfaceC1498490ozM;
import X.InterfaceC1535520px5;
import X.InterfaceC1535690pxM;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager$lastViewHashCodes$1;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.router.config.StackManager;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class AnnieXFlowPageContainer extends AnnieXLiteContainer implements InterfaceC1535690pxM, IRouterAbilityProvider {
    public final Activity a;
    public View b;
    public boolean c;
    public volatile boolean d;
    public InterfaceC1535520px5 e;
    public final Lazy f;
    public C1535880pxf g;
    public C1534970pwC h;
    public C1535560px9 i;
    public final Lazy j;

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

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void enterBackground() {
        super.enterBackground();
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void enterForeground() {
        super.enterForeground();
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final Scenes getScenes() {
        return Scenes.AnnieXPage;
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final String getContainerId() {
        return getAnnieXContext().b;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStop() {
        onVisibleChange(false, Boolean.FALSE);
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void close() {
        super.close();
        this.a.finish();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final Uri getSchema() {
        return Uri.parse(getCurrentUrl());
    }

    @Override // X.InterfaceC1535690pxM, X.InterfaceC1535680pxL
    public final void onPause() {
        InterfaceC1535520px5 interfaceC1535520px5 = this.e;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LJ(false);
        }
        onVisibleChange(false, Boolean.FALSE);
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBulletTag() {
        return new StringParam(getAnnieXContext().f.LIZ, "bdx_tag", null).getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBundle() {
        String value = new StringParam(getAnnieXContext().f.LIZ, "bundle", null).getValue();
        if (value == null) {
            String string = getBuilder().LIZJ.getString("__x_param_bundle");
            if (string == null) {
                return "";
            }
            return string;
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getChannel() {
        String value = new StringParam(getAnnieXContext().f.LIZ, "channel", null).getValue();
        if (value == null) {
            String string = getBuilder().LIZJ.getString("__x_param_channel");
            if (string == null) {
                return "";
            }
            return string;
        }
        return value;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onResume() {
        InterfaceC1535520px5 interfaceC1535520px5 = this.e;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LJ(true);
        }
        onVisibleChange(true, Boolean.FALSE);
        if (!this.c) {
            this.c = true;
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            AnnieXJSWorkerManager.LJII(getKitType(), getCurrentUrl(), getBid());
        }
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void release() {
        super.release();
        if (!this.d) {
            StackManager.Companion.getInstance().remove(this, getAnnieXContext().b);
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            AnnieXJSWorkerManager.LJI(getCurrentUrl());
            InterfaceC1535520px5 interfaceC1535520px5 = this.e;
            if (interfaceC1535520px5 != null) {
                interfaceC1535520px5.onRelease();
            }
            this.c = false;
        }
        this.d = true;
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final boolean canBackPress() {
        BooleanParam booleanParamLIZLLL;
        AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = AnnieXBlankDetectorManager.LIZ;
        AnnieXBlankDetectorManager.LIZJ(getKitView(), getAnnieXContext().f.LIZ);
        if (C1534960pwB.LJI(this, getAnnieXContext())) {
            return false;
        }
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null && (booleanParamLIZLLL = containerModel.LIZLLL()) != null && Intrinsics.areEqual(booleanParamLIZLLL.getValue(), Boolean.TRUE)) {
            HybridLogger.INSTANCE.i("AnnieXFlowPageContainer", "====intercept backPress=====", null, null);
            InterfaceC1535520px5 interfaceC1535520px5 = this.e;
            if (interfaceC1535520px5 != null) {
                interfaceC1535520px5.LIZJ();
            }
            return false;
        }
        return true;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void finish() {
        OutAnimationParam needOutAnimation;
        OutAnimation value;
        BDXPageModel bDXPageModel = (BDXPageModel) this.j.getValue();
        if (bDXPageModel != null && (needOutAnimation = bDXPageModel.getNeedOutAnimation()) != null && (value = needOutAnimation.getValue()) != null) {
            int i = C1535620pxF.LIZ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 4 && i != 5) {
                        this.a.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                        return;
                    } else {
                        this.a.overridePendingTransition(0, 0);
                        return;
                    }
                }
                this.a.overridePendingTransition(0, R.anim.__res_0x7f010088);
                return;
            }
            this.a.overridePendingTransition(0, R.anim.__res_0x7f010085);
        }
    }

    @Override // X.InterfaceC1535690pxM
    public final void LJI(InterfaceC1535520px5 interfaceC1535520px5) {
        this.e = interfaceC1535520px5;
    }

    @Override // X.InterfaceC1498490ozM
    public final void LIZJ(boolean z) {
        C1534970pwC c1534970pwC = this.h;
        if (c1534970pwC != null) {
            c1534970pwC.LJFF(z);
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final void LJIIJ(boolean z) {
        C1534970pwC c1534970pwC = this.h;
        if (c1534970pwC != null) {
            c1534970pwC.LJ(z);
        }
    }

    @Override // X.InterfaceC1535690pxM
    public final void LJIILJJIL(AbstractC1535720pxP pageComponent) {
        Intrinsics.checkNotNullParameter(pageComponent, "pageComponent");
        setUiComponent(pageComponent);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void onEngineReady(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        InterfaceC1535520px5 interfaceC1535520px5 = this.e;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LIZIZ(contextProviderFactory);
        }
    }

    @Override // X.InterfaceC1498490ozM
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        C1534970pwC c1534970pwC = this.h;
        if (c1534970pwC != null) {
            c1534970pwC.LIZJ(title);
        }
    }

    @Override // X.InterfaceC1498500ozN
    public final void LJ(boolean z) {
        FrameLayout frameLayout;
        int i;
        C1535880pxf c1535880pxf = this.g;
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
            C1534970pwC c1534970pwC = this.h;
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
            C1534970pwC c1534970pwC = this.h;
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
            C1535880pxf c1535880pxf = this.g;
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
            C1535880pxf c1535880pxf = this.g;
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
    public AnnieXFlowPageContainer(C1535540px7 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Activity activity = builder.LJIIJ;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        this.a = activity;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 35));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 36));
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onConfigurationChanged: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPageContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // X.InterfaceC1535680pxL
    public final void LIZ(View view) {
        ViewGroup frameLayout;
        InterfaceC1535520px5 interfaceC1535520px5;
        this.b = view;
        C1535560px9 c1535560px9 = null;
        if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
            frameLayout = new FrameLayout(this.a);
        }
        setParentViewGroup(frameLayout);
        Activity activity = this.a;
        View view2 = this.b;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        this.i = new C1535560px9(activity, this, (ViewGroup) view2);
        initUi();
        C1535570pxA c1535570pxA = (C1535570pxA) this.f.getValue();
        if (c1535570pxA != null) {
            this.g = C1534960pwB.LIZJ(getBid(), this, this.a.getWindow(), view, getContext(), c1535570pxA);
            this.h = C1534960pwB.LIZLLL(getBid(), this, view, getContext(), c1535570pxA);
            C1535560px9 c1535560px92 = this.i;
            if (c1535560px92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                c1535560px92 = null;
            }
            c1535560px92.LIZJ(this.a.getWindow(), c1535570pxA);
            C1535560px9 c1535560px93 = this.i;
            if (c1535560px93 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            } else {
                c1535560px9 = c1535560px93;
            }
            c1535560px9.LIZIZ(c1535570pxA, getBid());
        }
        View view3 = this.b;
        if (view3 != null && (interfaceC1535520px5 = this.e) != null) {
            interfaceC1535520px5.LIZLLL(view3, this, getAnnieXContext());
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onCreateView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPageContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
        OutAnimationParam needOutAnimation;
        OutAnimation value;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onCreate: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXFlowPageContainer", StringBuilderCache.release(sb), null, null);
        setContainerVisible(true);
        StackManager.Companion.getInstance().add(this, getAnnieXContext().b);
        BDXPageModel bDXPageModel = (BDXPageModel) this.j.getValue();
        if (bDXPageModel != null && (needOutAnimation = bDXPageModel.getNeedOutAnimation()) != null && (value = needOutAnimation.getValue()) != null) {
            int i = C1535620pxF.LIZ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            this.a.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            return;
                        } else {
                            this.a.overridePendingTransition(0, 0);
                            return;
                        }
                    }
                    this.a.overridePendingTransition(R.anim.slide_in_left, R.anim.__res_0x7f010086);
                    return;
                }
                this.a.overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f010086);
                return;
            }
            this.a.overridePendingTransition(R.anim.__res_0x7f0102e2, R.anim.__res_0x7f010086);
        }
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer
    public final void onWebScrollChanged(int i, int i2, int i3, int i4) {
        super.onWebScrollChanged(i, i2, i3, i4);
    }

    @Override // com.bytedance.android.anniex.lite.container.AnnieXLiteContainer, X.C1535130pwS
    public final void loadSchema(String schema, Map<String, ? extends Object> map, ContextProviderFactory contextProviderFactory, AbstractC1535220pwb abstractC1535220pwb) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        getAnnieXContext().h.registerHolder(IContainer.class, this);
        registerWeakHolder(InterfaceC1498490ozM.class, this);
        if (IConditionCallKt.enableFlowPageCloseFix()) {
            registerWeakHolder(Activity.class, this.a);
        }
        InterfaceC1535520px5 interfaceC1535520px5 = this.e;
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LIZ(getAnnieXContext().h);
        }
        super.loadSchema(schema, map, contextProviderFactory, abstractC1535220pwb);
    }
}
