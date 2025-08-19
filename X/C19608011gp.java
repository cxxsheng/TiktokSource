package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* renamed from: X.11gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19608011gp {
    public static final String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "live";
            }
            if (num.intValue() == 1) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (num.intValue() == 2) {
                return "official";
            }
            return "";
        }
        return "";
    }
}
