package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.LynxModule;

/* renamed from: X.0pv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1534300pv7 {
    public String LIZ;
    public Class<? extends LynxModule> LIZIZ;
    public Object LIZJ;

    public Class<? extends LynxModule> LIZ() {
        return this.LIZIZ;
    }

    public String LIZIZ() {
        return this.LIZ;
    }

    public Object LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.LIZIZ.getSimpleName());
        sb.append(" - ");
        sb.append(this.LIZ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
