package com.bytedance.android.ecom.arch.slice.render.context;

import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class SlcDisplayMetrics {
    public static final Companion Companion = new Companion();
    public static final SlcDisplayMetrics defaultDisplayMetrics = Companion.LIZ(true);
    public final float density;
    public final float fontScale;
    public final float fontScaledDensity;
    public final float viewScaledDensity;

    public static final SlcDisplayMetrics getDefaultDisplayMetrics() {
        return defaultDisplayMetrics;
    }

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.density), Float.valueOf(this.viewScaledDensity), Float.valueOf(this.fontScaledDensity), Float.valueOf(this.fontScale)};
    }

    @JvmStatic
    public static final SlcDisplayMetrics getSlcDisplayMetricsBaseOnDefault(boolean z) {
        Companion.getClass();
        return Companion.LIZ(z);
    }

    @JvmStatic
    public static final SlcDisplayMetrics getSlcDisplayMetricsBaseOnWidth(float f, float f2) {
        return Companion.getSlcDisplayMetricsBaseOnWidth(f, f2);
    }

    @JvmStatic
    public static final SlcDisplayMetrics getSlcDisplayMetricsOnWidthAndScale(float f, float f2, float f3) {
        return Companion.getSlcDisplayMetricsOnWidthAndScale(f, f2, f3);
    }

    public final float component1() {
        return this.density;
    }

    public final float component2() {
        return this.viewScaledDensity;
    }

    public final float component3() {
        return this.fontScaledDensity;
    }

    public final float component4() {
        return this.fontScale;
    }

    public final SlcDisplayMetrics copy(float f, float f2, float f3, float f4) {
        return new SlcDisplayMetrics(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcDisplayMetrics) {
            return CheckNpe.checkEqual(((SlcDisplayMetrics) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlcDisplayMetrics:%s,%s,%s,%s", getObjects());
    }

    public static final class Companion {
        public final SlcDisplayMetrics getDefaultDisplayMetrics() {
            return SlcDisplayMetrics.defaultDisplayMetrics;
        }

        @JvmStatic
        public static SlcDisplayMetrics LIZ(boolean z) {
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
            float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity;
            if (!z) {
                f2 = f;
            }
            return new SlcDisplayMetrics(f, f, f2, 1.0f);
        }

        @JvmStatic
        public final SlcDisplayMetrics getSlcDisplayMetricsBaseOnWidth(float f, float f2) {
            return getSlcDisplayMetricsOnWidthAndScale(f, 1.0f, f2);
        }

        @JvmStatic
        public final SlcDisplayMetrics getSlcDisplayMetricsOnWidthAndScale(float f, float f2, float f3) {
            float fCoerceAtMost;
            float f4;
            float f5;
            float f6 = 0;
            if (f <= f6) {
                fCoerceAtMost = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
            } else {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels) / f;
            }
            if (f2 > f6) {
                f4 = f2 * fCoerceAtMost;
            } else {
                f4 = fCoerceAtMost;
            }
            if (f3 > f6) {
                f5 = fCoerceAtMost * f3;
            } else {
                f3 = 1.0f;
                f5 = fCoerceAtMost;
            }
            return new SlcDisplayMetrics(fCoerceAtMost, f4, f5, f3);
        }
    }

    public final SlcDisplayMetrics copyWithScale(float f, float f2) {
        return copy(this.density, this.viewScaledDensity * f, this.fontScaledDensity * f2, this.fontScale * f2);
    }

    @JvmStatic
    public static final SlcDisplayMetrics getSlcDisplayMetricsForTest$slice_render_release(final float f, final float f2, final float f3) {
        Companion.getClass();
        if (f > 0.0f && f2 > 0.0f && f3 > 0.0f) {
            return new SlcDisplayMetrics(f, f3, f2, 1.0f);
        }
        SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics$Companion$getSlcDisplayMetricsForTest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSlcDisplayMetricsBaseOnWidth density(");
                sb.append(f);
                sb.append(") fontScaledDensity(");
                sb.append(f2);
                sb.append(") viewScaledDensity(");
                sb.append(f3);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        return new SlcDisplayMetrics(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity, 1.0f);
    }

    public SlcDisplayMetrics(float f, float f2, float f3, float f4) {
        this.density = f;
        this.viewScaledDensity = f2;
        this.fontScaledDensity = f3;
        this.fontScale = f4;
    }
}
