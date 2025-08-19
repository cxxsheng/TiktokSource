package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.cart.ICartFragment;
import com.bytedance.android.shopping.data.api.IECCartService;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1671, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1671 extends CommonPageFragment {
    public Fragment c;
    public boolean d;

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/cart/ShoppingCartFragmentDelegate";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingCartFragmentDelegate";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        ICartFragment iCartFragment;
        if (!z && this.d) {
            ActivityResultCaller activityResultCaller = this.c;
            if ((activityResultCaller instanceof ICartFragment) && (iCartFragment = (ICartFragment) activityResultCaller) != null) {
                iCartFragment.homePageFragmentResume();
            }
        }
        this.d = z;
        super.onHiddenChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IECCartService cartService;
        Map<String, String> mapEmptyMap;
        AnonymousClass1673 anonymousClass1673LIZ;
        C412330FzQ c412330FzQLIZ;
        Bundle routeParams;
        Set<String> setKeySet;
        String string;
        AnonymousClass1674.LIZ.compareAndSet(false, true);
        super.onCreate(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = getArguments();
        if (arguments != null && (setKeySet = arguments.keySet()) != null) {
            for (String str : setKeySet) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null && (string = arguments2.getString(str)) != null) {
                    linkedHashMap.put(str, string);
                }
            }
        }
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        Fragment cartFragmentInstance = null;
        if (homeRouteAbility != null && (routeParams = homeRouteAbility.getRouteParams()) != null) {
            Set<String> setKeySet2 = routeParams.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "keySet(...)");
            for (String str2 : setKeySet2) {
                Object obj = routeParams.get(str2);
                if ((obj instanceof String) && obj != null) {
                    linkedHashMap.put(str2, obj);
                }
            }
        }
        Context context = getContext();
        if (context != null) {
            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            if (iEShoppingService != null && (cartService = iEShoppingService.getCartService()) != null) {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("new_source_type", "homepage_bottom_tab"), TuplesKt.to("history_path", "homepage_bottom_tab"), TuplesKt.to("bottom_offset", String.valueOf(DimensUtilKt.getDp(Integer.valueOf(C14HE.LJIIIZ(activity))))));
                mapMutableMapOf.putAll(linkedHashMap);
                AnonymousClass1672 anonymousClass1672 = AnonymousClass1672.LIZLLL;
                if (anonymousClass1672 == null || (anonymousClass1673LIZ = anonymousClass1672.LIZ()) == null || (c412330FzQLIZ = anonymousClass1673LIZ.LIZ()) == null || (mapEmptyMap = c412330FzQLIZ.LIZ()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                AnonymousClass1672.LIZLLL = null;
                try {
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "home_page_mall_cart", 0).edit();
                    editorEdit.remove("home_page_cart_discount_bubble_info");
                    editorEdit.apply();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.mo.car2.car12", "clehismod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                mapMutableMapOf.putAll(mapEmptyMap);
                cartFragmentInstance = cartService.getCartFragmentInstance(context, mapMutableMapOf);
            }
            this.c = cartFragmentInstance;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Fragment fragment = this.c;
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.c6s, fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        view.setPadding(0, 0, 0, DimensUtilKt.getDp(Integer.valueOf(C14HE.LJIIIZ(activity))));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return C618600O7z.LIZ(context, R.layout.__res_0x7f0d07ab, viewGroup, false);
        }
        return null;
    }
}
