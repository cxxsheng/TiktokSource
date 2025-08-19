package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastShape;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1EI8, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EI8 {
    @JvmStatic
    public static final IDuxToastOperation LIZLLL(Activity curActivity, CharSequence charSequence, Drawable drawable, Drawable drawable2, int i, Boolean bool) {
        int i2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        if (i == 1) {
            i2 = 3500;
        } else {
            i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        DuxToastContent duxToastContentLIZIZ = LIZIZ(curActivity, 0, drawable, 0, charSequence, 0, drawable2);
        C954403hT c954403hT = new C954403hT(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DuxToastTopLocation duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return duxToastV2.LJFF(curActivity, duxToastContentLIZIZ, c954403hT, duxToastTopLocation, i2, zBooleanValue, true, false);
    }

    public static DuxToastContent LIZIZ(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2) {
        String string;
        if (i2 != 0) {
            string = context.getText(i2).toString();
        } else if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        if (i3 != 0) {
            drawable2 = context.getDrawable(i3);
        }
        if (i != 0) {
            drawable = context.getDrawable(i);
        }
        if (drawable2 != null) {
            if (drawable != null) {
                return new DuxToastContent.DuxToastTextAndTopLeftImageContent(string, drawable2, drawable);
            }
            return new DuxToastContent.DuxToastTextAndLeftImageContent(string, drawable2);
        }
        return new DuxToastContent.DuxToastTextContent(string);
    }

    @JvmStatic
    public static final IDuxToastOperation LIZJ(Activity context, DuxToastContent toastContent, DuxToastShape duxToastShape, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        return DuxToastV2.INSTANCE.LJFF(context, toastContent, duxToastShape, new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), i, z, z2, z3);
    }

    @JvmStatic
    public static final void LIZ(Activity curActivity, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4) {
        int i5 = i4;
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        if (i5 != 0) {
            if (i5 == 1) {
                i5 = 3500;
            }
        } else {
            i5 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        DuxToastV2.INSTANCE.LJFF(curActivity, LIZIZ(curActivity, i, drawable, i2, charSequence, i3, drawable2), new C954403hT(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), i5, false, true, false);
    }
}
