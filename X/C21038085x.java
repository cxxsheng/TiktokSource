package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.085x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C21038085x implements InterfaceC1722160uo7 {
    @Override // X.InterfaceC1722160uo7
    public final int LIZ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1722160uo7
    public final int LIZIZ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1722160uo7
    public final int LIZJ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1722160uo7
    public final float LIZLLL() {
        return TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    @Override // X.InterfaceC1722160uo7
    public final int getItemWidth() {
        return LIZ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1722160uo7
    public int getPanelHeight() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
