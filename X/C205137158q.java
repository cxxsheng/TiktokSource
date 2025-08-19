package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.158q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205137158q {
    public static final JSONObject LJIJI = new JSONObject();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("hint")
    public String LIZJ;

    @SerializedName("highlight")
    public String LIZLLL;

    @SerializedName("sender_image_url")
    public UrlModel LJ;

    @SerializedName("sender_image_url_s")
    public String LJFF;

    @SerializedName("sender_name")
    public String LJI;

    @SerializedName("message_extra")
    public String LJII;
    public transient MessageExtraStruct LJIIIIZZ;

    @SerializedName("image_url")
    public UrlModel LJIIIZ;

    @SerializedName("show_form")
    public int LJIIJ;

    @SerializedName("action")
    public C0X2F LJIIJJI;

    @SerializedName("content_struct")
    public C1919920zx5 LJIIL;

    @SerializedName("rich_schema_structs")
    public List<C15A1> LJIILIIL;

    @SerializedName("unsubscribe")
    public Integer LJIILJJIL;

    @SerializedName("group_disturb")
    public C961030b0U LJIILL;

    @SerializedName("official_disable")
    public C15A7 LJIILLIIL;

    @SerializedName("menu")
    public C1919440zwJ LJIIZILJ;
    public JSONObject LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205137158q)) {
            return false;
        }
        C205137158q c205137158q = (C205137158q) obj;
        return Intrinsics.areEqual(this.LIZ, c205137158q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c205137158q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205137158q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c205137158q.LIZLLL) && Intrinsics.areEqual(this.LJ, c205137158q.LJ) && Intrinsics.areEqual(this.LJFF, c205137158q.LJFF) && Intrinsics.areEqual(this.LJI, c205137158q.LJI) && Intrinsics.areEqual(this.LJII, c205137158q.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c205137158q.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c205137158q.LJIIIZ) && this.LJIIJ == c205137158q.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c205137158q.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c205137158q.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c205137158q.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c205137158q.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c205137158q.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c205137158q.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c205137158q.LJIIZILJ);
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
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        MessageExtraStruct messageExtraStruct = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (messageExtraStruct == null ? 0 : messageExtraStruct.hashCode())) * 31;
        UrlModel urlModel2 = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31) + this.LJIIJ) * 31;
        C0X2F c0x2f = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (c0x2f == null ? 0 : c0x2f.hashCode())) * 31;
        C1919920zx5 c1919920zx5 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (c1919920zx5 == null ? 0 : c1919920zx5.hashCode())) * 31;
        List<C15A1> list = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        C961030b0U c961030b0U = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (c961030b0U == null ? 0 : c961030b0U.hashCode())) * 31;
        C15A7 c15a7 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (c15a7 == null ? 0 : c15a7.hashCode())) * 31;
        C1919440zwJ c1919440zwJ = this.LJIIZILJ;
        return iHashCode16 + (c1919440zwJ != null ? c1919440zwJ.hashCode() : 0);
    }

    public final String toString() {
        return "GeneralNoticeStruct(title=" + this.LIZ + ", content=" + this.LIZIZ + ", hint=" + this.LIZJ + ", highlight=" + this.LIZLLL + ", senderImageUrl=" + this.LJ + ", senderImageStaticUrl=" + this.LJFF + ", senderName=" + this.LJI + ", messageExtra=" + this.LJII + ", messageExtraStruct=" + this.LJIIIIZZ + ", imageUrl=" + this.LJIIIZ + ", showForm=" + this.LJIIJ + ", actionStruct=" + this.LJIIJJI + ", contentNew=" + this.LJIIL + ", otherSchemaStruct=" + this.LJIILIIL + ", unsbscribe=" + this.LJIILJJIL + ", groupDisturbStruct=" + this.LJIILL + ", officialNoticeDisableStruct=" + this.LJIILLIIL + ", officialNoticeMenuStruct=" + this.LJIIZILJ + ')';
    }

    public final C0X2F LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final C1919920zx5 LJ() {
        return this.LJIIL;
    }

    public final C961030b0U LJFF() {
        return this.LJIILL;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final UrlModel LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final C15A7 LJIIJ() {
        return this.LJIILLIIL;
    }

    public final C1919440zwJ LJIIJJI() {
        return this.LJIIZILJ;
    }

    public final List<C15A1> LJIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILJJIL() {
        return this.LJFF;
    }

    public final UrlModel LJIILL() {
        return this.LJ;
    }

    public final String LJIILLIIL() {
        return this.LJI;
    }

    public final int LJIIZILJ() {
        return this.LJIIJ;
    }

    public final String LJIJI() {
        return this.LIZ;
    }

    public final Integer LJIJJ() {
        return this.LJIILJJIL;
    }

    public C205137158q() {
        this(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null);
    }

    public final boolean LIZIZ() {
        List<C01ST> listLIZJ;
        C1919920zx5 c1919920zx5 = this.LJIIL;
        if (c1919920zx5 == null || (listLIZJ = c1919920zx5.LIZJ()) == null || !(!listLIZJ.isEmpty())) {
            return false;
        }
        return true;
    }

    public final String LJIILIIL() {
        C15A1 c15a1;
        List<C15A1> list = this.LJIILIIL;
        if (list != null && (c15a1 = list.get(0)) != null) {
            return c15a1.LIZLLL();
        }
        return null;
    }

    public final boolean LIZ() {
        C1919910zx4 c1919910zx4LIZIZ;
        C1919920zx5 c1919920zx5;
        C1919910zx4 c1919910zx4LIZIZ2;
        String strLIZ;
        C1919910zx4 c1919910zx4LIZIZ3;
        String strLIZJ;
        C1919920zx5 c1919920zx52 = this.LJIIL;
        if (c1919920zx52 != null) {
            c1919910zx4LIZIZ = c1919920zx52.LIZIZ();
        } else {
            c1919910zx4LIZIZ = null;
        }
        if (c1919910zx4LIZIZ == null) {
            return false;
        }
        C1919920zx5 c1919920zx53 = this.LJIIL;
        if ((c1919920zx53 == null || (c1919910zx4LIZIZ3 = c1919920zx53.LIZIZ()) == null || (strLIZJ = c1919910zx4LIZIZ3.LIZJ()) == null || strLIZJ.length() <= 0) && ((c1919920zx5 = this.LJIIL) == null || (c1919910zx4LIZIZ2 = c1919920zx5.LIZIZ()) == null || (strLIZ = c1919910zx4LIZIZ2.LIZ()) == null || strLIZ.length() <= 0)) {
            return false;
        }
        return true;
    }

    public final String LJIJ() {
        String string;
        boolean z;
        try {
            JSONObject jSONObject = this.LJIJ;
            if (jSONObject != null) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "template_id");
            } else {
                string = null;
            }
            if (string != null) {
                return string;
            }
            String str = this.LJII;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                this.LJIJ = LJIJI;
                return "";
            }
            JSONObject jSONObject2 = new JSONObject(this.LJII);
            this.LJIJ = jSONObject2;
            String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "template_id");
            if (string2 == null) {
                return "";
            }
            return string2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.be.gen27", "gtemid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public C205137158q(String str, String str2, String str3, String str4, UrlModel urlModel, String str5, String str6, String str7, MessageExtraStruct messageExtraStruct, UrlModel urlModel2, int i, C0X2F c0x2f, C1919920zx5 c1919920zx5, List<C15A1> list, Integer num, C961030b0U c961030b0U, C15A7 c15a7, C1919440zwJ c1919440zwJ) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = urlModel;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = messageExtraStruct;
        this.LJIIIZ = urlModel2;
        this.LJIIJ = i;
        this.LJIIJJI = c0x2f;
        this.LJIIL = c1919920zx5;
        this.LJIILIIL = list;
        this.LJIILJJIL = num;
        this.LJIILL = c961030b0U;
        this.LJIILLIIL = c15a7;
        this.LJIIZILJ = c1919440zwJ;
    }
}
