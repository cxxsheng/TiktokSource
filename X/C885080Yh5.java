package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.StyleConfig;

@ABKey("search_recommend_opt_config")
/* renamed from: X.0Yh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885080Yh5 {
    public static final StyleConfig LIZ;

    static {
        StyleConfig styleConfig = new StyleConfig();
        StyleConfig styleConfig2 = (StyleConfig) ABManager.getInstance().getValueSafely(true, "search_recommend_opt_config", 31744, StyleConfig.class, styleConfig);
        if (styleConfig2 != null) {
            styleConfig = styleConfig2;
        }
        LIZ = styleConfig;
    }
}
