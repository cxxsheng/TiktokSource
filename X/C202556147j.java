package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.147j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C202556147j {
    public int LIZ = 1;
    public boolean LIZIZ;
    public String LIZJ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryType:");
        sb.append(this.LIZ);
        sb.append(", isPreLoad:");
        sb.append(this.LIZIZ);
        sb.append(", roomId:");
        sb.append(this.LIZJ);
        sb.append(", extraParams.roomId:");
        sb.append((String) null);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }
}
