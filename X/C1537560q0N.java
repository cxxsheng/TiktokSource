package X;

import X.C1537560q0N;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.business.container.view.CustomViewUtils;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q0N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537560q0N implements InterfaceC1535520px5, IInnerHybridFragment, InterfaceC1480810oWq {
    public AbstractC1432180nGP a;
    public IContainer b;
    public View c;
    public DialogFragment d;
    public Fragment e;
    public C1528280plP f;
    public boolean g = true;
    public final C1537590q0Q h = new OnBackPressedCallback() { // from class: X.0q0Q
        @Override // androidx.activity.OnBackPressedCallback
        public final void handleOnBackPressed() {
            IContainer iContainer = this.LIZ.b;
            if (iContainer != null) {
                iContainer.canBackPress();
            }
            try {
                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.lit.AnnieXLiveLitePageDelegate$backPressedCallBack$1", "com_bytedance_android_annie_business_lite_AnnieXLiveLitePageDelegate$backPressedCallBack$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        {
            super(false);
        }
    };
    public final List<HybridFragment.ILifeCycleListener> i = new ArrayList();

    @Override // X.InterfaceC1480810oWq
    public final void setCloseByGesture(boolean z) {
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public final AbstractC1432180nGP getLoadingFragment() {
        return this.a;
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZJ() {
        IContainer iContainer = this.b;
        if (iContainer != null) {
            final String str = "containerShouldClose";
            iContainer.sendEvent(new IEvent() { // from class: X.0q0O
                public final /* synthetic */ boolean LIZIZ = true;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return str;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    if (this.LIZIZ) {
                        jSONObject.put("type", "systemBack");
                    }
                    return jSONObject;
                }
            });
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void onRelease() {
        this.b = null;
        this.a = null;
        this.d = null;
        this.e = null;
        this.f = null;
        ((ArrayList) this.i).clear();
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public final void registerOnRequestPermissionsCallBack(InterfaceC1539310q3C onRequestPermissionsCallBack) {
        Intrinsics.checkNotNullParameter(onRequestPermissionsCallBack, "onRequestPermissionsCallBack");
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        contextProviderFactory.registerWeakHolder(IInnerHybridFragment.class, this);
        contextProviderFactory.registerWeakHolder(InterfaceC1480810oWq.class, this);
    }

    @Override // X.InterfaceC1480810oWq
    public final void enableClose(boolean z) {
        IContainer iContainer = this.b;
        if (iContainer != null) {
            iContainer.interceptBackPress(!z);
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void LJ(boolean z) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        IContainer iContainer = this.b;
        if (iContainer != null) {
            iContainer.sendEvent(new IEvent(jSONObject) { // from class: X.0q0P
                public final JSONObject LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "H5_visibilityChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Override // X.InterfaceC1535520px5
    public final List<Object> LJIIIIZZ(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1527570pkG interfaceC1527570pkG = (InterfaceC1527570pkG) Annie.LJIIIZ(InterfaceC1527570pkG.class, "host");
        Application application = BulletEnv.Companion.getInstance().getApplication();
        String string = schema.toString();
        Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
        return interfaceC1527570pkG.LJJII(application, string);
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        if (!IConditionCallKt.annieXLiteExtraJSBFix()) {
            HybridLogger.INSTANCE.i("AnnieXLiveLitePageDelegate", "开关关闭，不注入额外jsb", null, null);
            return;
        }
        Fragment fragment = this.d;
        if (fragment == null) {
            fragment = this.e;
        }
        JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
        Context context = (Context) contextProviderFactory.provideInstance(Context.class);
        if (fragment != null) {
            Iterator<T> it = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).provideStateFulFragmentMethods(fragment).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ((ArrayList) this.i).add(entry.getValue());
                if (jSBridgeManager != null) {
                    jSBridgeManager.registerMethod((String) entry.getKey(), (BaseStatefulMethod.Provider) entry.getValue());
                }
            }
        }
        if (IConditionCallKt.enableECStatefulMethodsFragmentSceneFix() && context != null && fragment != null) {
            JSBridgeService.INSTANCE.getClass();
            Iterator it2 = ((CopyOnWriteArraySet) JSBridgeService.LIZIZ).iterator();
            while (it2.hasNext()) {
                Iterator<T> it3 = ((BaseJSBridgeMethodFactory) it2.next()).provideProxyStateFulFragmentMethods(context, fragment).entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it3.next();
                    String str = (String) entry2.getKey();
                    FragmentStateFulProvider fragmentStateFulProvider = (FragmentStateFulProvider) entry2.getValue();
                    ((ArrayList) this.i).add(fragmentStateFulProvider);
                    if (jSBridgeManager != null) {
                        jSBridgeManager.registerMethod(str, fragmentStateFulProvider);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void LJFF(DialogFragment dialogFragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.d = dialogFragment;
    }

    @Override // X.InterfaceC1535520px5
    public final void LJI(Fragment fragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.e = fragment;
    }

    @Override // X.InterfaceC1535520px5
    public final AbstractC1539970q4G LJII(final View rootView, final AnnieXLitePageContainer iContainer) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(iContainer, "iContainer");
        return new AbstractC1539970q4G() { // from class: com.bytedance.android.annie.business.lite.AnnieXLiveLitePageDelegate$createLiteComponent$1
            @Override // X.AbstractC1535330pwm
            public final boolean LJ() {
                Annie.LIZ.getClass();
                return Annie.LIZIZ;
            }

            @Override // X.AbstractC1535330pwm
            public final void LIZ() {
                FragmentActivity activity;
                DialogFragment dialogFragment;
                Dialog dialog;
                DialogFragment dialogFragment2;
                DialogFragment dialogFragment3 = this.d;
                if (dialogFragment3 != null && (activity = dialogFragment3.getActivity()) != null) {
                    C1537560q0N c1537560q0N = this;
                    if (!activity.isDestroyed() && (dialogFragment = c1537560q0N.d) != null && (dialog = dialogFragment.getDialog()) != null && dialog.isShowing() && (dialogFragment2 = c1537560q0N.d) != null) {
                        dialogFragment2.dismiss();
                    }
                }
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZIZ() {
                ViewGroup frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ay8);
                if (frameLayout == null) {
                    frameLayout = new FrameLayout(rootView.getContext());
                }
                this.getClass();
                Context context = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "rootView.context");
                IContainer iContainer2 = iContainer;
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("theme", "default"), TuplesKt.to("is_popup", "false"), TuplesKt.to("is_bottom_popup", "false"));
                this.getClass();
                return CustomViewUtils.LIZ(frameLayout, context, iContainer2, mapHashMapOf, "host");
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZJ() {
                ViewGroup frameLayout;
                if (this.g) {
                    return null;
                }
                View view = rootView;
                if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
                    frameLayout = new FrameLayout(rootView.getContext());
                }
                Context context = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "rootView.context");
                this.getClass();
                return CustomViewUtils.LIZIZ(context, "host", new ALambdaS915S0100000_31(this, 18), frameLayout);
            }

            @Override // X.AbstractC1535330pwm
            public final void LIZLLL(boolean z) {
                setEnabled(z);
            }
        };
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public final void requestPermissionsProxy(String[] permissions, int i) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        DialogFragment dialogFragment = this.d;
        if (dialogFragment != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(dialogFragment, permissions, i);
        }
        Fragment fragment = this.e;
        if (fragment != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(fragment, permissions, i);
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZLLL(View rootView, IContainer iContainer, C1528280plP annieXContext) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(iContainer, "iContainer");
        Intrinsics.checkNotNullParameter(annieXContext, "annieXContext");
        this.c = rootView;
        this.b = iContainer;
        this.f = annieXContext;
        SchemaModelUnion schemaModelUnion = annieXContext.f;
        if (schemaModelUnion != null) {
            Integer value = new UIColorParam(schemaModelUnion.LIZ, "content_bg_color", null).getValue();
            Integer value2 = new UIColorParam(schemaModelUnion.LIZ, "web_bg_color", null).getValue();
            Boolean value3 = new BooleanParam(schemaModelUnion.LIZ, "hide_loading", Boolean.TRUE).getValue();
            if (value3 != null) {
                zBooleanValue = value3.booleanValue();
            } else {
                zBooleanValue = true;
            }
            this.g = zBooleanValue;
            if (value != null) {
                int iIntValue = value.intValue();
                View view = this.c;
                if (view != null) {
                    view.setBackgroundColor(iIntValue);
                }
            }
            if (value2 != null) {
                int iIntValue2 = value2.intValue();
                View view2 = this.c;
                if (view2 != null) {
                    view2.setBackgroundColor(iIntValue2);
                }
            }
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        InterfaceC1535680pxL interfaceC1535680pxL;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: ");
        C1528280plP c1528280plP = this.f;
        if (c1528280plP != null) {
            str = c1528280plP.e;
        } else {
            str = null;
        }
        sb.append(str);
        hybridLogger.i("AnnieXLiveLitePageDelegate", StringBuilderCache.release(sb), null, null);
        Iterator<HybridFragment.ILifeCycleListener> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
        IContainer iContainer = this.b;
        if ((iContainer instanceof InterfaceC1535680pxL) && (interfaceC1535680pxL = (InterfaceC1535680pxL) iContainer) != null) {
            interfaceC1535680pxL.onActivityResult(i, i2, intent);
        }
    }
}
