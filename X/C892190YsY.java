package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C892190YsY extends AbstractC892220Ysb {
    public final int LIZLLL;

    @Override // X.AbstractC892220Ysb
    public int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return -1;
    }

    @Override // X.AbstractC892220Ysb
    public final int LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC892220Ysb
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int screenHeight = UIUtils.getScreenHeight(context);
        if (C860380XiL.LIZ()) {
            return C860380XiL.LIZIZ();
        }
        return screenHeight;
    }

    @Override // X.AbstractC892220Ysb
    public float LIZIZ(int i, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14HI.LIZIZ(context, Integer.valueOf(i), new ALambdaS905S0100000_21(this, 148));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C892190YsY(int i, int i2, boolean z, int i3) {
        int iLJIILLIIL;
        if ((i3 & 8) != 0) {
            Lazy lazy = SearchTools.LIZ;
            iLJIILLIIL = SearchTools.LJIILLIIL();
        } else {
            iLJIILLIIL = 0;
        }
        super(iLJIILLIIL, (i3 & 32) != 0 ? 0 : i2, 64);
        this.LIZLLL = iLJIILLIIL;
    }
}
