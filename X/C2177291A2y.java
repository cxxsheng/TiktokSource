package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1A2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2177291A2y {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaInfo{_id=");
        sb.append(this.LIZ);
        sb.append(", owner='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", _data='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", live_photo='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
