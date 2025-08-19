package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Mc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576190Mc2 {
    public final View LIZ;
    public final DmtTextView LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;

    public final void LIZ() {
        float f = 16;
        IMViewExtKt.LIZJ(this.LIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IMViewExtKt.LJI(this.LIZIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void LIZJ(int i) {
        if (i == 0) {
            return;
        }
        this.LIZIZ.setTextColor(i);
        IMViewExtKt.LIZJ(this.LIZ, 0);
        IMViewExtKt.LJI(this.LIZIZ, 0);
        Drawable background = this.LIZ.getBackground();
        if (background != null) {
            background.setTint(i);
        }
        this.LIZ.setBackgroundDrawable(background);
    }

    public C576190Mc2(View refContainer, int i) {
        Intrinsics.checkNotNullParameter(refContainer, "refContainer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refContainer, R.id._0ds_res_0x7f0aabfc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refContainer, R.id._3eh_res_0x7f0abf0d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Context context = refContainer.getContext();
        this.LIZJ = context;
        if (i <= 0) {
            Intrinsics.checkNotNullExpressionValue(context, "context");
            i = C1743720vMt.LIZ(ZoomUtils.LJI(context, -26), context, false);
        }
        this.LIZLLL = i;
    }

    public final void LIZIZ(C0MYS config, CharSequence realHint, InterfaceC576170Mc0 sireContext) {
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(realHint, "realHint");
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        boolean highLight = sireContext.getHighLight();
        this.LIZIZ.setMaxWidth(this.LIZLLL);
        this.LIZIZ.setText(realHint);
        if (realHint.length() <= Constants.LIZLLL) {
            EmojiViewHelper.LJII(this.LIZIZ, " TextSireViewManager.updateHintRef", "chat_room_msg");
        }
        if (highLight) {
            i = config.LJJIIJZLJL;
        } else {
            i = config.LJ;
        }
        this.LIZIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, i));
        if (highLight) {
            this.LIZ.setBackgroundResource(config.LJJIIZ);
            return;
        }
        Drawable drawableLIZ = C576210Mc4.LIZ(this.LIZ.getContext(), config, sireContext);
        if (drawableLIZ == null) {
            return;
        }
        this.LIZ.setBackgroundDrawable(drawableLIZ);
    }
}
