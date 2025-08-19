package X;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SW4, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SW4 {
    public static final List<C0SW4> LJIIIIZZ = new ArrayList();
    public final View LIZ;
    public final C0SX5 LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C735770Smq LJ;
    public final Context LJFF;
    public final C738060SqX LJI;
    public final TransmitHandler LJII;

    public final void LIZIZ(boolean z) {
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
        C735770Smq c735770Smq = this.LJ;
        if (c735770Smq != null && c735770Smq.isShowing()) {
            if (z) {
                C735770Smq c735770Smq2 = this.LJ;
                if (c735770Smq2 != null) {
                    c735770Smq2.LJII();
                }
            } else {
                C735770Smq c735770Smq3 = this.LJ;
                if (c735770Smq3 != null) {
                    c735770Smq3.LJI();
                }
            }
        }
        this.LJ = null;
    }

    public C0SW4(View contentView, C726800SWd c726800SWd) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
        this.LIZIZ = c726800SWd;
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJFF = context;
        this.LJI = new C738060SqX();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BaseBubbleView_<init>_handler");
        this.LJII = transmitHandler;
    }

    public final LinearLayout LIZ(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) UIUtils.dip2Px(this.LJFF, 44.0f));
        LinearLayout linearLayout = new LinearLayout(this.LJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumWidth((int) UIUtils.dip2Px(this.LJFF, 104.0f));
        TextView textView = new TextView(this.LJFF);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJFF.getResources(), R.color.__res_0x7f061b21));
        textView.setTextSize(14.0f);
        textView.setMaxLines(1);
        textView.setGravity(16);
        textView.setText(this.LJFF.getString(i2));
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.LJFF, 4.0f);
        layoutParams2.rightMargin = (int) UIUtils.dip2Px(this.LJFF, 12.0f);
        layoutParams2.setMarginStart((int) UIUtils.dip2Px(this.LJFF, 4.0f));
        layoutParams2.setMarginEnd((int) UIUtils.dip2Px(this.LJFF, 12.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        AVAutoRTLImageView aVAutoRTLImageView = new AVAutoRTLImageView(this.LJFF, null);
        aVAutoRTLImageView.setImageResource(i);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) UIUtils.dip2Px(this.LJFF, 12.0f);
        layoutParams3.setMarginStart((int) UIUtils.dip2Px(this.LJFF, 12.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVAutoRTLImageView, layoutParams3);
        linearLayout.addView(aVAutoRTLImageView, 0);
        linearLayout.addView(textView, 1);
        aVAutoRTLImageView.setLayoutDirection(0);
        return linearLayout;
    }
}
