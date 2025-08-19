package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce_challenge_api.model.PageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776950UTa {
    public final int LIZ;
    public final String LIZIZ;
    public final PageType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776950UTa)) {
            return false;
        }
        C776950UTa c776950UTa = (C776950UTa) obj;
        return this.LIZ == c776950UTa.LIZ && Intrinsics.areEqual(this.LIZIZ, c776950UTa.LIZIZ) && this.LIZJ == c776950UTa.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceHeaderParam(buttonType=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", pageStyle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C776950UTa() {
        this(0, null, PageType.TYPE_NORMAL);
    }

    public C776950UTa(int i, String str, PageType pageStyle) {
        Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = pageStyle;
    }
}
