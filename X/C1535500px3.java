package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.view.AutoRTLImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0px3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535500px3 extends AnnieXContainer implements InterfaceC1535690pxM {
    public final Activity a;
    public boolean b;
    public C1535570pxA c;
    public C1535560px9 d;
    public final Components e;

    @Override // X.InterfaceC1498490ozM
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1498500ozN
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1535690pxM
    public final void LJI(InterfaceC1535520px5 interfaceC1535520px5) {
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final String getViewType() {
        return "page";
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.InterfaceC1535690pxM, X.InterfaceC1535680pxL
    public final void onPause() {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void enterBackground() {
        super.enterBackground();
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void enterForeground() {
        super.enterForeground();
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void release() {
        super.release();
    }

    @Override // X.InterfaceC1535680pxL
    public final void onResume() {
        onVisibleChange(true, Boolean.FALSE);
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStop() {
        onVisibleChange(false, Boolean.FALSE);
    }

    @Override // X.InterfaceC1535680pxL
    public final void onDestroy() {
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        AnnieXJSWorkerManager.LJI(getCurrentUrl());
        this.b = false;
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void observerKeyboardStatusChange() {
        Activity activity;
        super.observerKeyboardStatusChange();
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C21647119gw.LIZIZ(activity, getOnSoftInputChangeListener$anniex_release());
        }
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void postFirstVisibleEvent() {
        if (!this.b && getKitView() != null) {
            this.b = true;
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            AnnieXJSWorkerManager.LJII(getKitType(), getCurrentUrl(), getBid());
        }
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void parseSchema() throws InterruptedException {
        ISchemaData schemaData = getBulletContext().getSchemaData();
        if (schemaData != null) {
            SchemaModelTransformer schemaModelTransformer = SchemaModelTransformer.INSTANCE;
            BulletContext bulletContext = getBulletContext();
            schemaModelTransformer.getClass();
            SchemaModelTransformer.LIZIZ(bulletContext, schemaData);
            this.c = (C1535570pxA) SchemaService.Companion.getInstance().generateSchemaModel(schemaData, C1535570pxA.class);
        }
        getBulletContext().setScene(Scenes.AbsActivity);
        getBulletContext().setClientComponent(this.e);
        super.parseSchema();
    }

    public final void setSecureInfo() {
        getBulletContext().getMonitorCallback().LJJIIJ("on_container_created_start");
        ArgusContainerDelegate argusContainerDelegate = getBulletContext().getArgusContainerDelegate();
        if (argusContainerDelegate != null) {
            argusContainerDelegate.LIZIZ(this.a, C1524020peX.LIZ(getBulletContext(), ArgusContainerCreateType.Activity));
        }
        getBulletContext().getMonitorCallback().LJJIIJ("on_container_created_end");
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityCreated(Bundle bundle) {
        setSecureInfo();
    }

    @Override // X.InterfaceC1535690pxM
    public final void LJIILJJIL(AbstractC1535720pxP pageComponent) {
        Intrinsics.checkNotNullParameter(pageComponent, "pageComponent");
        setUiComponent(pageComponent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1535500px3(C1535540px7 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Activity activity = builder.LJIIJ;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        this.a = activity;
        this.e = builder.LJIIL;
    }

    @Override // X.InterfaceC1498490ozM
    public final boolean LJIIIIZZ(String titleBarBgColor) {
        Intrinsics.checkNotNullParameter(titleBarBgColor, "titleBarBgColor");
        C1535560px9 c1535560px9 = this.d;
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
            C1535560px9 c1535560px92 = this.d;
            if (c1535560px92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            } else {
                c1535560px9 = c1535560px92;
            }
            c1535560px9.LJIIJJI();
            return;
        }
        C1535560px9 c1535560px93 = this.d;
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
        C1535560px9 c1535560px9 = this.d;
        if (c1535560px9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            c1535560px9 = null;
        }
        c1535560px9.LJIIJ(titleColor);
        return true;
    }

    @Override // X.InterfaceC1498500ozN
    public final boolean setStatusBarBgColor(String statusBarBgColor) {
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        C1535560px9 c1535560px9 = this.d;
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
        C1535560px9 c1535560px9 = this.d;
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
        C1535560px9 c1535560px9 = this.d;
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

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onConfigurationChanged: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXPageContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer, com.bytedance.android.anniex.base.container.IContainer
    public final void onCreate(Bundle bundle) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onCreate: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXPageContainer", StringBuilderCache.release(sb), null, null);
        setContainerVisible(true);
        registerWeakHolder(InterfaceC1498490ozM.class, this);
    }

    @Override // X.InterfaceC1535680pxL
    public final void LIZ(View view) {
        ViewGroup frameLayout;
        setRootView(view);
        C1535560px9 c1535560px9 = null;
        if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
            frameLayout = new FrameLayout(this.a);
        }
        setParentViewGroup(frameLayout);
        Activity activity = this.a;
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.d = new C1535560px9(activity, this, (ViewGroup) rootView);
        initUi();
        C1535570pxA c1535570pxA = this.c;
        if (c1535570pxA != null) {
            C1535560px9 c1535560px92 = this.d;
            if (c1535560px92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                c1535560px92 = null;
            }
            c1535560px92.getClass();
            HybridLogger.INSTANCE.i("StatusBarAndNavImp", "init navigation bar", null, null);
            BooleanParam booleanParam = c1535570pxA.LIZJ;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hideNavBar");
                booleanParam = null;
            }
            if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                c1535560px92.LIZ();
            } else {
                c1535560px92.LJIIJJI();
                UIColorParam uIColorParam = c1535570pxA.LJ;
                if (uIColorParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navBarColor");
                    uIColorParam = null;
                }
                Integer value = uIColorParam.getValue();
                if (value != null) {
                    int iIntValue = value.intValue();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1535560px92.LIZJ, R.id.azi);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iIntValue);
                    }
                }
                StringParam stringParam = c1535570pxA.LJIIJJI;
                if (stringParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                    stringParam = null;
                }
                String value2 = stringParam.getValue();
                if (value2 != null) {
                    c1535560px92.LJIIIZ(value2);
                }
                AutoRTLImageView autoRTLImageView = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1535560px92.LIZJ, R.id.azl);
                if (autoRTLImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS40S0100000_2(c1535560px92, 47));
                } else {
                    autoRTLImageView = null;
                }
                UIColorParam uIColorParam2 = c1535570pxA.LJIIL;
                if (uIColorParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleColor");
                    uIColorParam2 = null;
                }
                Integer value3 = uIColorParam2.getValue();
                if (value3 != null) {
                    int iIntValue2 = value3.intValue();
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1535560px92.LIZJ, R.id.azs);
                    if (textView != null) {
                        textView.setTextColor(iIntValue2);
                    }
                    if (autoRTLImageView != null) {
                        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(c1535560px92.LIZ.getResources(), R.drawable.__res_0x7f08315d, c1535560px92.LIZ.getTheme());
                        if (vectorDrawableCompatCreate != null) {
                            vectorDrawableCompatCreate.setTint(iIntValue2);
                        } else {
                            vectorDrawableCompatCreate = null;
                        }
                        autoRTLImageView.setImageDrawable(vectorDrawableCompatCreate);
                    }
                }
            }
            C1535560px9 c1535560px93 = this.d;
            if (c1535560px93 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                c1535560px93 = null;
            }
            c1535560px93.LIZLLL(c1535570pxA);
            C1535560px9 c1535560px94 = this.d;
            if (c1535560px94 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
                c1535560px94 = null;
            }
            c1535560px94.LIZJ(this.a.getWindow(), c1535570pxA);
            C1535560px9 c1535560px95 = this.d;
            if (c1535560px95 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusBarAndNavImp");
            } else {
                c1535560px9 = c1535560px95;
            }
            c1535560px9.LIZIZ(c1535570pxA, getBid());
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onCreateView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXPageContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void onWebPageFinish(WebView webView, String str) {
        super.onWebPageFinish(webView, str);
    }

    @Override // com.bytedance.android.anniex.container.AnnieXContainer
    public final void onWebScrollChanged(int i, int i2, int i3, int i4) {
        super.onWebScrollChanged(i, i2, i3, i4);
    }
}
