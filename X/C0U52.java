package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U52, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U52 {

    @SerializedName("template_id")
    public Long LIZ;

    @SerializedName(Constants.APP_ID)
    public Integer LIZIZ;

    @SerializedName("region_key")
    public String LIZJ;

    @SerializedName("type")
    public Integer LIZLLL;

    @SerializedName("media_id")
    public Long LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJFF;

    @SerializedName("desc")
    public String LJI;

    @SerializedName("width")
    public Integer LJII;

    @SerializedName("height")
    public Integer LJIIIIZZ;

    @SerializedName("md5")
    public String LJIIIZ;

    @SerializedName("TemplateUri")
    public String LJIIJ;

    @SerializedName("cover")
    public C770790U5i LJIIJJI;

    @SerializedName("tags")
    public List<String> LJIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILIIL;

    @SerializedName("image_template_ext")
    public C770840U5n LJIILJJIL;

    @SerializedName("video_template_ext")
    public C2318441FiJ LJIILL;

    @SerializedName("provider")
    public Integer LJIILLIIL;
    public String LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;

    public final C770790U5i LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJIILIIL;
    }

    public final C770840U5n LIZJ() {
        return this.LJIILJJIL;
    }

    public final Long LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LJIILLIIL;
    }

    public final Long LJFF() {
        return this.LIZ;
    }

    public final int hashCode() {
        String str = this.LJIIIZ;
        if (str != null) {
            return str.hashCode();
        }
        return super.hashCode();
    }

    public C0U52() {
        this(-1L, -1, "", -1, -1L, "", "", -1, -1, "", "", null, CollectionsKt__CollectionsKt.emptyList(), "", null, null, null);
    }

    public final void LJI(Integer num) {
        this.LJIILLIIL = num;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0U52) {
            return Intrinsics.areEqual(this.LIZ, ((C0U52) obj).LIZ);
        }
        return false;
    }

    public C0U52(Long l, Integer num, String str, Integer num2, Long l2, String str2, String str3, Integer num3, Integer num4, String str4, String str5, C770790U5i c770790U5i, List<String> list, String str6, C770840U5n c770840U5n, C2318441FiJ c2318441FiJ, Integer num5) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = num2;
        this.LJ = l2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num3;
        this.LJIIIIZZ = num4;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = c770790U5i;
        this.LJIIL = list;
        this.LJIILIIL = str6;
        this.LJIILJJIL = c770840U5n;
        this.LJIILL = c2318441FiJ;
        this.LJIILLIIL = num5;
        this.LJIIZILJ = "";
    }
}
