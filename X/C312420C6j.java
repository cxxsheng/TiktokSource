package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.Map;

/* renamed from: X.0C6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312420C6j {
    public String LIZ = "auto_start";
    public String LIZIZ = "null";
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public static String LIZ() {
        String str;
        Map<String, String> map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null) {
            str = map.get("enter_from_merge");
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    public static String LIZIZ() {
        String str;
        Map<String, String> map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null) {
            str = map.get("enter_method");
        } else {
            str = null;
        }
        return String.valueOf(str);
    }
}
