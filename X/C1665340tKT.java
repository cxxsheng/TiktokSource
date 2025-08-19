package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665340tKT implements QModel {
    public final Aweme a;
    public final int b;
    public final Bitmap c;
    public final boolean d;
    public final String e;
    public final String f = "other_homepage_more";
    public final Integer g;
    public final String h;
    public final Boolean i;
    public final int j;
    public final int k;
    public final boolean l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1665340tKT)) {
            return false;
        }
        C1665340tKT c1665340tKT = (C1665340tKT) obj;
        return Intrinsics.areEqual(this.a, c1665340tKT.a) && this.b == c1665340tKT.b && Intrinsics.areEqual(this.c, c1665340tKT.c) && this.d == c1665340tKT.d && Intrinsics.areEqual(this.e, c1665340tKT.e) && Intrinsics.areEqual(this.f, c1665340tKT.f) && Intrinsics.areEqual(this.g, c1665340tKT.g) && Intrinsics.areEqual(this.h, c1665340tKT.h) && Intrinsics.areEqual(this.i, c1665340tKT.i) && this.j == c1665340tKT.j && this.k == c1665340tKT.k && this.l == c1665340tKT.l;
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.b) * 31;
        Bitmap bitmap = this.c;
        int iHashCode2 = (((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.i;
        return ((((((iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdSlidePhotoModel(aweme=" + this.a + ", position=" + this.b + ", bitmap=" + this.c + ", autoPlay=" + this.d + ", originEventType=" + this.e + ", eventType=" + this.f + ", pageType=" + this.g + ", playerKey=" + this.h + ", autoPlayMusic=" + this.i + ", statusBarHeight=" + this.j + ", bottomTabHeight=" + this.k + ", longDescExpanded=" + this.l + ')';
    }

    public C1665340tKT(Aweme aweme, int i, Bitmap bitmap, boolean z, String str, Integer num, String str2, Boolean bool, int i2, int i3, boolean z2) {
        this.a = aweme;
        this.b = i;
        this.c = bitmap;
        this.d = z;
        this.e = str;
        this.g = num;
        this.h = str2;
        this.i = bool;
        this.j = i2;
        this.k = i3;
        this.l = z2;
    }
}
