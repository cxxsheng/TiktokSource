package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445400HRv {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public JSONObject LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudMessage{mParams='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mType=");
        sb.append(this.LIZIZ);
        sb.append(", send_time=");
        sb.append(0L);
        sb.append(", command_id='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
