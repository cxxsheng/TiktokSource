package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0FzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412330FzQ {

    @SerializedName("show_seconds")
    public final Long LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("icon")
    public final C412340FzR LIZJ;

    @SerializedName("biz_params")
    public final Map<String, String> LIZLLL;

    @SerializedName("exp_param")
    public final String LJ;

    public final Map<String, String> LIZ() {
        return this.LIZLLL;
    }

    public C412330FzQ() {
        this(null, null, null, null, null);
    }

    public C412330FzQ(Long l, String str, C412340FzR c412340FzR, Map<String, String> map, String str2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = c412340FzR;
        this.LIZLLL = map;
        this.LJ = str2;
    }
}
