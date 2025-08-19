package X;

import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2312211FVw {
    public boolean LIZ;
    public boolean LIZIZ;
    public Boolean LIZJ;
    public int LIZLLL;
    public String LJ;
    public Function1<? super C1FUB, Unit> LJFF;
    public Function1<? super C1FV0, Unit> LJI;

    public final int LIZ() {
        int i = this.LIZLLL;
        if (i == 0) {
            if (this.LIZ) {
                return R.string.__res_0x7f118c84;
            }
            return R.string.__res_0x7f118c83;
        }
        return i;
    }

    public final boolean LIZIZ() {
        Boolean bool = this.LIZJ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        return this.LIZ;
    }

    public C2312211FVw(Boolean bool, int i, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        bool = (i2 & 8) != 0 ? null : bool;
        i = (i2 & 16) != 0 ? 0 : i;
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = bool;
        this.LIZLLL = i;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }
}
