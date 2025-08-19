package X;

import com.bytedance.android.livesdk.livecommerce.skin.ECLiveSkinUtil;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveLayoutConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPY implements InterfaceC624200OTn {
    public List<String> LIZ;
    public Map<String, ECLiveLayoutConfig> LIZIZ;

    @Override // X.InterfaceC624200OTn
    public final Pair<Integer, Integer> LIZJ() {
        return LJIIJJI("stepper_icon");
    }

    @Override // X.InterfaceC624200OTn
    public final Pair<Integer, Integer> LIZLLL() {
        return LJIIJJI("cover");
    }

    @Override // X.InterfaceC624200OTn
    public final Pair<Integer, Integer> LJ() {
        return LJIIJJI("add_cart_button");
    }

    @Override // X.InterfaceC624200OTn
    public final Pair<Integer, Integer> LJIIIZ() {
        return LJIIJJI("button_area");
    }

    @Override // X.InterfaceC624200OTn
    public final Pair<Integer, Integer> LJIIJ() {
        return LJIIJJI("button");
    }

    @Override // X.InterfaceC624200OTn
    public final Boolean LIZ() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get("button_area")) != null) {
            return eCLiveLayoutConfig.getWidthSelfAdapt();
        }
        return null;
    }

    @Override // X.InterfaceC624200OTn
    public final C624210OTo LIZIZ() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get("cover")) != null) {
            return new C624210OTo(eCLiveLayoutConfig.getTopMargin(), eCLiveLayoutConfig.getBottomMargin(), eCLiveLayoutConfig.getLeftMargin(), eCLiveLayoutConfig.getRightMargin());
        }
        return null;
    }

    @Override // X.InterfaceC624200OTn
    public final C624220OTp LJFF() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get("parent")) != null) {
            return new C624220OTp(eCLiveLayoutConfig.getTopPadding(), eCLiveLayoutConfig.getBottomPadding(), eCLiveLayoutConfig.getLeftPadding(), eCLiveLayoutConfig.getRightPadding());
        }
        return null;
    }

    @Override // X.InterfaceC624200OTn
    public final C624220OTp LJI() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get("price")) != null) {
            return new C624220OTp(eCLiveLayoutConfig.getTopPadding(), eCLiveLayoutConfig.getBottomPadding(), eCLiveLayoutConfig.getLeftPadding(), eCLiveLayoutConfig.getRightPadding());
        }
        return null;
    }

    @Override // X.InterfaceC624200OTn
    public final C624210OTo LJII() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get("parent")) != null) {
            return new C624210OTo(eCLiveLayoutConfig.getTopMargin(), eCLiveLayoutConfig.getBottomMargin(), eCLiveLayoutConfig.getLeftMargin(), eCLiveLayoutConfig.getRightMargin());
        }
        return null;
    }

    @Override // X.InterfaceC624200OTn
    public final C624210OTo LJIIIIZZ() {
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig = map.get(MiPushMessage.KEY_TITLE)) != null) {
            return new C624210OTo(eCLiveLayoutConfig.getTopMargin(), eCLiveLayoutConfig.getBottomMargin(), eCLiveLayoutConfig.getLeftMargin(), eCLiveLayoutConfig.getRightMargin());
        }
        return null;
    }

    public C0OPY(List<String> layoutTypes) {
        Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
        this.LIZ = layoutTypes;
        ECLiveSkinUtil.LIZ.getClass();
        this.LIZIZ = ECLiveSkinUtil.LJ("promotion_card", layoutTypes);
    }

    public final Pair<Integer, Integer> LJIIJJI(String str) {
        int iIntValue;
        int iIntValue2;
        ECLiveLayoutConfig eCLiveLayoutConfig;
        Integer height;
        ECLiveLayoutConfig eCLiveLayoutConfig2;
        Integer width;
        Map<String, ECLiveLayoutConfig> map = this.LIZIZ;
        if (map != null && (eCLiveLayoutConfig2 = map.get(str)) != null && (width = eCLiveLayoutConfig2.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        Map<String, ECLiveLayoutConfig> map2 = this.LIZIZ;
        if (map2 != null && (eCLiveLayoutConfig = map2.get(str)) != null && (height = eCLiveLayoutConfig.getHeight()) != null) {
            iIntValue2 = height.intValue();
        } else {
            iIntValue2 = 0;
        }
        if ((iIntValue > 0 && iIntValue2 > 0) || 0 != 0) {
            return new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return null;
    }
}
