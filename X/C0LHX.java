package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0LHX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LHX {
    public static final Integer[] LJFF = {6931, 1781};

    @SerializedName(Constants.APP_ID)
    public Integer LIZ;

    @SerializedName("group_id")
    public String LIZIZ;

    @SerializedName("group_type")
    public Integer LIZJ;

    @SerializedName("user_open_id")
    public String LIZLLL;

    @SerializedName("type")
    public int LJ;

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final boolean LIZ() {
        int i = this.LJ;
        if (i == 1 || (i == 0 && ArraysKt___ArraysKt.contains(LJFF, this.LIZ))) {
            return true;
        }
        return false;
    }
}
