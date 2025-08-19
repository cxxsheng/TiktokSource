package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchImageRemakeConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchShowToastConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@SettingsKey("photo_search_config")
/* renamed from: X.0hBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198530hBY {
    public static final PhotoSearchConfig LIZ;
    public static final List<PhotoSearchShowToastConfig> LIZIZ;
    public static final PhotoSearchImageRemakeConfig LIZJ;

    static {
        PhotoSearchConfig photoSearchConfig = new PhotoSearchConfig();
        PhotoSearchConfig photoSearchConfig2 = (PhotoSearchConfig) SettingsManager.getInstance().getValueSafely("photo_search_config", PhotoSearchConfig.class, photoSearchConfig);
        if (photoSearchConfig2 != null) {
            photoSearchConfig = photoSearchConfig2;
        }
        LIZ = photoSearchConfig;
        PhotoSearchShowToastConfig photoSearchShowToastConfig = new PhotoSearchShowToastConfig();
        photoSearchShowToastConfig.setShowToastEntrance("order_cannot_buy_find_similar");
        photoSearchShowToastConfig.setText("商品已下架，为你推荐同款商品");
        photoSearchShowToastConfig.setDelayTime(0L);
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(photoSearchShowToastConfig);
        PhotoSearchImageRemakeConfig photoSearchImageRemakeConfig = new PhotoSearchImageRemakeConfig();
        photoSearchImageRemakeConfig.setEnable(0);
        LIZJ = photoSearchImageRemakeConfig;
    }
}
