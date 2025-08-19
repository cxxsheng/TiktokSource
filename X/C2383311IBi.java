package X;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.util.List;

/* renamed from: X.1IBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383311IBi {

    @SerializedName("common")
    public String LIZ;

    @SerializedName("shoot_file")
    public List<C1IBX> LIZIZ;

    @SerializedName("edit_effect")
    public C1IBY LIZJ;

    @SerializedName("edit_template")
    public C1IBY LIZLLL;

    @SerializedName("core")
    public C1IBW LJ;

    @SerializedName("publish")
    public PublishSafeModel LJFF;

    @SerializedName("draft")
    public C2383261IBd LJI;

    @SerializedName("schema_info")
    public C2383241IBb LJII;

    public final String LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }

    public final void LIZJ(C1IBW c1ibw) {
        this.LJ = c1ibw;
    }

    public final void LIZLLL(C2383261IBd c2383261IBd) {
        this.LJI = c2383261IBd;
    }

    public final void LJ(C1IBY c1iby) {
        this.LIZJ = c1iby;
    }

    public final void LJFF(C1IBY c1iby) {
        this.LIZLLL = c1iby;
    }

    public final void LJI(PublishSafeModel publishSafeModel) {
        this.LJFF = publishSafeModel;
    }

    public final void LJII(C2383241IBb c2383241IBb) {
        this.LJII = c2383241IBb;
    }

    public final void LJIIIIZZ(List<C1IBX> list) {
        this.LIZIZ = list;
    }
}
