package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondBizAttributesConfig;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondPerceptionLevelConfig;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserAttributesConfig;

/* renamed from: X.1IJX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IJX {

    @SerializedName("diamond_perception_level_config")
    public DiamondPerceptionLevelConfig LIZ = new DiamondPerceptionLevelConfig();

    @SerializedName("diamond_user_attributes_config")
    public DiamondUserAttributesConfig LIZIZ = new DiamondUserAttributesConfig();

    @SerializedName("diamond_biz_attributes_config")
    public DiamondBizAttributesConfig LIZJ = new DiamondBizAttributesConfig();

    public final DiamondBizAttributesConfig LIZ() {
        return this.LIZJ;
    }

    public final DiamondPerceptionLevelConfig LIZIZ() {
        return this.LIZ;
    }

    public final DiamondUserAttributesConfig LIZJ() {
        return this.LIZIZ;
    }
}
