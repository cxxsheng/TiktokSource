package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352541GwD {

    @SerializedName("icon_url")
    public String LIZ;

    @SerializedName("icon_content")
    public String LIZIZ;

    @SerializedName("icon_size")
    public String LIZJ;

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZ() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return "";
        }
        return this.LIZIZ;
    }

    public C2352541GwD(C2352521GwB c2352521GwB) {
    }
}
