package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0g96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158570g96 {
    public String LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;
    public int LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorEvent{mServiceName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mCategory=");
        sb.append(this.LIZIZ);
        sb.append(", mMetric=");
        sb.append(this.LIZJ);
        sb.append(", mStatus=");
        sb.append(this.LIZLLL);
        sb.append(", mLogExtra=");
        sb.append(this.LJ);
        sb.append(", mDuration=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
