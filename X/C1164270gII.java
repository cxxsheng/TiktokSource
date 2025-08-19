package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.discover.absettings.HotAreaSizeConfig;

@ABKey("search_root_top_clear_icon_area_expand")
/* renamed from: X.0gII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164270gII {
    public static final HotAreaSizeConfig LIZ;

    static {
        HotAreaSizeConfig hotAreaSizeConfig = new HotAreaSizeConfig();
        HotAreaSizeConfig hotAreaSizeConfig2 = new HotAreaSizeConfig();
        hotAreaSizeConfig2.setHeight(24);
        hotAreaSizeConfig2.setWidth(24);
        LIZ = (HotAreaSizeConfig) ABManager.getInstance().getValueSafely(true, "search_root_top_clear_icon_area_expand", 31744, HotAreaSizeConfig.class, hotAreaSizeConfig);
    }
}
