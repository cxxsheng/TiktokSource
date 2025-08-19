package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736230Sna {
    public static float LIZ(float f) {
        return TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static C736220SnZ LIZIZ(TagInteractionStickerStruct bean, Context context) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        float f = 12.0f;
        textView.setTextSize(12.0f);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        String str = bean.title;
        if (str == null) {
            str = "";
        }
        float fMin = Math.min(LIZ(180.0f), textView.getPaint().measureText(str));
        boolean z = true;
        if (bean.type == 1) {
            z = false;
        }
        float fLIZ2 = LIZ(14.0f);
        if (z) {
            fLIZ = fLIZ2 + LIZ(24.0f) + fMin;
            f = 20.0f;
        } else {
            fLIZ = fLIZ2 + LIZ(12.0f) + fMin;
        }
        float fLIZ3 = fLIZ + LIZ(f);
        LIZ(26.0f);
        return new C736220SnZ(fLIZ3);
    }
}
