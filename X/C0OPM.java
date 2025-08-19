package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveSkinUtil;
import com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBackgroundElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBaseViewUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBtnUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinImageElement;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPM {
    public final List<String> LIZ;
    public final Map<String, AbsECLiveSkinBaseUIConfig> LIZIZ;

    public C0OPM(List<String> themes) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        this.LIZ = themes;
        ECLiveSkinUtil.LIZ.getClass();
        this.LIZIZ = ECLiveSkinUtil.LJFF("pop_card", themes);
    }

    public final Pair<Drawable, List<Integer>> LIZ(boolean z) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBtnUIConfig eCLiveSkinBtnUIConfig;
        ECLiveSkinBaseViewUIConfig disabled;
        Map<String, AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        Drawable drawableLIZ = null;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("buy_btn");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBtnUIConfig) || (eCLiveSkinBtnUIConfig = (ECLiveSkinBtnUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        if (!z ? (disabled = eCLiveSkinBtnUIConfig.getDisabled()) != null : (disabled = eCLiveSkinBtnUIConfig.getEnabled()) != null) {
            ECLiveSkinBackgroundElement background = disabled.getBackground();
            if (background != null) {
                C0OPB c0opb = ECLiveSkinBackgroundElement.Companion;
                List<Integer> radius = eCLiveSkinBtnUIConfig.getRadius();
                c0opb.getClass();
                drawableLIZ = C0OPB.LIZ(background, null, radius, null);
            }
        }
        return new Pair<>(drawableLIZ, eCLiveSkinBtnUIConfig.getRadius());
    }

    public final String LIZIZ(boolean z) {
        Map<String, AbsECLiveSkinBaseUIConfig> map;
        String str;
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBtnUIConfig eCLiveSkinBtnUIConfig;
        ECLiveSkinImageElement image;
        String resourceName;
        String str2 = null;
        if (z) {
            map = this.LIZIZ;
            if (map != null) {
                str = "buy_btn_placeholder_nobg";
                absECLiveSkinBaseUIConfig = map.get(str);
            }
            absECLiveSkinBaseUIConfig = null;
        } else {
            map = this.LIZIZ;
            if (map != null) {
                str = "buy_btn_placeholder";
                absECLiveSkinBaseUIConfig = map.get(str);
            }
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBtnUIConfig) || (eCLiveSkinBtnUIConfig = (ECLiveSkinBtnUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        ECLiveSkinBaseViewUIConfig enabled = eCLiveSkinBtnUIConfig.getEnabled();
        if (enabled != null && (image = enabled.getImage()) != null && (resourceName = image.getResourceName()) != null) {
            ECLiveSkinUtil.LIZ.getClass();
            str2 = ECLiveSkinUtil.LIZJ.get(resourceName);
            if (str2 == null) {
                return resourceName;
            }
        }
        return str2;
    }
}
