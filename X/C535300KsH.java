package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535300KsH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public /* synthetic */ C535300KsH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C535300KsH)) {
            return false;
        }
        C535300KsH c535300KsH = (C535300KsH) obj;
        return Intrinsics.areEqual(this.LIZ, c535300KsH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c535300KsH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c535300KsH.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCreationParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZIZ);
        sb.append(", creationId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C535300KsH(String enterFrom, String shootWay, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = enterFrom;
        this.LIZIZ = shootWay;
        this.LIZJ = str;
    }
}
