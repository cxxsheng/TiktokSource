package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821060W2r {

    @SerializedName("open_contacts_auth_setting_text")
    public final String LIZ;

    @SerializedName("close_contacts_auth_setting_text")
    public final String LIZIZ;

    @SerializedName("close_album_auth_setting_text")
    public final String LIZJ;

    @SerializedName("close_location_auth_setting_text")
    public final String LIZLLL;

    @SerializedName("close_camera_auth_setting_text")
    public final String LJ;

    @SerializedName("close_microphone_auth_setting_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C821060W2r)) {
            return false;
        }
        C821060W2r c821060W2r = (C821060W2r) obj;
        return Intrinsics.areEqual(this.LIZ, c821060W2r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c821060W2r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c821060W2r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c821060W2r.LIZLLL) && Intrinsics.areEqual(this.LJ, c821060W2r.LJ) && Intrinsics.areEqual(this.LJFF, c821060W2r.LJFF);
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
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemAuthSettingExplainTextStruct(openContactsAuthSettingText=");
        sb.append(this.LIZ);
        sb.append(", closeContactsAuthSettingText=");
        sb.append(this.LIZIZ);
        sb.append(", closeAlbumAuthSettingText=");
        sb.append(this.LIZJ);
        sb.append(", closeLocationAuthSettingText=");
        sb.append(this.LIZLLL);
        sb.append(", closeCameraAuthSettingText=");
        sb.append(this.LJ);
        sb.append(", closeMicrophoneAuthSettingText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C821060W2r() {
        this("开启后，可以帮助你和通讯录中的朋友在抖音找到彼此。", "关闭后，将无法为你推荐通讯录好友。", "关闭后，将无法上传本地相册/存储中的照片或视频进行发布，也无法下载作品到你的本地相册/存储。", "关闭后，将无法为你推荐位置相关的服务。", "关闭后，将无法使用抖音拍摄作品。", "关闭后，将无法使用抖音拍摄作品。");
    }

    public C821060W2r(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
