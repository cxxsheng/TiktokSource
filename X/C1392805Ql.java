package X;

import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.05Ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1392805Ql {

    @SerializedName("left")
    public final Integer LIZ;

    @SerializedName("top")
    public final Integer LIZIZ;

    @SerializedName("right")
    public final Integer LIZJ;

    @SerializedName("bottom")
    public final Integer LIZLLL;

    public final Rect LIZ() {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        Integer num = this.LIZ;
        int iLIZIZ4 = 0;
        if (num != null) {
            iLIZIZ = C357840Dtj.LIZIZ(num);
        } else {
            iLIZIZ = 0;
        }
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            iLIZIZ2 = C357840Dtj.LIZIZ(num2);
        } else {
            iLIZIZ2 = 0;
        }
        Integer num3 = this.LIZJ;
        if (num3 != null) {
            iLIZIZ3 = C357840Dtj.LIZIZ(num3);
        } else {
            iLIZIZ3 = 0;
        }
        Integer num4 = this.LIZLLL;
        if (num4 != null) {
            iLIZIZ4 = C357840Dtj.LIZIZ(num4);
        }
        return new Rect(iLIZIZ, iLIZIZ2, iLIZIZ3, iLIZIZ4);
    }

    public C1392805Ql(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
