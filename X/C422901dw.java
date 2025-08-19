package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422901dw {
    public final String LIZ;
    public final JsonElement LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C422901dw() {
        this(null, null);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C422901dw) {
            return Intrinsics.areEqual(((C422901dw) obj).LIZ, this.LIZ);
        }
        return false;
    }

    public C422901dw(String str, JsonElement jsonElement) {
        this.LIZ = str;
        this.LIZIZ = jsonElement;
    }
}
