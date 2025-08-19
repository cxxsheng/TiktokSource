package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.utils.JsonToStringAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569150qpK {

    @SerializedName("ad_extra_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LIZ;

    @SerializedName("need_log_click")
    public final boolean LIZIZ;

    @SerializedName("refer")
    public final String LIZJ;

    @SerializedName("tag")
    public final String LIZLLL;

    @SerializedName("forbidden_open_3rd_app")
    public final boolean LJ;

    @SerializedName("click_type")
    public final String LJFF;

    @SerializedName("pendant_action_type")
    public final int LJI;

    @SerializedName("product_id")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569150qpK)) {
            return false;
        }
        C1569150qpK c1569150qpK = (C1569150qpK) obj;
        return Intrinsics.areEqual(this.LIZ, c1569150qpK.LIZ) && this.LIZIZ == c1569150qpK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1569150qpK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1569150qpK.LIZLLL) && this.LJ == c1569150qpK.LJ && Intrinsics.areEqual(this.LJFF, c1569150qpK.LJFF) && this.LJI == c1569150qpK.LJI && Intrinsics.areEqual(this.LJII, c1569150qpK.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJI) * 31;
        String str5 = this.LJII;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxButtonLogModel(adExtraData=");
        sb.append(this.LIZ);
        sb.append(", needLogClick=");
        sb.append(this.LIZIZ);
        sb.append(", refer=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", forbiddenOpen3RdApp=");
        sb.append(this.LJ);
        sb.append(", clickType=");
        sb.append(this.LJFF);
        sb.append(", pendantActionType=");
        sb.append(this.LJI);
        sb.append(", productId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C1569150qpK() {
        this(null, true, null, null, false, null, 0, null);
    }

    public final String LIZJ() {
        String str = this.LIZ;
        String string = null;
        if (str != null) {
            try {
                string = JSONObjectProtectorUtils.getString(new JSONObject(str), "click_type");
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ly.car.api.lyn128", "gexclty", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return string;
    }

    public final void LJIIIZ(String str) {
        this.LIZ = str;
    }

    public C1569150qpK(String str, boolean z, String str2, String str3, boolean z2, String str4, int i, String str5) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z2;
        this.LJFF = str4;
        this.LJI = i;
        this.LJII = str5;
    }
}
