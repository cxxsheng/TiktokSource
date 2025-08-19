package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734760v8R extends C1734770v8S {

    @SerializedName("author")
    public Author LIZ;

    @SerializedName("origin")
    public UrlModel LIZIZ;

    @SerializedName("thumbnail")
    public UrlModel LIZJ;

    @SerializedName("image_id")
    public long LJ;

    @SerializedName("sticker_type")
    public int LJFF;

    @SerializedName("origin_package_id")
    public long LJII;

    @SerializedName("source_schema")
    public String LJIIJJI;
    public transient String LJIIL;
    public transient int LJIILIIL;
    public transient int LJIILLIIL;
    public transient int LJIJ;

    @SerializedName("id")
    public String LIZLLL = "";

    @SerializedName("source")
    public String LJI = "";

    @SerializedName("emoji_version")
    public String LJIIIIZZ = "";

    @SerializedName("display_name")
    public String LJIIIZ = "";

    @SerializedName("source_desc")
    public String LJIIJ = "";
    public transient long LJIILJJIL = -1;
    public transient int LJIILL = -1;
    public transient String LJIIZILJ = "";

    public final Author LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final UrlModel LJFF() {
        return this.LIZIZ;
    }

    public final long LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final UrlModel LJIIJJI() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        if (this.LJFF == 15) {
            return "avatar";
        }
        return "";
    }

    public final boolean LJIIL() {
        return Intrinsics.areEqual(this.LJI, "avatar");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerBean(origin=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", keyword=");
        sb.append(this.LJIIL);
        sb.append(", queryIndex=");
        sb.append(this.LJIILIIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(Author author) {
        this.LIZ = author;
    }

    public final void LJIILJJIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILL(long j) {
        this.LJ = j;
    }

    public final void LJIILLIIL(UrlModel urlModel) {
        this.LIZIZ = urlModel;
    }

    public final void LJIIZILJ(long j) {
        this.LJII = j;
    }

    public final void LJIJI(UrlModel urlModel) {
        this.LIZJ = urlModel;
    }

    public final void LJIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }
}
