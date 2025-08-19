package X;

import O.O;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.applog.TeaAgent;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318461FiL {

    @SerializedName("cut_same_sdk_version")
    public final String LIZ;

    @SerializedName("source")
    public final String LIZIZ;

    @SerializedName("panel_key")
    public final String LIZJ;

    @SerializedName("access_key")
    public final String LIZLLL;

    @SerializedName("sdk_version")
    public final String LJ;

    @SerializedName("cursor")
    public final int LJFF;

    @SerializedName("count")
    public final int LJI;

    @SerializedName("feature_list")
    public final String LJII;

    @SerializedName("category_ids")
    public final String LJIIIIZZ;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String LJIIIZ;

    @SerializedName("region_key")
    public final String LJIIJ;

    @SerializedName("os_version")
    public final String LJIIJJI;

    @SerializedName("channel")
    public final String LJIIL;

    @SerializedName("device_type")
    public final String LJIILIIL;

    @SerializedName("device_platform")
    public final String LJIILJJIL;

    @SerializedName("device_id")
    public final String LJIILL;

    @SerializedName("aid")
    public final int LJIILLIIL;

    @SerializedName("creation_id")
    public final String LJIIZILJ;

    @SerializedName("need_personal_recommend_priority")
    public final String LJIJ;

    @SerializedName("need_personal_recommend")
    public final String LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318461FiL)) {
            return false;
        }
        C2318461FiL c2318461FiL = (C2318461FiL) obj;
        return Intrinsics.areEqual(this.LIZ, c2318461FiL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2318461FiL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2318461FiL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2318461FiL.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318461FiL.LJ) && this.LJFF == c2318461FiL.LJFF && this.LJI == c2318461FiL.LJI && Intrinsics.areEqual(this.LJII, c2318461FiL.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2318461FiL.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2318461FiL.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2318461FiL.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2318461FiL.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2318461FiL.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2318461FiL.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2318461FiL.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2318461FiL.LJIILL) && this.LJIILLIIL == c2318461FiL.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c2318461FiL.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c2318461FiL.LJIJ) && Intrinsics.areEqual(this.LJIJI, c2318461FiL.LJIJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL) * 31;
        String str3 = this.LJIIZILJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIJ;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIJI.hashCode();
    }

    public final String toString() {
        return O.C("TemplateRequestModel(cutSameSdkVersion=", this.LIZ, ", source=", this.LIZIZ, ", panelKey=", this.LIZJ, ", accessKey=", this.LIZLLL, ", sdkVersion=", this.LJ, ", cursor=", Integer.valueOf(this.LJFF), ", count=", Integer.valueOf(this.LJI), ", featureList=", this.LJII, ", categoryIds=", this.LJIIIIZZ, ", appVersion=", this.LJIIIZ, ", regionKey=", this.LJIIJ, ", osVersion=", this.LJIIJJI, ", channel=", this.LJIIL, ", deviceType=", this.LJIILIIL, ", devicePlatform=", this.LJIILJJIL, ", deviceId=", this.LJIILL, ", aid=", Integer.valueOf(this.LJIILLIIL), ", creation_id=", this.LJIIZILJ, ", needPersonalRecommendPriority=", this.LJIJ, ", needPersonalRecommend=", this.LJIJI, ')');
    }

    public C2318461FiL(String cutSameSdkVersion, String source, String panelKey, String accessKey, String sdkVersion, int i, int i2, String str, String str2, String appVersion, String regionKey, String osVersion, String channel, String deviceType, String devicePlatform, String deviceId, int i3, String str3, String str4, String needPersonalRecommend) {
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(panelKey, "panelKey");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(regionKey, "regionKey");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(devicePlatform, "devicePlatform");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(needPersonalRecommend, "needPersonalRecommend");
        this.LIZ = cutSameSdkVersion;
        this.LIZIZ = source;
        this.LIZJ = panelKey;
        this.LIZLLL = accessKey;
        this.LJ = sdkVersion;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = appVersion;
        this.LJIIJ = regionKey;
        this.LJIIJJI = osVersion;
        this.LJIIL = channel;
        this.LJIILIIL = deviceType;
        this.LJIILJJIL = devicePlatform;
        this.LJIILL = deviceId;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = str3;
        this.LJIJ = str4;
        this.LJIJI = needPersonalRecommend;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2318461FiL(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i3, String str15, String str16, String str17, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str18 = str16;
        String str19 = str13;
        String str20 = str12;
        String str21 = str15;
        String strLIZJ = str11;
        int iLIZ = i3;
        String str22 = str10;
        String strLIZIZ = str8;
        String str23 = str7;
        String strNLETemplateModel_getSupportFeatureList = str6;
        String str24 = str9;
        String serverDeviceId = str14;
        String str25 = (i4 & 2) != 0 ? "loki" : str2;
        strNLETemplateModel_getSupportFeatureList = (i4 & 128) != 0 ? NLETemplateJNI.NLETemplateModel_getSupportFeatureList() : strNLETemplateModel_getSupportFeatureList;
        str23 = (i4 & 256) != 0 ? null : str23;
        strLIZIZ = (i4 & 512) != 0 ? ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ() : strLIZIZ;
        str24 = (i4 & 1024) != 0 ? "cn" : str24;
        str22 = (i4 & 2048) != 0 ? Build.VERSION.RELEASE : str22;
        strLIZJ = (i4 & 4096) != 0 ? C765500Tth.LIZJ() : strLIZJ;
        str20 = (i4 & 8192) != 0 ? Build.MODEL : str20;
        str19 = (i4 & 16384) != 0 ? "android" : str19;
        if ((32768 & i4) != 0) {
            C2268221DjV.LIZ().getApplicationService().getClass();
            serverDeviceId = TeaAgent.getServerDeviceId();
        }
        iLIZ = (65536 & i4) != 0 ? ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ() : iLIZ;
        str21 = (131072 & i4) != 0 ? "" : str21;
        int i5 = 262144 & i4;
        String str26 = ProfileManager.VERSION;
        if (i5 != 0) {
            if (!C0TRM.LJIJI()) {
                str18 = "0";
            } else {
                str18 = ProfileManager.VERSION;
            }
        }
        if ((i4 & 524288) != 0) {
            if (!C0TRM.LJIJI()) {
                str26 = "0";
            }
        } else {
            str26 = str17;
        }
        this(str, str25, str3, str4, str5, i, i2, strNLETemplateModel_getSupportFeatureList, str23, strLIZIZ, str24, str22, strLIZJ, str20, str19, serverDeviceId, iLIZ, str21, str18, str26);
    }
}
