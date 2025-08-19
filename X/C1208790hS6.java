package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hS6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208790hS6 extends C1207320hPj {

    @SerializedName("double_column_per_display_count")
    public int a;

    @SerializedName("double_column_max_display_count")
    public int b;

    @SerializedName("query")
    public String c;

    @SerializedName("search_id")
    public String d;

    @SerializedName("conversation_id")
    public String e;

    @SerializedName("ai_search_root_card_id")
    public String f;

    @SerializedName("ai_search_double_column_root_card_id")
    public String g;

    @SerializedName("double_column_keyword")
    public String h;

    @SerializedName("fold_id_list")
    public final List<String> i;

    @SerializedName("double_column_search_query")
    public final String j;
    public final transient C1208820hS9 k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208790hS6)) {
            return false;
        }
        C1208790hS6 c1208790hS6 = (C1208790hS6) obj;
        return this.a == c1208790hS6.a && this.b == c1208790hS6.b && Intrinsics.areEqual(this.c, c1208790hS6.c) && Intrinsics.areEqual(this.d, c1208790hS6.d) && Intrinsics.areEqual(this.e, c1208790hS6.e) && Intrinsics.areEqual(this.f, c1208790hS6.f) && Intrinsics.areEqual(this.g, c1208790hS6.g) && Intrinsics.areEqual(this.h, c1208790hS6.h) && Intrinsics.areEqual(this.i, c1208790hS6.i) && Intrinsics.areEqual(this.j, c1208790hS6.j) && Intrinsics.areEqual(this.k, c1208790hS6.k);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.i;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.j;
        return ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.k.hashCode();
    }

    public final String toString() {
        return "SearchDoubleFeedLoadMoreCardModel(doubleColumnPerDisplayCount=" + this.a + ", doubleColumnMaxDisplayCount=" + this.b + ", query=" + this.c + ", searchId=" + this.d + ", conversationId=" + this.e + ", aiSearchRootCardId=" + this.f + ", aiSearchDoubleColumnRootCardId=" + this.g + ", doubleColumnKeyword=" + this.h + ", foldIdList=" + this.i + ", doubleColumnSearchQuery=" + this.j + ", localBusinessInfo=" + this.k + ')';
    }

    public final String LIZIZ() {
        return this.g;
    }

    public final String LIZJ() {
        return this.f;
    }

    public final String LIZLLL() {
        return this.h;
    }

    public final int LJ() {
        return this.b;
    }

    public final int LJFF() {
        return this.a;
    }

    public final String LJI() {
        return this.j;
    }

    public final List<String> LJII() {
        return this.i;
    }

    public final String LJIIIIZZ() {
        return this.c;
    }

    public final String getConversationId() {
        return this.e;
    }

    public final String getSearchId() {
        return this.d;
    }

    public C1208790hS6() {
        this(2, 2, null, null, null, null, null, null, null, null, new C1208820hS9(null));
    }

    public C1208790hS6(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, List<String> list, String str7, C1208820hS9 localBusinessInfo) {
        Intrinsics.checkNotNullParameter(localBusinessInfo, "localBusinessInfo");
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = list;
        this.j = str7;
        this.k = localBusinessInfo;
    }
}
