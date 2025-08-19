package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148440fsl {

    @SerializedName("douyin_auth_alert_title")
    public final String LIZ;

    @SerializedName("douyin_auth_alert_image_url")
    public final String LIZIZ;

    @SerializedName("douyin_auth_alert_desc")
    public final String LIZJ;

    @SerializedName("douyin_auth_alert_confirm_btn_title")
    public final String LIZLLL;

    @SerializedName("douyin_auth_alert_cancel_btn_title")
    public final String LJ;

    @SerializedName("douyin_auth_alert_hide_cancel_btn")
    public final boolean LJFF;

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        String str = this.LIZIZ;
        if (str == null) {
            return "https://p3.douyinpic.com/aweme-client-static-resource/contacts_alert_cover_img_v2.png~tplv-obj.image";
        }
        return str;
    }

    public final String LIZ() {
        String str = this.LJ;
        if (str == null) {
            return LJFF(R.string.__res_0x7f111ec3);
        }
        return str;
    }

    public final String LIZIZ() {
        String str = this.LIZLLL;
        if (str == null) {
            return LJFF(R.string.__res_0x7f111ec1);
        }
        return str;
    }

    public final String LIZJ() {
        String str = this.LIZJ;
        if (str == null) {
            return LJFF(R.string.__res_0x7f111ec2);
        }
        return str;
    }

    public final String LJI() {
        String str = this.LIZ;
        if (str == null) {
            return LJFF(R.string.__res_0x7f111ec4);
        }
        return str;
    }

    public static String LJFF(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
