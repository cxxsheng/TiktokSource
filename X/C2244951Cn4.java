package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Cn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244951Cn4 extends C2244961Cn5 {
    public final boolean LJFF;
    public final int LJI;

    @Override // X.C2244961Cn5
    public final int LIZ() {
        return this.LJI;
    }

    @Override // X.C2244961Cn5
    public final boolean LIZIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2244951Cn4(Context context) {
        boolean z;
        int iRoundToInt;
        int iRoundToInt2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        if (zIsPad && this.LIZ > this.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        if (zIsPad && this.LIZ > this.LIZIZ) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (this.LIZJ) {
                if (zIsPad) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                iRoundToInt = ((this.LIZ - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 4)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3;
            }
            iRoundToInt2 = (int) (iRoundToInt / 0.75d);
        }
        this.LJI = iRoundToInt2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 345.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
