package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV7 {
    public static final float LIZ;
    public static final float LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    static {
        /*
            int r1 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJ()
            r4 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0 = 1
            if (r1 != r0) goto L27
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto L53
            float r0 = r0.fontScale
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L1a:
            float r1 = X.C337620D5h.LIZLLL(r2, r0)
            r0 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L4f
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 > 0) goto L4f
        L27:
            r3 = 1065353216(0x3f800000, float:1.0)
        L29:
            X.C0NV7.LIZ = r3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r1 = r1 / r0
            r0 = 1136361472(0x43bb8000, float:375.0)
            float r1 = r1 / r0
            X.C0NV7.LIZIZ = r1
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 <= 0) goto L4c
            r4 = 1
        L4c:
            X.C0NV7.LIZJ = r4
            return
        L4f:
            r3 = 1066611507(0x3f933333, float:1.15)
            goto L29
        L53:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NV7.<clinit>():void");
    }

    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue() * LIZ * LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }
}
