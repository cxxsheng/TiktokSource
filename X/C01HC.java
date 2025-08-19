package X;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* renamed from: X.01HC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HC {

    @SerializedName("strategy")
    public final int LIZ;

    @SerializedName("buffer_threshold_list")
    public final C01HB[] LIZIZ;

    @SerializedName("progress_callback_cnt_limit")
    public final int LIZJ;

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final C01HB LIZ(long j) {
        C01HB[] c01hbArr = this.LIZIZ;
        if (c01hbArr == null || c01hbArr.length == 0) {
            return null;
        }
        Iterator it = ArrayIteratorKt.iterator(c01hbArr);
        while (it.hasNext()) {
            C01HB c01hb = (C01HB) it.next();
            if (c01hb.LJI(j)) {
                return c01hb;
            }
        }
        return null;
    }

    public C01HC(int i, C01HB[] c01hbArr, int i2) {
        this.LIZ = i;
        this.LIZIZ = c01hbArr;
        this.LIZJ = i2;
    }
}
