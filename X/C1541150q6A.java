package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541150q6A {

    @SerializedName("experiment_settings")
    public final C1540870q5i LIZ;

    @SerializedName("old_web_settings")
    public final C0CXK LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1541150q6A)) {
            return false;
        }
        C1541150q6A c1541150q6A = (C1541150q6A) obj;
        return Intrinsics.areEqual(this.LIZ, c1541150q6A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1541150q6A.LIZIZ);
    }

    public final int hashCode() {
        C1540870q5i c1540870q5i = this.LIZ;
        int iHashCode = (c1540870q5i == null ? 0 : c1540870q5i.hashCode()) * 31;
        C0CXK c0cxk = this.LIZIZ;
        return iHashCode + (c0cxk != null ? c0cxk.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletSettings(experimentSettings=");
        sb.append(this.LIZ);
        sb.append(", oldWebSettings=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0CXK LIZ() {
        return this.LIZIZ;
    }

    public C1541150q6A() {
        this(new C1540870q5i(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true), new C0CXK(null));
    }

    public C1541150q6A(C1540870q5i c1540870q5i, C0CXK c0cxk) {
        this.LIZ = c1540870q5i;
        this.LIZIZ = c0cxk;
    }
}
