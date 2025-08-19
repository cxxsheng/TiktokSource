package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.flashmob.FlashMobStyleConfigModel;

@ABKey("studio_flash_mob_style_config")
/* renamed from: X.0Syz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743300Syz {

    @Group("默认，橙色icon白底带箭头的配置")
    public static final FlashMobStyleConfigModel LIZ = new FlashMobStyleConfigModel();

    public static FlashMobStyleConfigModel LIZ() {
        ABManager aBManager = ABManager.getInstance();
        FlashMobStyleConfigModel flashMobStyleConfigModel = LIZ;
        FlashMobStyleConfigModel flashMobStyleConfigModel2 = (FlashMobStyleConfigModel) aBManager.getValueSafely(true, "studio_flash_mob_style_config", 31744, FlashMobStyleConfigModel.class, flashMobStyleConfigModel);
        if (flashMobStyleConfigModel2 != null) {
            return flashMobStyleConfigModel2;
        }
        return flashMobStyleConfigModel;
    }
}
