package X;

import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitializeSettingConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0aM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935950aM2 {

    @SerializedName("enable_setting_opt")
    public boolean LIZ;

    @SerializedName("enable_launcher_opt")
    public boolean LIZIZ;

    @SerializedName("enable_service_opt")
    public boolean LIZJ;

    @SerializedName("enable_feed_opt")
    public boolean LIZLLL;

    @SerializedName("launch_task_delay_time")
    public long LJ;

    @SerializedName("no_delay_task_time_infos")
    public List<C936090aMG> LJFF;

    public final List<C936090aMG> LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final long LIZ() {
        if (LIZLLL()) {
            return this.LJ;
        }
        return 0L;
    }

    public final boolean LJFF() {
        if (C1606010rmm.LIZIZ.appContext().userFirstLaunch()) {
            return true;
        }
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        if (C1606010rmm.LIZIZ.appContext().userFirstLaunch() || this.LIZIZ) {
            LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
            LiveInitializeSettingConfig liveInitializeSettingConfigOptimizeConfig = liveInitAssistant.optimizeConfig();
            if (!liveInitializeSettingConfigOptimizeConfig.getSdkLaunchTaskOpt()) {
                return true;
            }
            int threadPoolSize = liveInitializeSettingConfigOptimizeConfig.getThreadPoolSize();
            if (liveInitAssistant.getInitExecutor() != null) {
                threadPoolSize = liveInitAssistant.getInitThreadSize();
            }
            if (threadPoolSize <= 1) {
                return true;
            }
        }
        return false;
    }
}
