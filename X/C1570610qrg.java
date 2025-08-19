package X;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570610qrg implements QModel {
    public final int a;
    public final String b;
    public final FrameLayout c;
    public final Fragment d;
    public final String e;
    public final String f;
    public final AwemeTextLabelModel g;
    public final String h;
    public final String i;
    public final String j;
    public final UrlModel k;
    public final UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f3438m;
    public final Integer n;
    public final String o;
    public final String p;
    public final Integer q;
    public final Integer r;
    public final Long s;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1570610qrg)) {
            return false;
        }
        C1570610qrg c1570610qrg = (C1570610qrg) obj;
        return this.a == c1570610qrg.a && Intrinsics.areEqual(this.b, c1570610qrg.b) && Intrinsics.areEqual(this.c, c1570610qrg.c) && Intrinsics.areEqual(this.d, c1570610qrg.d) && Intrinsics.areEqual(this.e, c1570610qrg.e) && Intrinsics.areEqual(this.f, c1570610qrg.f) && Intrinsics.areEqual(this.g, c1570610qrg.g) && Intrinsics.areEqual(this.h, c1570610qrg.h) && Intrinsics.areEqual(this.i, c1570610qrg.i) && Intrinsics.areEqual(this.j, c1570610qrg.j) && Intrinsics.areEqual(this.k, c1570610qrg.k) && Intrinsics.areEqual(this.l, c1570610qrg.l) && Intrinsics.areEqual(this.f3438m, c1570610qrg.f3438m) && Intrinsics.areEqual(this.n, c1570610qrg.n) && Intrinsics.areEqual(this.o, c1570610qrg.o) && Intrinsics.areEqual(this.p, c1570610qrg.p) && Intrinsics.areEqual(this.q, c1570610qrg.q) && Intrinsics.areEqual(this.r, c1570610qrg.r) && Intrinsics.areEqual(this.s, c1570610qrg.s);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AwemeTextLabelModel awemeTextLabelModel = this.g;
        int iHashCode4 = (iHashCode3 + (awemeTextLabelModel == null ? 0 : awemeTextLabelModel.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel = this.k;
        int iHashCode8 = (iHashCode7 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.l;
        int iHashCode9 = (iHashCode8 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Integer num = this.f3438m;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.n;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num3 = this.q;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.r;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l = this.s;
        return iHashCode15 + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "SearchEggModel(eggType=" + this.a + ", eggUrl=" + this.b + ", frameLayout=" + this.c + ", fragment=" + this.d + ", creativeId=" + this.e + ", logExtra=" + this.f + ", label=" + this.g + ", openUrl=" + this.h + ", webUrl=" + this.i + ", mpUrl=" + this.j + ", showTrackUrlList=" + this.k + ", clickTrackUrlList=" + this.l + ", countdownSecs=" + this.f3438m + ", changeBgSecs=" + this.n + ", eggId=" + this.o + ", complianceData=" + this.p + ", width=" + this.q + ", height=" + this.r + ", displayType=" + this.s + ')';
    }

    public final String LIZ() {
        String str = this.e;
        if (str == null) {
            String str2 = this.o;
            if (str2 == null) {
                return "0";
            }
            return str2;
        }
        return str;
    }

    public C1570610qrg(int i, String eggUrl, FrameLayout frameLayout, Fragment fragment, String str, String str2, AwemeTextLabelModel awemeTextLabelModel, String str3, String str4, String str5, UrlModel urlModel, UrlModel urlModel2, Integer num, Integer num2, String str6, String str7, Integer num3, Integer num4, Long l) {
        Intrinsics.checkNotNullParameter(eggUrl, "eggUrl");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = i;
        this.b = eggUrl;
        this.c = frameLayout;
        this.d = fragment;
        this.e = str;
        this.f = str2;
        this.g = awemeTextLabelModel;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = urlModel;
        this.l = urlModel2;
        this.f3438m = num;
        this.n = num2;
        this.o = str6;
        this.p = str7;
        this.q = num3;
        this.r = num4;
        this.s = l;
    }
}
