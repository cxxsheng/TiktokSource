package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.slides.ab.PhotosFlowAnchorWeakIcons;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

@SettingsKey("photos_flow_anchor_weak_icons_config")
/* renamed from: X.19Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21598019Xr {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    static {
        String str;
        String str2;
        String str3;
        PhotosFlowAnchorWeakIcons photosFlowAnchorWeakIcons = new PhotosFlowAnchorWeakIcons(new PhotosFlowAnchorWeakIcons.Icon("https://p3.douyinpic.com/aweme-server-static-resource/poi_normal_light_v1.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-server-static-resource/poi_normal_dark_v1.png~tplv-obj.image"), new PhotosFlowAnchorWeakIcons.Icon("https://p3.douyinpic.com/aweme-server-static-resource/poi_under_name_light_v1.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-server-static-resource/poi_under_name_dark_v1.png~tplv-obj.image"), new PhotosFlowAnchorWeakIcons.Icon("https://p3.douyinpic.com/aweme-server-static-resource/sticker_light_v1.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-server-static-resource/sticker_dark_v1.png~tplv-obj.image"), new PhotosFlowAnchorWeakIcons.Icon("https://p3.douyinpic.com/aweme-server-static-resource/shop_cart_light_v1.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-server-static-resource/shop_cart_dark_v1.png~tplv-obj.image"), new PhotosFlowAnchorWeakIcons.Icon("https://p3.douyinpic.com/aweme-server-static-resource/shop_store_light_v1.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-server-static-resource/shop_store_dark_v1.png~tplv-obj.image"));
        PhotosFlowAnchorWeakIcons photosFlowAnchorWeakIcons2 = (PhotosFlowAnchorWeakIcons) SettingsManager.getInstance().getValueSafely("photos_flow_anchor_weak_icons_config", PhotosFlowAnchorWeakIcons.class, photosFlowAnchorWeakIcons);
        if (photosFlowAnchorWeakIcons2 != null) {
            photosFlowAnchorWeakIcons = photosFlowAnchorWeakIcons2;
        }
        PhotosFlowAnchorWeakIcons.Icon poiUnderName = photosFlowAnchorWeakIcons.getPoiUnderName();
        String str4 = null;
        if (poiUnderName != null) {
            str = poiUnderName.get(TiktokSkinHelper.isNightMode());
        } else {
            str = null;
        }
        LIZ = str;
        PhotosFlowAnchorWeakIcons.Icon sticker = photosFlowAnchorWeakIcons.getSticker();
        if (sticker != null) {
            str2 = sticker.get(TiktokSkinHelper.isNightMode());
        } else {
            str2 = null;
        }
        LIZIZ = str2;
        PhotosFlowAnchorWeakIcons.Icon shopCart = photosFlowAnchorWeakIcons.getShopCart();
        if (shopCart != null) {
            str3 = shopCart.get(TiktokSkinHelper.isNightMode());
        } else {
            str3 = null;
        }
        LIZJ = str3;
        PhotosFlowAnchorWeakIcons.Icon shopStore = photosFlowAnchorWeakIcons.getShopStore();
        if (shopStore != null) {
            str4 = shopStore.get(TiktokSkinHelper.isNightMode());
        }
        LIZLLL = str4;
    }
}
