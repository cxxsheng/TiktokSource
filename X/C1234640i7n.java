package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.WhiteLogTypeConfig;

@ABKey("WhiteLogTypeExperiment")
/* renamed from: X.0i7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234640i7n {

    @Group(isDefault = true, value = "默认")
    public static final WhiteLogTypeConfig LIZ = new WhiteLogTypeConfig();

    public static String[] LIZ() {
        return Keva.getRepo("ab_repo_cold_boot").getStringArray("key_log_type_list", LIZ.logTypeList);
    }

    public static String[] LIZIZ() {
        ABManager aBManager = ABManager.getInstance();
        WhiteLogTypeConfig whiteLogTypeConfig = LIZ;
        WhiteLogTypeConfig whiteLogTypeConfig2 = (WhiteLogTypeConfig) aBManager.getValueSafely(true, "WhiteLogTypeExperiment", 31744, WhiteLogTypeConfig.class, whiteLogTypeConfig);
        if (whiteLogTypeConfig2 != null) {
            return whiteLogTypeConfig2.logTypeList;
        }
        return whiteLogTypeConfig.logTypeList;
    }
}
