package Y;

import X.C1GBJ;
import X.C1GBK;
import X.C2319031FjG;
import X.C2319841FkZ;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;

/* loaded from: classes47.dex */
public class ARunnableS171S0000000_50 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                TTLiveSDKContext.lambda$initialize$0();
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                C2319031FjG.LIZ;
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                C2319841FkZ.LIZ;
                break;
            case 11:
                MiraMorpheusHelper.LIZ = true;
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS171S0000000_50(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "douyin_new_user_settings_fix_3", ClientExpManager.douyin_new_user_settings_fix_3());
    }

    public static final void run$13(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        if (C1GBJ.LIZ == null) {
            C1GBK.LIZIZ("Initialize worker polyfill failed!");
        } else {
            C1GBK.LJFF("Initialize worker polyfill success.");
        }
    }

    public static final void run$2(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "dylite_new_user_settings_fix_3", ClientExpManager.dylite_new_user_settings_fix_3());
    }

    public static final void run$4(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "douyin_new_user_settings_fix_1", ClientExpManager.douyin_new_user_settings_fix_1());
    }

    public static final void run$5(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "dylite_new_user_settings_fix_1", ClientExpManager.dylite_new_user_settings_fix_1());
    }

    public static final void run$6(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "douyin_new_user_settings_fix_4", ClientExpManager.douyin_new_user_settings_fix_4());
    }

    public static final void run$7(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "dylite_new_user_settings_fix_4", ClientExpManager.dylite_new_user_settings_fix_4());
    }

    public static final void run$8(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "douyin_new_user_settings_fix_2", ClientExpManager.douyin_new_user_settings_fix_2());
    }

    public static final void run$9(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        ABManager.getInstance().getIntValue(true, "dylite_new_user_settings_fix_2", ClientExpManager.dylite_new_user_settings_fix_2());
    }

    public static final void run$12(ARunnableS171S0000000_50 aRunnableS171S0000000_50) {
        if (PluginPreDownloadBeforeHostOptV2.LIZ().LIZIZ()) {
            PreDownloadManager.getInstance().tryPreDownloadPlugins();
        }
    }
}
