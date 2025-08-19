package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0NYD, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NYD extends ECStoreTabKitFragmentBase {
    public static final /* synthetic */ int r = 0;

    public abstract QUIModule BV(ViewGroup viewGroup);

    public abstract <T extends QUIModule> Class<T> CV();

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/home/ECStoreTabKitFragmentV2";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECStoreTabKitFragmentV2";
    }

    @Override // X.AbstractC603220NeX, X.InterfaceC603750NfO
    public final Integer xE() {
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            return null;
        }
        return Integer.valueOf(R.id.g_a_res_0x7f0a3327);
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String queryParameter;
        Serializable serializable;
        ECStoreParam eCStoreParam;
        String strLJ;
        JSONObject jSONObjectLIZLLL;
        super.onCreate(bundle);
        if (!vV()) {
            return;
        }
        Bundle arguments = getArguments();
        JSONObject jSONObjectLIZLLL2 = null;
        if (arguments != null) {
            string = arguments.getString("schema");
        } else {
            string = null;
        }
        Uri uri = Uri.parse(string);
        this.j = uri;
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("source_btm_token");
        } else {
            queryParameter = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b6269", queryParameter);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("store_param");
        } else {
            serializable = null;
        }
        if ((serializable instanceof ECStoreParam) && (eCStoreParam = (ECStoreParam) serializable) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            boolean z = false;
            btmSDK.setBcmPageParams(PageFinder.via((Fragment) this), BcmParams.Companion.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_location", eCStoreParam.getEntranceLocation()))), false);
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                Context context = getContext();
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    jSONObjectLIZLLL = C0NYP.LIZLLL(activity);
                } else {
                    jSONObjectLIZLLL = null;
                }
                c599500NWnLIZ.LJJIJIL(context, eCStoreParam, jSONObjectLIZLLL, PageType.DEFAULT);
            }
            IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
            if (iPreConnectAbilityLIZ != null) {
                PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415750GBu.LIZ, null);
            }
            wV();
            ECStoreViewModel eCStoreViewModelZV = zV();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Uri uri2 = this.j;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                strLJ = C0NYP.LJ(activity2);
            } else {
                strLJ = null;
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                jSONObjectLIZLLL2 = C0NYP.LIZLLL(activity3);
            }
            eCStoreViewModelZV.zl1(contextRequireContext, eCStoreParam, uri2, strLJ, jSONObjectLIZLLL2, null);
            zV().gl1(getContext());
            zV().f.setBtmPageId(btmSDK.getPageId(PageFinder.via((Fragment) this)));
            Uri uri3 = this.j;
            if (uri3 != null && uri3.getBooleanQueryParameter("disable_enter_anim", false)) {
                z = true;
            }
            this.l = z;
            if (!z && !zV().i) {
                requireActivity().overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
            }
            C603250Nea c603250Nea = this.c;
            if (c603250Nea != null) {
                c603250Nea.x = true;
            }
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k.bind(CV(), null);
        this.e.bind(null, view, null);
        if (zV().f.getNeedShowMallBackView()) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0NYI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function2<String, WindowManager, Unit> function2;
                    WeakReference<Function2<String, WindowManager, Unit>> weakReference = ECStoreTabKitFragmentBase.p;
                    if (weakReference != null && (function2 = weakReference.get()) != null) {
                        function2.invoke("topTabMall", null);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.k;
        QUIModule qUIModuleBV = BV(viewGroup);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0NO8.LIZ(qUIManager, qUIModuleBV, contextRequireContext, this);
        zV().f7288m.LIZIZ(this, new AObjectS152S0100000_14(this, 36), false);
        Lifecycle lifecycle = getLifecycle();
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DialogFragment) {
            dialogFragment = (DialogFragment) parentFragment;
        } else {
            dialogFragment = null;
        }
        View viewRootView = this.k.rootView();
        Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type android.widget.FrameLayout");
        lifecycle.addObserver(new C0D59(dialogFragment, (FrameLayout) viewRootView, zV()));
        return this.k.rootView();
    }
}
