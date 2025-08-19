package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0xvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842210xvk {
    public final int LIZ;
    public final List<Integer> LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;
    public final List<Integer> LJ;
    public final List<Integer> LJFF;
    public final boolean LJI;
    public final Drawable LJII;

    public C1842210xvk(int i, List padding, Integer num, int i2, List list, List list2, boolean z, Drawable drawable, int i3) {
        i = (i3 & 1) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : i;
        if ((i3 & 2) != 0) {
            float f = 16;
            float f2 = 4;
            padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))});
        }
        num = (i3 & 4) != 0 ? null : num;
        i2 = (i3 & 8) != 0 ? 28 : i2;
        list = (i3 & 16) != 0 ? null : list;
        list2 = (i3 & 32) != 0 ? null : list2;
        z = (i3 & 64) != 0 ? true : z;
        drawable = (i3 & 128) != 0 ? null : drawable;
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.LIZ = i;
        this.LIZIZ = padding;
        this.LIZJ = num;
        this.LIZLLL = i2;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = z;
        this.LJII = drawable;
    }
}
