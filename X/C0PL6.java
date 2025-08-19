package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PL6, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PL6 implements C0PL7 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    @Override // X.C0PL7
    public String getName() {
        return this.LIZ;
    }

    @Override // X.C0PL7
    public Map<String, Object> getParams() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[name: ");
        sb.append(getName());
        sb.append(", params: ");
        sb.append(getParams());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0PL6(String name, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = map;
    }
}
