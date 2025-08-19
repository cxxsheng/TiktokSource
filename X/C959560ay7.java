package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ay7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959560ay7 {

    @SerializedName("sec_link")
    public final C1524170pem LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C959560ay7) && Intrinsics.areEqual(this.LIZ, ((C959560ay7) obj).LIZ);
    }

    public final int hashCode() {
        C1524170pem c1524170pem = this.LIZ;
        if (c1524170pem == null) {
            return 0;
        }
        return c1524170pem.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerPluginConf(secLink=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1524170pem LIZ() {
        return this.LIZ;
    }

    public C959560ay7() {
        this(null);
    }

    public C959560ay7(C1524170pem c1524170pem) {
        this.LIZ = c1524170pem;
    }
}
