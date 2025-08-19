package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.ProcessDegradeConfig;

@ABKey("ProcessThreadTrimOptAB")
/* renamed from: X.0IHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468170IHk {

    @Group(isDefault = true, value = "默认")
    public static final ProcessDegradeConfig LIZ = new ProcessDegradeConfig();

    public static String[] LIZ() {
        ABManager aBManager = ABManager.getInstance();
        ProcessDegradeConfig processDegradeConfig = LIZ;
        ProcessDegradeConfig processDegradeConfig2 = (ProcessDegradeConfig) aBManager.getValueSafely(true, "ProcessThreadTrimOptAB", 31744, ProcessDegradeConfig.class, processDegradeConfig);
        if (processDegradeConfig2 != null) {
            return processDegradeConfig2.processDegradeList;
        }
        return processDegradeConfig.processDegradeList;
    }

    public static boolean LIZIZ(String str) {
        String[] stringArray = Keva.getRepo("ab_repo_cold_boot").getStringArray("key_process_thread_trim", LIZ.processDegradeList);
        if (stringArray != null && stringArray.length > 0) {
            for (String str2 : stringArray) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
