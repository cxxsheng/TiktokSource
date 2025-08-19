package X;

import android.webkit.GeolocationPermissions;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545770qDc {
    public final String LIZ;
    public final GeolocationPermissions.Callback LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1545770qDc)) {
            return false;
        }
        C1545770qDc c1545770qDc = (C1545770qDc) obj;
        return Intrinsics.areEqual(this.LIZ, c1545770qDc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1545770qDc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GeolocationPermissions.Callback callback = this.LIZIZ;
        return iHashCode + (callback != null ? callback.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonLocationPromptData(origin=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1545770qDc() {
        this(null, null);
    }

    public C1545770qDc(String str, GeolocationPermissions.Callback callback) {
        this.LIZ = str;
        this.LIZIZ = callback;
    }
}
