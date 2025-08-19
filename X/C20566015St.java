package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentHeaderUiVersion;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566015St implements C0DU7 {
    public static final /* synthetic */ int h = 0;
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final CommentHeaderUiVersion g;

    static {
        new C15SM();
    }

    public C20566015St() {
        this(null, 0, 0, 0, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20566015St)) {
            return false;
        }
        C20566015St c20566015St = (C20566015St) obj;
        return Intrinsics.areEqual(this.a, c20566015St.a) && this.b == c20566015St.b && this.c == c20566015St.c && this.d == c20566015St.d && this.e == c20566015St.e && Intrinsics.areEqual(this.f, c20566015St.f) && this.g == c20566015St.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
        String str2 = this.f;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentHeaderVO(noticeDesc=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", highLightStart=");
        sb.append(this.c);
        sb.append(", highLightEnd=");
        sb.append(this.d);
        sb.append(", highLightColorId=");
        sb.append(this.e);
        sb.append(", frontIconUrl=");
        sb.append(this.f);
        sb.append(", uiVersion=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20566015St(String str, int i, int i2, int i3, String str2, CommentHeaderUiVersion uiVersion, int i4) {
        str = (i4 & 1) != 0 ? "" : str;
        i = (i4 & 2) != 0 ? 0 : i;
        i2 = (i4 & 4) != 0 ? -1 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        int i5 = (i4 & 16) != 0 ? -1 : 0;
        str2 = (i4 & 32) != 0 ? null : str2;
        uiVersion = (i4 & 64) != 0 ? CommentHeaderUiVersion.VERSION_V1 : uiVersion;
        Intrinsics.checkNotNullParameter(uiVersion, "uiVersion");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i5;
        this.f = str2;
        this.g = uiVersion;
    }
}
