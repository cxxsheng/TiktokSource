package X;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import java.util.Collections;
import java.util.List;

/* renamed from: X.12Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19772412Hn {
    public static volatile C19772412Hn LIZJ;
    public static final List<String> LIZLLL = Collections.singletonList("https://mon.snssdk.com/monitor/appmonitor/v2/settings");
    public static final List<String> LJ = Collections.singletonList("https://mon.snssdk.com/monitor/collect/");
    public volatile SDKMonitor LIZ;
    public boolean LIZIZ;

    public static C19772412Hn LIZ() {
        if (LIZJ == null) {
            synchronized (C19772412Hn.class) {
                if (LIZJ == null) {
                    LIZJ = new C19772412Hn();
                }
            }
        }
        return LIZJ;
    }
}
