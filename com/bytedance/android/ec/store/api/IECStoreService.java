package com.bytedance.android.ec.store.api;

import android.app.Activity;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface IECStoreService {
    void addBrandMallFractionListener(Function2<? super String, ? super WindowManager, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1);

    Fragment createStoreShellFragment(String str, int i, String str2, Object obj, Map<String, String> map, Map<String, String> map2);

    Map<String, Object> getBizComponentFetchers();

    String getFollowXTabSettings();

    List<Class<? extends Activity>> getLivePlayActivityClass();

    ITabKitEventListener getTabKitEventListener(String str);

    Fragment getXTabFollowStoreFragment();

    void notifyFollowStoreVideoMiss(String str, String str2);

    void onStoreEntranceShow();

    void preFetchShopAPI(String str, ShopAPIPreloadConfig shopAPIPreloadConfig);

    void preloadResource(String str);

    void registerShopFragmentListener(String str, IShopEventListener iShopEventListener);

    void registerTabKitEventListener(String str, ITabKitEventListener iTabKitEventListener);

    boolean shouldRefreshShopCache(String str);

    void unregisterShopFragmentListener(String str);

    void unregisterTabKitEventListener(String str);
}
