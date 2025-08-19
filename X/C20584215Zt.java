package X;

import com.bytedance.android.shopping.api.host.IECABHostService;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20584215Zt implements IECABHostService {
    public static final C20584215Zt LIZ = new C20584215Zt();

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int disableDynamicApi() {
        return C20575715Wm.LIZ.disableDynamicApi();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getAddShopCartAB() {
        return C20575715Wm.LIZ.getAddShopCartAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getDetailLiveDegradeAB() {
        return C20575715Wm.LIZ.getDetailLiveDegradeAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getDisclaimerOptAB() {
        return C20575715Wm.LIZ.getDisclaimerOptAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final boolean getECPlayerMemLeakFixAB() {
        return C20575715Wm.LIZ.getECPlayerMemLeakFixAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getFeedProductCardAB() {
        return C20575715Wm.LIZ.getFeedProductCardAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getPreloadClassOptAB() {
        return C20575715Wm.LIZ.getPreloadClassOptAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getShowRecInShopAB() {
        return C20575715Wm.LIZ.getShowRecInShopAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final boolean getShowSearchSameProductEntry() {
        return C20575715Wm.LIZ.getShowSearchSameProductEntry();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getStoreHotSearchNative() {
        return C20575715Wm.LIZ.getStoreHotSearchNative();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final int getStoreListStyleAB() {
        return C20575715Wm.LIZ.getStoreListStyleAB();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final JsonObject nativePrefetchSetting() {
        return C20575715Wm.LIZ.nativePrefetchSetting();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final boolean showChoosePanel() {
        return C20575715Wm.LIZ.showChoosePanel();
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final Map<String, Object> getEnumerateValues(List<String> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C20575715Wm.LIZ.getEnumerateValues(key);
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final <T> T getRawValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) C20575715Wm.LIZ.getRawValue(key);
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C20575715Wm.LIZ.getValue(key);
    }

    @Override // com.bytedance.android.shopping.api.host.IECABHostService
    public final Map<String, Object> getValues(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return C20575715Wm.LIZ.getValues(keys);
    }
}
