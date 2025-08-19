package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333380kh3 {
    public final Uri LIZ;
    public final C1333330kgy LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1333380kh3) {
            return CheckNpe.checkEqual(((C1333380kh3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletContainerViewPool$ViewCacheItem:%s,%s", LIZ());
    }

    public C1333380kh3(Uri uri, C1333330kgy cache) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = uri;
        this.LIZIZ = cache;
    }
}
