package X;

import O.O;
import Y.AConsumerS118S0100000_31;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538690q2C implements InterfaceC1535680pxL {
    public FragmentActivity a;
    public final IContainer b;
    public AnnieXLiveContext c;
    public InterfaceC1539430q3O d;
    public Disposable e;
    public InterfaceC1539260q37 f;
    public InterfaceC1539310q3C g;
    public final List<HybridFragment.ILifeCycleListener> h;
    public final String i;
    public boolean j;
    public final Boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3403m;
    public AnnieXLiveHybridComponent n;
    public C1538560q1z o;
    public ViewGroup p;
    public final C1538780q2L q;
    public final C1538810q2O r;
    public boolean s;

    public final void LIZJ() {
        this.d = ((InterfaceC1426770n7g) LJ(InterfaceC1426770n7g.class)).LJJLL(this.b, this.a);
        this.e = Observable.timer(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(this, 6), new AConsumerS118S0100000_31(this, 7));
    }

    public final void LJIIJ() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1539430q3O interfaceC1539430q3O = this.d;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(false);
        }
    }

    public final void LJIIZILJ() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        ((ArrayList) this.h).clear();
        AnnieXLiveHybridComponent annieXLiveHybridComponent = this.n;
        if (annieXLiveHybridComponent != null) {
            annieXLiveHybridComponent.release();
        }
        this.n = null;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStart() {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onStart();
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onStop() {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onStop();
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onDestroy() {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get("caijing", AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJ(null, this.b);
        }
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onDestroy();
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            AnnieFragmentManager.LJ(fragmentActivity, this.b.getContainerId(), true);
        }
        this.a = null;
        this.c = null;
        this.e = null;
        this.d = null;
    }

    @Override // X.InterfaceC1535680pxL
    public final void onPause() {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onPause();
        }
        this.b.sendEvent(new C1539220q33(false));
        InterfaceC1539430q3O interfaceC1539430q3O = this.d;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(false);
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null && fragmentActivity.isFinishing()) {
            AnnieFragmentManager.LJ(this.a, this.b.getContainerId(), false);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onResume() {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onResume();
        }
        this.b.sendEvent(new C1539220q33(true));
        InterfaceC1539430q3O interfaceC1539430q3O = this.d;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(true);
        }
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get("caijing", AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJLI(null, this.b);
        }
    }

    public final <T extends InterfaceC646602Xl> T LJ(Class<? extends T> cls) {
        String bizKey;
        AnnieXLiveContext annieXLiveContext = this.c;
        if (annieXLiveContext == null || (bizKey = annieXLiveContext.getBizKey()) == null) {
            bizKey = "host";
        }
        return (T) Annie.LJIIIZ(cls, bizKey);
    }

    @Override // X.InterfaceC1535680pxL
    public final void LIZ(View view) {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        ViewGroup viewGroup = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        }
        this.p = viewGroup;
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.LIZ(view);
        }
    }

    public final void LJIJ(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===setJSBridgeListener ");
        sb.append(this.i);
        sb.append(" ===");
        hybridLogger.i("AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), null, null);
        AnnieXLiveHybridComponent annieXLiveHybridComponent = this.n;
        if (annieXLiveHybridComponent != null) {
            annieXLiveHybridComponent.setJSBridgeListener(listener);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onConfigurationChanged(Configuration newConfig) {
        InterfaceC1535680pxL interfaceC1535680pxL;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onConfigurationChanged(newConfig);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void setUserVisibleHint(boolean z) {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.setUserVisibleHint(z);
        }
    }

    public final void LJIIIIZZ(WebView webView) {
        BooleanParam booleanParam;
        Boolean value;
        C1538560q1z c1538560q1z = this.o;
        if (c1538560q1z != null && (booleanParam = c1538560q1z.LJFF) != null && (value = booleanParam.getValue()) != null && value.booleanValue()) {
            ShareInfo shareInfo = (ShareInfo) this.f3403m.getValue();
            String url = webView.getUrl();
            if (url == null) {
                url = "";
            }
            shareInfo.setUrl(url);
            webView.evaluateJavascript("document.title", new ValueCallback() { // from class: X.0q2n
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ((ShareInfo) this.LIZ.f3403m.getValue()).setTitle(C1538720q2F.LJ((String) obj));
                }
            });
            webView.evaluateJavascript("document.getElementsByName('description')[0].content", new ValueCallback() { // from class: X.0q2o
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ((ShareInfo) this.LIZ.f3403m.getValue()).setDescription(C1538720q2F.LJ((String) obj));
                }
            });
            webView.evaluateJavascript("document.getElementsByTagName('link')[0].href", new ValueCallback() { // from class: X.0q2p
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ((ShareInfo) this.LIZ.f3403m.getValue()).setImage(C1538720q2F.LJ((String) obj));
                }
            });
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityCreated(Bundle bundle) {
        LoggerContext logContext;
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", this.i));
        AnnieXLiveContext annieXLiveContext = this.c;
        if (annieXLiveContext != null) {
            logContext = annieXLiveContext.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLivePopAndPageComm", "on_activity_created", mapMapOf, logContext);
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onActivityCreated(bundle);
        }
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get("caijing", AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLIL(null, this.b, bundle);
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onViewCreated(View view, Bundle bundle) {
        LoggerContext logContext;
        InterfaceC1535680pxL interfaceC1535680pxL;
        Intrinsics.checkNotNullParameter(view, "view");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", this.i));
        AnnieXLiveContext annieXLiveContext = this.c;
        LoggerContext logContext2 = null;
        if (annieXLiveContext != null) {
            logContext = annieXLiveContext.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLivePopAndPageComm", "on_view_created", mapMapOf, logContext);
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            IContainer iContainer = this.b;
            if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
                interfaceC1535680pxL.onViewCreated(viewGroup, bundle);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        Map<String, ? extends Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", "onViewCreated: rootView is null"));
        AnnieXLiveContext annieXLiveContext2 = this.c;
        if (annieXLiveContext2 != null) {
            logContext2 = annieXLiveContext2.getLogContext();
        }
        hybridLogger.e("AnnieXLivePopAndPageComm", "rootView_is_null", mapMapOf2, logContext2);
    }

    public final void LJIILLIIL(JSBridgeManager manager, Fragment fragment) {
        HybridFragment hybridFragment;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Iterator<T> it = ((InterfaceC1426770n7g) LJ(InterfaceC1426770n7g.class)).provideStateFulFragmentMethods(fragment).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((ArrayList) this.h).add(entry.getValue());
            manager.registerMethod((String) entry.getKey(), (BaseStatefulMethod.Provider) entry.getValue());
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            JSBridgeService.INSTANCE.getClass();
            Iterator it2 = ((CopyOnWriteArraySet) JSBridgeService.LIZIZ).iterator();
            while (it2.hasNext()) {
                BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) it2.next();
                if (IConditionCallKt.enableECStatefulMethodsFragmentSceneFix()) {
                    Iterator<T> it3 = baseJSBridgeMethodFactory.provideProxyStateFulFragmentMethods(fragmentActivity, fragment).entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it3.next();
                        ((ArrayList) this.h).add(entry2.getValue());
                        manager.registerMethod((String) entry2.getKey(), (BaseStatefulMethod.Provider) entry2.getValue());
                    }
                } else if ((fragment instanceof HybridFragment) && (hybridFragment = (HybridFragment) fragment) != null) {
                    Iterator<T> it4 = baseJSBridgeMethodFactory.provideProxyStateFulFragmentMethods((Context) fragmentActivity, hybridFragment).entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it4.next();
                        ((ArrayList) this.h).add(entry3.getValue());
                        manager.registerMethod((String) entry3.getKey(), (BaseStatefulMethod.Provider) entry3.getValue());
                    }
                }
            }
            InterfaceC1539260q37 interfaceC1539260q37LJJIJ = ((InterfaceC1426770n7g) LJ(InterfaceC1426770n7g.class)).LJJIJ(fragmentActivity, fragment);
            this.f = interfaceC1539260q37LJJIJ;
            if (interfaceC1539260q37LJJIJ != null) {
                manager.registerMethod("calendar", interfaceC1539260q37LJJIJ.provide());
            }
        }
    }

    @Override // X.InterfaceC1535680pxL
    public final void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: ");
        sb.append(this.i);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), this.c);
        Iterator<HybridFragment.ILifeCycleListener> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onActivityResult(i, i2, intent);
        }
    }

    public final void LJIILL(int i, String[] permissions, int[] grantResults) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        try {
            InterfaceC1539260q37 interfaceC1539260q37 = this.f;
            if (interfaceC1539260q37 != null) {
                interfaceC1539260q37.onRequestPermissionsResult(i, permissions, grantResults);
            }
            InterfaceC1539310q3C interfaceC1539310q3C = this.g;
            if (interfaceC1539310q3C != null) {
                interfaceC1539310q3C.onRequestPermissionsResult(i, permissions, grantResults);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.con.ann33", "oreper4res", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRequestPermissionsResult===>");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), null, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0q2L] */
    public C1538690q2C(FragmentActivity fragmentActivity, IContainer container, AnnieXLiveContext annieXLiveContext) {
        String strValueOf;
        Uri uri;
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = fragmentActivity;
        this.b = container;
        this.c = annieXLiveContext;
        this.h = new ArrayList();
        this.i = "unknown";
        this.k = AnnieConfigSettingKeys.DISABLE_WEB_VIEW_RETRY_RESOURCE.LIZ();
        this.l = true;
        this.f3403m = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(15));
        try {
            AnnieXLiveContext annieXLiveContext2 = this.c;
            if (annieXLiveContext2 == null || (uri = annieXLiveContext2.getUri()) == null || (strValueOf = uri.getQueryParameter("url")) == null) {
                AnnieXLiveContext annieXLiveContext3 = this.c;
                strValueOf = String.valueOf(annieXLiveContext3 != null ? annieXLiveContext3.getUri() : null);
            }
            this.i = strValueOf;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.con.ann33", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C0XNP.LIZIZ(HybridLogger.INSTANCE, "AnnieXLivePopAndPageComm", O.C("init: ", this.i), this.c);
        new LynxViewClient() { // from class: X.0q3G
        };
        this.q = new AbstractC1535220pwb() { // from class: X.0q2L
            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container2) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container2, "container");
                super.LJIIIIZZ(schema, container2);
                C1538690q2C c1538690q2C = this.LIZ;
                c1538690q2C.b.onVisibleChange(true, Boolean.FALSE);
                InterfaceC1539430q3O interfaceC1539430q3O = c1538690q2C.d;
                if (interfaceC1539430q3O != null) {
                    interfaceC1539430q3O.LIZ(true);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJ(String schema, IContainer container2) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container2, "container");
                super.LJ(schema, container2);
                C1538690q2C c1538690q2C = this.LIZ;
                if (c1538690q2C.n == null) {
                    C0XNP.LIZ(HybridLogger.INSTANCE, "AnnieXLivePopAndPageComm", "===onKitViewCreate AnnieXLiveComponent is null===", c1538690q2C.c);
                }
                AnnieXLiveHybridComponent annieXLiveHybridComponent = this.LIZ.n;
                if (annieXLiveHybridComponent != null) {
                    annieXLiveHybridComponent.LJFF(schema);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJII(String schema, IContainer container2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container2, "container");
                super.LJII(schema, container2);
                ViewGroup viewGroup = this.LIZ.p;
                if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ay8)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LIZJ(String schema, AnnieXContainer container2, Throwable throwable) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup viewGroup;
                InterfaceC1538840q2R commonLifecycle;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container2, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LIZJ(schema, container2, throwable);
                AnnieXLiveContext annieXLiveContext4 = this.LIZ.c;
                if (annieXLiveContext4 != null && (commonLifecycle = annieXLiveContext4.getCommonLifecycle()) != null) {
                    String message = throwable.getMessage();
                    if (message == null) {
                        message = "unknow message";
                    }
                    if (commonLifecycle.onFallback(LivePhotoEditExperiments.DEFAULT, message)) {
                        return;
                    }
                }
                if (!AnnieConfigSettingKeys.TRY_FIX_BG_COLOR_ON_RELOAD.LIZ().booleanValue() && Intrinsics.areEqual(container2.getViewType(), "page") && (viewGroup = this.LIZ.p) != null) {
                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("white"));
                }
                container2.hideLoading();
                ViewGroup viewGroup2 = this.LIZ.p;
                if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ay8)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJI(String schema, IContainer container2, Throwable throwable) {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container2, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LJI(schema, container2, throwable);
                C1538690q2C c1538690q2C = this.LIZ;
                c1538690q2C.j = true;
                Boolean disableWebViewLoad = c1538690q2C.k;
                Intrinsics.checkNotNullExpressionValue(disableWebViewLoad, "disableWebViewLoad");
                if (disableWebViewLoad.booleanValue()) {
                    C1538690q2C c1538690q2C2 = this.LIZ;
                    if (Intrinsics.areEqual(c1538690q2C2.b.getViewType(), "page") && (viewGroup = c1538690q2C2.p) != null) {
                        viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("white"));
                    }
                }
            }
        };
        this.r = new C1538810q2O(this);
    }
}
