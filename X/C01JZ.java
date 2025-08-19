package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.MallNotPreloadSceneConfig;

@SettingsKey("ecom_mall_not_preload_scene")
/* renamed from: X.01JZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JZ {
    public static final MallNotPreloadSceneConfig LIZ = (MallNotPreloadSceneConfig) SettingsManager.getInstance().getValueSafely("ecom_mall_not_preload_scene", MallNotPreloadSceneConfig.class, null);
}
