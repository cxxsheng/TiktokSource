package X;

import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566115Su implements C0DU7 {
    public static final /* synthetic */ int h = 0;
    public final String a;
    public final NoticePopUp b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;

    public C20566115Su() {
        this(null, null, 0, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20566115Su)) {
            return false;
        }
        C20566115Su c20566115Su = (C20566115Su) obj;
        return Intrinsics.areEqual(this.a, c20566115Su.a) && Intrinsics.areEqual(this.b, c20566115Su.b) && this.c == c20566115Su.c && this.d == c20566115Su.d && this.e == c20566115Su.e && this.f == c20566115Su.f && Intrinsics.areEqual(this.g, c20566115Su.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NoticePopUp noticePopUp = this.b;
        int iHashCode2 = (((((((((iHashCode + (noticePopUp == null ? 0 : noticePopUp.hashCode())) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31;
        String str2 = this.g;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentHeaderWithSortVO(noticeDesc=");
        sb.append(this.a);
        sb.append(", noticePopUp=");
        sb.append(this.b);
        sb.append(", mode=");
        sb.append(this.c);
        sb.append(", highLightStart=");
        sb.append(this.d);
        sb.append(", highLightEnd=");
        sb.append(this.e);
        sb.append(", highLightColorId=");
        sb.append(this.f);
        sb.append(", frontIconUrl=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20566115Su(String str, NoticePopUp noticePopUp, int i, String str2, int i2) {
        int i3;
        int i4;
        str = (i2 & 1) != 0 ? "" : str;
        noticePopUp = (i2 & 2) != 0 ? null : noticePopUp;
        i = (i2 & 4) != 0 ? 0 : i;
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 16) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        int i5 = (i2 & 32) != 0 ? -1 : 0;
        str2 = (i2 & 64) != 0 ? null : str2;
        this.a = str;
        this.b = noticePopUp;
        this.c = i;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = str2;
    }
}
