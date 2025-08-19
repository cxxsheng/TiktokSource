package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.ECMultiTabWebcastFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallSubChannelFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N95, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N95 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Fragment LIZ(int i, String tabId) {
        IECOrderListService orderListService;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (i != 1) {
            if (i != 2 && i != 3) {
                return new Fragment();
            }
            return new ECMultiTabWebcastFragment();
        }
        switch (tabId.hashCode()) {
            case -1247322695:
                if (tabId.equals("mall_tab_order")) {
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null && (orderListService = iEShoppingService.getOrderListService()) != null) {
                        Fragment orderListFragment = orderListService.getOrderListFragment();
                        if (orderListFragment == null) {
                            ALog.e("ECMallMultiTabFragmentFactory", "ECMallMultiTabFragmentFactory.java orderListFragment getOrderListFragment is null");
                            EnsureManager.ensureNotReachHere("ECMallMultiTabFragmentFactory.java orderListFragment getOrderListFragment is null");
                        } else {
                            return orderListFragment;
                        }
                    } else {
                        ALog.e("ECMallMultiTabFragmentFactory", "ECMallMultiTabFragmentFactory.java shoppingService getService is null");
                        EnsureManager.ensureNotReachHere("ECMallMultiTabFragmentFactory.java shoppingService getService is null");
                    }
                    return new ECMallSubChannelFragment();
                }
                break;
            case -512032995:
                if (tabId.equals("mall_tab_shopping")) {
                    return new ECMallSubChannelFragment();
                }
                break;
            case -272485722:
                if (tabId.equals("mall_tab_follow")) {
                    IECStoreService iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class);
                    if (iECStoreService == null) {
                        ALog.e("ECMallMultiTabFragmentFactory", "ECMallMultiTabFragmentFactory.java storeService getService is null");
                        EnsureManager.ensureNotReachHere("ECMallMultiTabFragmentFactory.java storeService getService is null");
                    } else {
                        Fragment xTabFollowStoreFragment = iECStoreService.getXTabFollowStoreFragment();
                        if (xTabFollowStoreFragment != null) {
                            return xTabFollowStoreFragment;
                        }
                        ALog.e("ECMallMultiTabFragmentFactory", "ECMallMultiTabFragmentFactory.java followStoreFragment getXTabFollowStoreFragment is null");
                        EnsureManager.ensureNotReachHere("ECMallMultiTabFragmentFactory.java followStoreFragment getXTabFollowStoreFragment is null");
                    }
                    return new ECMallSubChannelFragment();
                }
                break;
            case 652219859:
                if (tabId.equals("mall_tab_feed")) {
                    return new ECMallMultiTabCoinFeedFragment();
                }
                break;
        }
        return new ECMallSubChannelFragment();
    }
}
