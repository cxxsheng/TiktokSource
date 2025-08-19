package X;

import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.model.IPageExtraWrapper;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ADP, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C0ADP {
    List<IGiftExtraWrapper> getGiftExtras();

    Map<Long, IPageExtraWrapper> getPageExtra();

    Map<String, IGiftSceneConfig> getSceneConfigMap();
}
