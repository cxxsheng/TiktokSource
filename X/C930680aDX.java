package X;

import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* renamed from: X.0aDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930680aDX {

    @SerializedName("log_extra")
    public String LIZ;

    @SerializedName("creative_id")
    public String LIZIZ;

    @SerializedName("ad_id")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final Bundle LIZJ(Bundle bundle) {
        if (this.LIZIZ == null || this.LIZ == null) {
            return bundle;
        }
        HashMap map = new HashMap();
        String str = this.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("log_extra", str);
        String str3 = this.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        map.put("value", str3);
        String str4 = this.LIZJ;
        if (str4 != null) {
            str2 = str4;
        }
        map.put("ad_id", str2);
        map.put("is_other_channel", "dou_plus");
        bundle.putBoolean("enter_from_dou_plus", true);
        bundle.putSerializable("live_douplus_log_extra", map);
        return bundle;
    }
}
