package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;

/* renamed from: X.0qtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571600qtH {
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Set<String> LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(", async_mode=");
        sb.append(this.LIZJ);
        sb.append(", scheme=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
