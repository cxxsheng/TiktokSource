package X;

import android.content.Context;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FXB, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FXB {
    public static final List<C1FXB> LJIIIIZZ = new ArrayList();
    public final View LIZ;
    public final C0QQD LIZIZ;
    public boolean LIZJ;
    public C1FXG LIZLLL;
    public final Context LJ;
    public final C738060SqX LJFF;
    public final TransmitHandler LJI;
    public boolean LJII;

    public abstract View LIZLLL();

    public final View LIZIZ() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.LJ, 0.5f));
        View view = new View(this.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f061b73));
        view.setAlpha(0.2f);
        return view;
    }

    public final LinearLayout LIZJ() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        LinearLayout linearLayout = new LinearLayout(this.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setMinimumWidth((int) UIUtils.dip2Px(this.LJ, 104.0f));
        linearLayout.setGravity(16);
        return linearLayout;
    }

    public final void LJ(boolean z) {
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
        C1FXG c1fxg = this.LIZLLL;
        if (c1fxg != null && c1fxg.isShowing()) {
            if (z) {
                C1FXG c1fxg2 = this.LIZLLL;
                if (c1fxg2 != null) {
                    C1FX7 c1fx7 = c1fxg2.e;
                    if (!c1fx7.LIZJ) {
                        FixBubbleLayout fixBubbleLayoutLIZJ = c1fx7.LIZ.LIZIZ().LIZJ();
                        if (fixBubbleLayoutLIZJ != null) {
                            fixBubbleLayoutLIZJ.setVisibility(8);
                        }
                        C1FX5 c1fx5 = c1fx7.LIZIZ;
                        if (c1fx5 != null) {
                            c1fx5.onDestroy();
                        }
                        TimonTransmit.android_view_View_removeCallbacks(c1fx7.LIZ.getContentView(), c1fx7.LJII);
                        c1fx7.LIZ.LIZ().setXOffset(0);
                        c1fx7.LIZ.LIZ().setYOffset(0);
                        c1fx7.LIZ.dismiss();
                    }
                }
            } else {
                C1FXG c1fxg3 = this.LIZLLL;
                if (c1fxg3 != null) {
                    C1FX7 c1fx72 = c1fxg3.e;
                    if (!c1fx72.LIZJ) {
                        c1fx72.LIZ(c1fx72.LIZ.LIZ().getGravity(), false);
                        TimonTransmit.android_view_View_removeCallbacks(c1fx72.LIZ.getContentView(), c1fx72.LJII);
                        c1fx72.LIZ.LIZ().setXOffset(0);
                        c1fx72.LIZ.LIZ().setYOffset(0);
                    }
                }
            }
        }
        this.LIZLLL = null;
    }

    public C1FXB(View contentView, C0QQD c0qqd) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
        this.LIZIZ = c0qqd;
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJ = context;
        this.LJFF = new C738060SqX();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BaseBubbleView_<init>_handler");
        this.LJI = transmitHandler;
    }

    public final LinearLayout LIZ(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) UIUtils.dip2Px(this.LJ, 44.0f));
        LinearLayout linearLayout = new LinearLayout(this.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumWidth((int) UIUtils.dip2Px(this.LJ, 104.0f));
        TextView textView = new TextView(this.LJ);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f061b73));
        textView.setTextSize(14.0f);
        textView.setMaxLines(1);
        textView.setGravity(16);
        textView.setText(this.LJ.getString(i2));
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.LJ, 4.0f);
        layoutParams2.rightMargin = (int) UIUtils.dip2Px(this.LJ, 12.0f);
        layoutParams2.setMarginStart((int) UIUtils.dip2Px(this.LJ, 4.0f));
        layoutParams2.setMarginEnd((int) UIUtils.dip2Px(this.LJ, 12.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        AVAutoRTLImageView aVAutoRTLImageView = new AVAutoRTLImageView(this.LJ, null);
        aVAutoRTLImageView.setImageResource(i);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) UIUtils.dip2Px(this.LJ, 12.0f);
        layoutParams3.setMarginStart((int) UIUtils.dip2Px(this.LJ, 12.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVAutoRTLImageView, layoutParams3);
        linearLayout.addView(aVAutoRTLImageView, 0);
        linearLayout.addView(textView, 1);
        aVAutoRTLImageView.setLayoutDirection(0);
        return linearLayout;
    }

    public void LJFF(final RectF helpBoxRect, final int i, final int i2, final float f, C742340SxR extra) {
        Intrinsics.checkNotNullParameter(helpBoxRect, "helpBoxRect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Iterator it = ((ArrayList) LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ((C1FXB) it.next()).LJ(true);
        }
        if (this.LIZLLL == null) {
            C1FXG c1fxg = new C1FXG(C421590GYg.LIZ(this.LJ));
            this.LIZLLL = c1fxg;
            Intrinsics.checkNotNull(c1fxg);
            this.LJII = extra.LIZ;
            C1FX7 c1fx7 = c1fxg.e;
            c1fx7.LJI = true;
            c1fx7.LIZLLL = 200L;
            c1fx7.LJFF = -1L;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJ.getResources(), R.color.__res_0x7f061b71);
            C1FXD c1fxd = c1fxg.c;
            c1fxd.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            FixBubbleLayout fixBubbleLayoutLIZJ = c1fxd.a.LIZIZ().LIZJ();
            if (fixBubbleLayoutLIZJ != null) {
                fixBubbleLayoutLIZJ.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            C1FXD c1fxd2 = c1fxg.c;
            c1fxd2.b = false;
            FixBubbleLayout fixBubbleLayoutLIZJ2 = c1fxd2.a.LIZIZ().LIZJ();
            if (fixBubbleLayoutLIZJ2 != null) {
                fixBubbleLayoutLIZJ2.setNeedPath(false);
            }
            c1fxg.c.c = false;
            c1fxg.d.LIZ(LIZLLL());
            c1fxg.e.LIZIZ = new C1FX4(this.LJ, c1fxg);
            FixBubbleLayout.z = (int) UIUtils.dip2Px(this.LJ, 15.0f);
        }
        C1FXG c1fxg2 = this.LIZLLL;
        Intrinsics.checkNotNull(c1fxg2);
        new Object() { // from class: X.1FXL
        };
        C1FXC c1fxc = c1fxg2.d;
        c1fxc.getClass();
        c1fxc.getClass();
        c1fxg2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1FXK
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
            }
        });
        this.LJI.postDelayed(new Runnable() { // from class: X.1FXE
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:121:0x03b4  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0165  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1171
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1FXE.run():void");
            }
        }, 200L);
    }
}
