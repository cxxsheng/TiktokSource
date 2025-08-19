package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.12Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19786812Nb {

    @SerializedName("friends_count")
    public Integer LIZ;

    @SerializedName("fans_count")
    public Integer LIZIZ;

    @SerializedName("publish_activeness")
    public Integer LIZJ;

    @SerializedName("message_chat_activeness")
    public Integer LIZLLL;

    @SerializedName("read_time")
    public Long LJ;

    @SerializedName("data_date")
    public String LJFF;

    @SerializedName("m_age_3")
    public String LJI;

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final Long LJI() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            friends_count = ");
        sb.append(this.LIZ);
        sb.append("\n            fans_count = ");
        sb.append(this.LIZIZ);
        sb.append("\n            publish_activeness = ");
        sb.append(this.LIZJ);
        sb.append("\n            message_chat_activeness = ");
        sb.append(this.LIZLLL);
        sb.append("\n            read_time = ");
        sb.append(this.LJ);
        sb.append("\n            data_date = ");
        sb.append(this.LJFF);
        sb.append("\n            m_age_3 = ");
        sb.append(this.LJI);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public final void LJII(String str) {
        this.LJI = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJFF = str;
    }

    public final void LJIIIZ(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJIIJ(Integer num) {
        this.LIZ = num;
    }

    public final void LJIIJJI(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIL(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIILIIL(Long l) {
        this.LJ = l;
    }
}
