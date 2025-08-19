package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.model.sku.SkuParams;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349490DgG {
    public final SkuParams LIZ;
    public final boolean LIZIZ;

    public final Object LIZIZ() {
        if (BuyNowPerformanceOpt.LJIIIIZZ()) {
            return MapsKt__MapsKt.toMutableMap(this.LIZ.getEventParams());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(this.LIZ.getEventParams()));
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "null cannot be cast to non-null type kotlin.String");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x065c  */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZ() {
        /*
            Method dump skipped, instructions count: 1662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349490DgG.LIZ():java.util.Map");
    }

    public C349490DgG(SkuParams skuParams, boolean z) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
        this.LIZIZ = z;
    }
}
