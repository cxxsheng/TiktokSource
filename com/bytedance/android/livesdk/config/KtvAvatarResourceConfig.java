package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public class KtvAvatarResourceConfig {
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;

    @SerializedName("boy_bg")
    public String LIZ;

    @SerializedName("girl_bg")
    public String LIZIZ;

    @SerializedName("auth_icon")
    public String LIZJ;

    @SerializedName(AuthorBox.TYPE)
    public String LIZLLL;

    public String getAuthIcon() {
        String str = this.LIZJ;
        String str2 = LJI;
        if (str == null || str.isEmpty()) {
            return str2;
        }
        return str;
    }

    public String getBoyWithBg() {
        String str = this.LIZ;
        String str2 = LJ;
        if (str == null || str.isEmpty()) {
            return str2;
        }
        return str;
    }

    public String getGirlWithBg() {
        String str = this.LIZIZ;
        String str2 = LJFF;
        if (str == null || str.isEmpty()) {
            return str2;
        }
        return str;
    }

    static {
        boolean z = LiveFlavorUtils.isDouyin;
        if (!z) {
            boolean z2 = LiveFlavorUtils.isDylite;
        }
        LJ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/avatar_male.png";
        if (!z) {
            boolean z3 = LiveFlavorUtils.isDylite;
        }
        LJFF = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/avatar_female.png";
        if (!z) {
            boolean z4 = LiveFlavorUtils.isDylite;
        }
        LJI = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_icon_ktv_avatar_agreement.png";
        if (!z) {
            boolean z5 = LiveFlavorUtils.isDouyin;
        }
    }
}
