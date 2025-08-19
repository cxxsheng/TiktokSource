package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0MEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569420MEv {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("group_types")
    public List<Integer> LIZLLL;

    @SerializedName("icon_light")
    public String LJ;

    @SerializedName("icon_dark")
    public String LJFF;

    public final List<Integer> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C569420MEv() {
        this(null, 0, null, null, null, null);
    }

    public C569420MEv(String str, int i, String str2, List<Integer> list, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
