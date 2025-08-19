package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.discover.absettings.HotAreaMarginConfig;

@ABKey("search_root_top_back_area_expand")
/* renamed from: X.0gIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164250gIG {
    public static final HotAreaMarginConfig LIZ;

    static {
        HotAreaMarginConfig hotAreaMarginConfig = new HotAreaMarginConfig();
        HotAreaMarginConfig hotAreaMarginConfig2 = new HotAreaMarginConfig();
        hotAreaMarginConfig2.setMarginLeft(0);
        hotAreaMarginConfig2.setMarginRight(8);
        LIZ = (HotAreaMarginConfig) ABManager.getInstance().getValueSafely(true, "search_root_top_back_area_expand", 31744, HotAreaMarginConfig.class, hotAreaMarginConfig);
    }
}
