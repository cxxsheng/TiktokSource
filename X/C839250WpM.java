package X;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.dux.radio.DuxRadio;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0WpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839250WpM extends StateListDrawable {
    public final /* synthetic */ DuxRadio a;

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.a.getAdaptLargeFont() && this.a.e) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (this.a.getAdaptLargeFont() && !this.a.e) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.a.getAdaptLargeFont() && this.a.e) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (this.a.getAdaptLargeFont() && !this.a.e) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public C839250WpM(DuxRadio duxRadio) {
        this.a = duxRadio;
    }

    public final Drawable LIZ(Integer num) {
        if (num != null) {
            DuxRadio duxRadio = this.a;
            num.intValue();
            return AppCompatResources.getDrawable(duxRadio.getContext(), num.intValue());
        }
        return null;
    }

    public final void LIZIZ(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num3 != null && num4 != null) {
            addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, LIZ(num));
            addState(new int[]{R.attr.state_checked, -16842910}, LIZ(num2));
            addState(new int[]{-16842912, R.attr.state_enabled}, LIZ(num3));
            addState(new int[]{-16842912, -16842910}, LIZ(num4));
            return;
        }
        addState(new int[]{R.attr.state_enabled}, LIZ(num));
        addState(new int[]{-16842910}, LIZ(num2));
    }
}
