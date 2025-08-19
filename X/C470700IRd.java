package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineConfig;

/* renamed from: X.0IRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470700IRd {
    public static final SolariaNearLineConfig LIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        SolariaNearLineConfig solariaNearLineConfig = C470710IRe.LIZ;
        SolariaNearLineConfig solariaNearLineConfig2 = (SolariaNearLineConfig) aBManager.getValueSafely(true, "solaria_nearline_config", 31744, SolariaNearLineConfig.class, solariaNearLineConfig);
        if (solariaNearLineConfig2 != null) {
            solariaNearLineConfig = solariaNearLineConfig2;
        }
        LIZ = solariaNearLineConfig;
    }
}
