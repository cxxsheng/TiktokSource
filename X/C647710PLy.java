package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647710PLy {
    public String LIZ;
    public String LIZIZ;

    public C647710PLy() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C647710PLy)) {
            return false;
        }
        C647710PLy c647710PLy = (C647710PLy) obj;
        return Intrinsics.areEqual(this.LIZ, c647710PLy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c647710PLy.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectDeviceInfo(deviceName='");
        sb.append(this.LIZ);
        sb.append("', system='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C647710PLy(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
    }
}
