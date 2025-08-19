package com.bytedance.android.anniex.lite;

import X.AbstractC1539970q4G;
import X.C1521950pbC;
import X.C1535100pwP;
import X.C1535730pxQ;
import X.C1535790pxW;
import X.C679800Qel;
import X.InterfaceC1535520px5;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLiteFragment extends AppCompatDialogFragment implements IRouterAbilityProvider, SceneInterface {
    public static final C1535790pxW Companion = new Object() { // from class: X.0pxW
    };
    public C1535100pwP builder;
    public String currentBid;
    public String currentSchema;
    public String currentSessionId;
    public C679800Qel lifecycleObserver;
    public C1535730pxQ listener;
    public AnnieXLitePageContainer pageContainer;
    public final Lazy pageDelegate$delegate;
    public Intent pageIntent;
    public View rootView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/anniex/lite/AnnieXLiteFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnnieXLiteFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_anniex_lite_AnnieXLiteFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public void close() {
        dismissAllowingStateLoss();
    }

    public final String getCurrentSchema() {
        return this.currentSchema;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBulletTag() {
        return IRouterAbilityProvider.DefaultImpls.getBulletTag(this);
    }

    private final InterfaceC1535520px5 getPageDelegate() {
        return (InterfaceC1535520px5) this.pageDelegate$delegate.getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBid() {
        String str;
        C1535100pwP c1535100pwP = this.builder;
        if (c1535100pwP == null || (str = c1535100pwP.LIZIZ) == null) {
            return this.currentBid;
        }
        return str;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getContainerId() {
        String containerId;
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer == null || (containerId = annieXLitePageContainer.getContainerId()) == null) {
            return "";
        }
        return containerId;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public Uri getSchema() {
        String currentUrl;
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            currentUrl = annieXLitePageContainer.getCurrentUrl();
        } else {
            currentUrl = null;
        }
        return Uri.parse(currentUrl);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.onStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Qel] */
    public AnnieXLiteFragment() {
        this.currentBid = "default_bid";
        this.pageDelegate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 34));
        this.lifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0Qel
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume(lifecycleOwner);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume(LifecycleOwner source) {
                Intent intent;
                Intrinsics.checkNotNullParameter(source, "source");
                AnnieXLiteFragment annieXLiteFragment = this.a;
                Intent intent2 = annieXLiteFragment.pageIntent;
                FragmentActivity activity = annieXLiteFragment.getActivity();
                if (activity != null) {
                    intent = activity.getIntent();
                } else {
                    intent = null;
                }
                if (!Intrinsics.areEqual(intent2, intent)) {
                    this.a.dismissAllowingStateLoss();
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1535730pxQ c1535730pxQ = this.listener;
        if (c1535730pxQ != null) {
            c1535730pxQ.LIZ(this.pageContainer);
        }
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.release();
        }
        this.pageContainer = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.onPause();
        }
        AnnieXLitePageContainer annieXLitePageContainer2 = this.pageContainer;
        if (annieXLitePageContainer2 != null) {
            annieXLitePageContainer2.enterBackground();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.onResume();
        }
        AnnieXLitePageContainer annieXLitePageContainer2 = this.pageContainer;
        if (annieXLitePageContainer2 != null) {
            annieXLitePageContainer2.enterForeground();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1535730pxQ c1535730pxQ = this.listener;
        if (c1535730pxQ != null) {
            c1535730pxQ.LIZIZ(this.pageContainer);
        }
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.onStart();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBundle() {
        Bundle bundle;
        String string;
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            String value = new StringParam(annieXLitePageContainer.getAnnieXContext().f.LIZ, "bundle", null).getValue();
            if (value == null) {
                C1535100pwP c1535100pwP = this.builder;
                if (c1535100pwP != null && (bundle = c1535100pwP.LIZJ) != null && (string = bundle.getString("__x_param_bundle")) != null) {
                    return string;
                }
            } else {
                return value;
            }
        }
        return "";
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getChannel() {
        Bundle bundle;
        String string;
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            String value = new StringParam(annieXLitePageContainer.getAnnieXContext().f.LIZ, "channel", null).getValue();
            if (value == null) {
                C1535100pwP c1535100pwP = this.builder;
                if (c1535100pwP != null && (bundle = c1535100pwP.LIZJ) != null && (string = bundle.getString("__x_param_channel")) != null) {
                    return string;
                }
            } else {
                return value;
            }
        }
        return "";
    }

    public final void setListener$anniex_release(C1535730pxQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1535730pxQ c1535730pxQ = this.listener;
    }

    public final void setPageContainer$anniex_release(AnnieXLitePageContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.pageContainer = container;
        container.g = getPageDelegate();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.setUserVisibleHint(z);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("bid", this.currentBid);
        outState.putString("__x_inner_schema", this.currentSchema);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnnieXLiteFragment(C1535100pwP builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.currentBid = builder.LIZIZ;
        this.currentSchema = builder.LIZJ.getString("__x_inner_schema");
        this.currentSessionId = builder.LIZJ.getString("__x_session_id");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intent intent;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        this.pageIntent = intent;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (lifecycle = activity2.getLifecycle()) != null) {
            lifecycle.addObserver(this.lifecycleObserver);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ((ArrayList) LitePageService.e).remove(this);
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.release();
        }
        InterfaceC1535520px5 pageDelegate = getPageDelegate();
        if (pageDelegate != null) {
            pageDelegate.onRelease();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.lifecycleObserver);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        AnnieXLitePageContainer annieXLitePageContainer;
        super.onCreate(bundle);
        if (bundle != null) {
            String string = bundle.getString("bid");
            if (string == null) {
                string = "default_bid";
            }
            this.currentBid = string;
            this.currentSchema = bundle.getString("__x_inner_schema");
            this.currentSessionId = bundle.getString("__x_session_id");
            C1535100pwP c1535100pwP = new C1535100pwP();
            String str = this.currentBid;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1535100pwP.LIZIZ = str;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            c1535100pwP.LIZ = fragmentActivityRequireActivity;
            c1535100pwP.LIZIZ(bundle);
            this.builder = c1535100pwP;
        }
        if (!C1521950pbC.LIZ(getContext(), this.currentBid, "AnnieXLiteFragment") && IConditionCallKt.enableAnnieXLitePageClose()) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryInitAnnieXIfNeed failed, bid = ");
            sb.append(this.currentBid);
            hybridLogger.i("AnnieXLiteFragment", StringBuilderCache.release(sb), null, null);
            dismissAllowingStateLoss();
            return;
        }
        if (this.pageContainer == null) {
            C1535100pwP c1535100pwP2 = this.builder;
            if (c1535100pwP2 != null) {
                annieXLitePageContainer = new AnnieXLitePageContainer(c1535100pwP2);
            } else {
                annieXLitePageContainer = null;
            }
            this.pageContainer = annieXLitePageContainer;
            if (annieXLitePageContainer != null) {
                annieXLitePageContainer.g = getPageDelegate();
            }
        }
        AnnieXLitePageContainer annieXLitePageContainer2 = this.pageContainer;
        if (annieXLitePageContainer2 != null) {
            InterfaceC1535520px5 pageDelegate = getPageDelegate();
            if (pageDelegate != null) {
                C1535100pwP c1535100pwP3 = this.builder;
                if (c1535100pwP3 == null || (bundle2 = c1535100pwP3.LIZJ) == null) {
                    bundle2 = new Bundle();
                }
                pageDelegate.LJFF(this, bundle2);
            }
            annieXLitePageContainer2.b = this;
        }
        AnnieXLitePageContainer annieXLitePageContainer3 = this.pageContainer;
        if (annieXLitePageContainer3 != null) {
            annieXLitePageContainer3.onCreate(bundle);
        }
    }

    public final void loadSchema(String schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        AnnieXLitePageContainer annieXLitePageContainer = this.pageContainer;
        if (annieXLitePageContainer != null) {
            annieXLitePageContainer.loadSchema(schema, map);
        }
        this.currentSchema = schema;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AnnieXLitePageContainer annieXLitePageContainer;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() == null && (str = this.currentSessionId) != null) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String str2 = this.currentBid;
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Container;
            monitorManager.getClass();
            MonitorManager.LJIIIZ(str2, str, errStage, "open_dialog_fragment_with_no_activity");
        }
        if (this.rootView != null) {
            AnnieXLitePageContainer annieXLitePageContainer2 = this.pageContainer;
        }
        C1535730pxQ c1535730pxQ = this.listener;
        String str3 = this.currentSchema;
        if (str3 != null && (annieXLitePageContainer = this.pageContainer) != null) {
            annieXLitePageContainer.loadSchema(str3, null);
        }
    }

    public void com_bytedance_android_anniex_lite_AnnieXLiteFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        InterfaceC1535520px5 pageDelegate = getPageDelegate();
        if (pageDelegate != null) {
            pageDelegate.onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        AnnieXLitePageContainer annieXLitePageContainer;
        InterfaceC1535520px5 pageDelegate;
        AnnieXLitePageContainer annieXLitePageContainer2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1535730pxQ c1535730pxQ = this.listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0259, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        AnnieXLitePageContainer annieXLitePageContainer3 = this.pageContainer;
        if (annieXLitePageContainer3 != null) {
            annieXLitePageContainer3.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (this.rootView != null && (annieXLitePageContainer = this.pageContainer) != null && (pageDelegate = getPageDelegate()) != null) {
            View view = this.rootView;
            Intrinsics.checkNotNull(view);
            AbstractC1539970q4G abstractC1539970q4GLJII = pageDelegate.LJII(view, annieXLitePageContainer);
            if (abstractC1539970q4GLJII != null && (annieXLitePageContainer2 = this.pageContainer) != null) {
                annieXLitePageContainer2.LJIIL(abstractC1539970q4GLJII);
            }
        }
        return this.rootView;
    }
}
