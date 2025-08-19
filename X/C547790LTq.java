package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547790LTq {
    public final String LIZ;
    public final String LIZIZ;
    public final Identifier LIZJ;
    public final Uri LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547790LTq)) {
            return false;
        }
        C547790LTq c547790LTq = (C547790LTq) obj;
        return Intrinsics.areEqual(this.LIZ, c547790LTq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c547790LTq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c547790LTq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c547790LTq.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlankDetectorItemConfig bdhmBid=");
        sb.append(this.LIZ);
        sb.append(", urlBase=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C547790LTq(String bdhmBid, String urlBase, C1224980hsD identifier, Uri originUri) {
        Intrinsics.checkNotNullParameter(bdhmBid, "bdhmBid");
        Intrinsics.checkNotNullParameter(urlBase, "urlBase");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        this.LIZ = bdhmBid;
        this.LIZIZ = urlBase;
        this.LIZJ = identifier;
        this.LIZLLL = originUri;
    }
}
