package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HP {

    @SerializedName("enable_background_images")
    public boolean LIZ;

    @SerializedName("enable_teen_mode_background_images")
    public boolean LIZIZ;

    @SerializedName("enable_ipad_background_images")
    public boolean LIZJ;

    @SerializedName("only_enable_in_main_tab")
    public boolean LIZLLL;

    @SerializedName("only_enable_in_recommend_tab")
    public boolean LJ;

    @SerializedName("channel")
    public final String LJFF;

    @SerializedName("tabbar_filename_light")
    public final String LJI;

    @SerializedName("tabbar_filename_dark")
    public final String LJII;

    @SerializedName("start_timestamp")
    public final long LJIIIIZZ;

    @SerializedName("end_timestamp")
    public final long LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14HP)) {
            return false;
        }
        C14HP c14hp = (C14HP) obj;
        return this.LIZ == c14hp.LIZ && this.LIZIZ == c14hp.LIZIZ && this.LIZJ == c14hp.LIZJ && this.LIZLLL == c14hp.LIZLLL && this.LJ == c14hp.LJ && Intrinsics.areEqual(this.LJFF, c14hp.LJFF) && Intrinsics.areEqual(this.LJI, c14hp.LJI) && Intrinsics.areEqual(this.LJII, c14hp.LJII) && this.LJIIIIZZ == c14hp.LJIIIIZZ && this.LJIIIZ == c14hp.LJIIIZ;
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LJIIIIZZ;
        int i2 = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIZ;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageTabBarConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableTeenMode=");
        sb.append(this.LIZIZ);
        sb.append(", enablePad=");
        sb.append(this.LIZJ);
        sb.append(", onlyEnableInMainTab=");
        sb.append(this.LIZLLL);
        sb.append(", onlyEnableInRecommendTab=");
        sb.append(this.LJ);
        sb.append(", channel=");
        sb.append(this.LJFF);
        sb.append(", fileNameLight=");
        sb.append(this.LJI);
        sb.append(", fileNameDark=");
        sb.append(this.LJII);
        sb.append(", startTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", endTime=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public C14HP() {
        this(false, false, false, false, false, "", "", "", 0L, 0L);
    }

    public final boolean LJII() {
        if (!this.LIZ) {
            C2207811BMi.LIZIZ.LIZLLL("BottomSkin", "[HomePageBottomSkin]not enable");
            return false;
        }
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        }
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HomePageBottomSkin]current_server_time: ");
        sb.append(serverTime);
        c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
        long j = this.LJIIIIZZ;
        if (serverTime < this.LJIIIZ && j <= serverTime) {
            c2207811BMi.LIZLLL("BottomSkin", "[HomePageBottomSkin]config isValid.");
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[HomePageBottomSkin]time not match, startTime:");
        sb2.append(this.LJIIIIZZ);
        sb2.append(", endTime:");
        sb2.append(this.LJIIIZ);
        c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb2));
        return false;
    }

    public C14HP(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = j;
        this.LJIIIZ = j2;
    }
}
