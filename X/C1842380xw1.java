package X;

import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842380xw1 {
    public static final String LIZ(Long l) {
        Object string;
        String name;
        List<HuolongguoTaskGroupConfig> taskConfigs = IMTaskEnterGroupSettings.LIZ().getTaskConfigs();
        if (taskConfigs != null) {
            Iterator<T> it = taskConfigs.iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String taskType = ((HuolongguoTaskGroupConfig) next).getTaskType();
                if (l != null) {
                    string = l.toString();
                }
                if (Intrinsics.areEqual(taskType, string)) {
                    string = next;
                    break;
                }
            }
            HuolongguoTaskGroupConfig huolongguoTaskGroupConfig = (HuolongguoTaskGroupConfig) string;
            if (huolongguoTaskGroupConfig != null && (name = huolongguoTaskGroupConfig.getName()) != null) {
                return name;
            }
        }
        return "others";
    }
}
