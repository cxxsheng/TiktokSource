package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.profile.experiment.MyTabSmartPreloadDelayExperimentConfig;

@ABKey("smart_my_tab_preload_delay_exp")
/* renamed from: X.13EU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EU {
    public static final long LIZ;
    public static final long LIZIZ;
    public static final int LIZJ;

    static {
        MyTabSmartPreloadDelayExperimentConfig myTabSmartPreloadDelayExperimentConfig = new MyTabSmartPreloadDelayExperimentConfig();
        MyTabSmartPreloadDelayExperimentConfig myTabSmartPreloadDelayExperimentConfig2 = (MyTabSmartPreloadDelayExperimentConfig) ABManager.getInstance().getValueSafely(true, "smart_my_tab_preload_delay_exp", 31744, MyTabSmartPreloadDelayExperimentConfig.class, myTabSmartPreloadDelayExperimentConfig);
        if (myTabSmartPreloadDelayExperimentConfig2 != null) {
            myTabSmartPreloadDelayExperimentConfig = myTabSmartPreloadDelayExperimentConfig2;
        }
        LIZ = myTabSmartPreloadDelayExperimentConfig.getColdDelayTime();
        LIZIZ = myTabSmartPreloadDelayExperimentConfig.getNextPreloadGapTime();
        LIZJ = myTabSmartPreloadDelayExperimentConfig.getMaxTimes();
    }
}
