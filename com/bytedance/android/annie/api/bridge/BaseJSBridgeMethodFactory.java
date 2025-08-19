package com.bytedance.android.annie.api.bridge;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BaseJSBridgeMethodFactory {
    public final String businessType = "default";

    public String getBusinessType() {
        return this.businessType;
    }

    public Map<String, IJavaMethod> provideLegacyCacheableMethods() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> provideStatefulCacheableMethods() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> provideStatelessCacheableMethods() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, IJavaMethod> provideLegacySpecifiedMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> provideStateFulFragmentMethods(HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> provideStateLessFragmentMethods(HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> provideStatefulSpecifiedMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> provideStatelessSpecifiedMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, IJavaMethod> provideLegacyMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(provideLegacyCacheableMethods(), provideLegacySpecifiedMethods(manager));
    }

    public Map<String, BaseStatefulMethod.Provider> provideStatefulMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(provideStatefulCacheableMethods(), provideStatefulSpecifiedMethods(manager));
    }

    public Map<String, BaseStatelessMethod<?, ?>> provideStatelessMethods(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(provideStatelessCacheableMethods(), provideStatelessSpecifiedMethods(manager));
    }

    public Map<String, IJavaMethod> provideDialogFragmentLegacyMethods(Activity activity, HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> provideDialogFragmentStatefulMethods(Activity activity, HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> provideDialogFragmentStatusLessMethods(Activity activity, HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, IJavaMethod> provideFragmentLegacyMethods(Activity activity, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideProxyStateFulFragmentMethods(Context context, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideProxyStateFulFragmentMethods(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }
}
