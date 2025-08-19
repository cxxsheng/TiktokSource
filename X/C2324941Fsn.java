package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324941Fsn implements InterfaceC2326081Fud {

    @SerializedName("raw_query")
    public final String LIZ;

    @SerializedName("query_text")
    public final String LIZIZ;

    @SerializedName("query_type")
    public final String LIZJ;

    @SerializedName("query_text_id")
    public final String LIZLLL;

    @SerializedName("msg_query_id")
    public final String LJ;

    @SerializedName("search_result_from")
    public final String LJFF;

    @SerializedName("search_result_type")
    public final String LJI;

    @SerializedName("server_message_id")
    public final String LJII;

    @SerializedName("strategy_type")
    public final String LJIIIIZZ;

    @SerializedName("conversation_id")
    public final String LJIIIZ;

    @SerializedName("is_complete")
    public final boolean LJIIJ;

    @SerializedName("duration")
    public final Long LJIIJJI;

    @SerializedName("id")
    public final long LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324941Fsn)) {
            return false;
        }
        C2324941Fsn c2324941Fsn = (C2324941Fsn) obj;
        return Intrinsics.areEqual(this.LIZ, c2324941Fsn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2324941Fsn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2324941Fsn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2324941Fsn.LIZLLL) && Intrinsics.areEqual(this.LJ, c2324941Fsn.LJ) && Intrinsics.areEqual(this.LJFF, c2324941Fsn.LJFF) && Intrinsics.areEqual(this.LJI, c2324941Fsn.LJI) && Intrinsics.areEqual(this.LJII, c2324941Fsn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2324941Fsn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2324941Fsn.LJIIIZ) && this.LJIIJ == c2324941Fsn.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c2324941Fsn.LJIIJJI) && this.LJIIL == c2324941Fsn.LJIIL;
    }

    @Override // X.InterfaceC2326081Fud
    public final String getMessageType() {
        return "receive_chat_event_msg";
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Long l = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (l != null ? l.hashCode() : 0)) * 31;
        long j = this.LJIIL;
        return iHashCode11 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "HistoryReceiveDataBaseParams(rawQuery=" + this.LIZ + ", queryText=" + this.LIZIZ + ", queryType=" + this.LIZJ + ", queryTextId=" + this.LIZLLL + ", msgQueryId=" + this.LJ + ", searchResultFrom=" + this.LJFF + ", searchResultType=" + this.LJI + ", serverMessageId=" + this.LJII + ", strategyType=" + this.LJIIIIZZ + ", conversationId=" + this.LJIIIZ + ", isComplete=" + this.LJIIJ + ", duration=" + this.LJIIJJI + ", id=" + this.LJIIL + ')';
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final Long LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public final String LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2326081Fud
    public final long getId() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC2326081Fud
    public final String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static C2324941Fsn LIZ(C2324941Fsn c2324941Fsn, Long l) {
        String str = c2324941Fsn.LIZ;
        String str2 = c2324941Fsn.LIZIZ;
        String str3 = c2324941Fsn.LIZJ;
        String str4 = c2324941Fsn.LIZLLL;
        String str5 = c2324941Fsn.LJ;
        String str6 = c2324941Fsn.LJFF;
        String str7 = c2324941Fsn.LJI;
        String str8 = c2324941Fsn.LJII;
        String str9 = c2324941Fsn.LJIIIIZZ;
        String str10 = c2324941Fsn.LJIIIZ;
        long j = c2324941Fsn.LJIIL;
        c2324941Fsn.getClass();
        return new C2324941Fsn(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, true, l, j);
    }

    public C2324941Fsn(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, Long l, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = z;
        this.LJIIJJI = l;
        this.LJIIL = j;
    }
}
