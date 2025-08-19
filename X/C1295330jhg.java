package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feature.ab.PortraitsCenterOptConfig;

/* renamed from: X.0jhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295330jhg {
    public static final PortraitsCenterOptConfig LIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        PortraitsCenterOptConfig portraitsCenterOptConfig = C1295340jhh.LIZ;
        PortraitsCenterOptConfig portraitsCenterOptConfig2 = (PortraitsCenterOptConfig) aBManager.getValueSafely(true, "client_portrait_center_opt", 31744, PortraitsCenterOptConfig.class, portraitsCenterOptConfig);
        if (portraitsCenterOptConfig2 != null) {
            portraitsCenterOptConfig = portraitsCenterOptConfig2;
        }
        LIZ = portraitsCenterOptConfig;
    }
}
