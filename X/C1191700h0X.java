package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191700h0X implements QModel {

    @SerializedName("icon")
    public final String a;

    @SerializedName("dark_icon")
    public final String b;

    @SerializedName("text")
    public final String c;

    @SerializedName("style_type")
    public final Integer d;

    @SerializedName("schema")
    public final String e;

    @SerializedName("gradient")
    public final List<String> f;

    @SerializedName("gradient_dark")
    public final List<String> g;

    @SerializedName("icon_alpha")
    public final Float h;

    @SerializedName("stay_time")
    public final Integer i;

    @SerializedName("expand_time")
    public final Integer j;

    @SerializedName("need_forbid_action_report")
    public final Integer k;
    public transient String l;

    /* renamed from: m, reason: collision with root package name */
    public transient Boolean f3033m;
    public transient String n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191700h0X)) {
            return false;
        }
        C1191700h0X c1191700h0X = (C1191700h0X) obj;
        return Intrinsics.areEqual(this.a, c1191700h0X.a) && Intrinsics.areEqual(this.b, c1191700h0X.b) && Intrinsics.areEqual(this.c, c1191700h0X.c) && Intrinsics.areEqual(this.d, c1191700h0X.d) && Intrinsics.areEqual(this.e, c1191700h0X.e) && Intrinsics.areEqual(this.f, c1191700h0X.f) && Intrinsics.areEqual(this.g, c1191700h0X.g) && Intrinsics.areEqual((Object) this.h, (Object) c1191700h0X.h) && Intrinsics.areEqual(this.i, c1191700h0X.i) && Intrinsics.areEqual(this.j, c1191700h0X.j) && Intrinsics.areEqual(this.k, c1191700h0X.k) && Intrinsics.areEqual(this.l, c1191700h0X.l) && Intrinsics.areEqual(this.f3033m, c1191700h0X.f3033m) && Intrinsics.areEqual(this.n, c1191700h0X.n);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.f;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.g;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Float f = this.h;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f3033m;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.n;
        return iHashCode13 + (str6 != null ? str6.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "SearchAiBottomEntranceModel(icon=" + this.a + ", darkIcon=" + this.b + ", text=" + this.c + ", styleType=" + this.d + ", schema=" + this.e + ", gradient=" + this.f + ", gradientDark=" + this.g + ", iconAlpha=" + this.h + ", stayTime=" + this.i + ", expandTime=" + this.j + ", needForbidActionReport=" + this.k + ", pageType=" + this.l + ", cancelExpandWhenPaused=" + this.f3033m + ", groupId=" + this.n + ')';
    }

    public final String LIZ() {
        return this.b;
    }

    public final Integer LIZIZ() {
        return this.j;
    }

    public final List<String> LIZJ() {
        return this.f;
    }

    public final List<String> LIZLLL() {
        return this.g;
    }

    public final String LJ() {
        return this.a;
    }

    public final Float LJFF() {
        return this.h;
    }

    public final Integer LJI() {
        return this.k;
    }

    public final String LJII() {
        return this.e;
    }

    public final Integer LJIIIIZZ() {
        return this.i;
    }

    public final Integer LJIIJ() {
        return this.d;
    }

    public final String LJIIJJI() {
        return this.c;
    }

    public C1191700h0X() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1191700h0X(String str, String str2, String str3, Integer num, String str4, List<String> list, List<String> list2, Float f, Integer num2, Integer num3, Integer num4, String str5, Boolean bool, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
        this.f = list;
        this.g = list2;
        this.h = f;
        this.i = num2;
        this.j = num3;
        this.k = num4;
        this.l = str5;
        this.f3033m = bool;
        this.n = str6;
    }
}
