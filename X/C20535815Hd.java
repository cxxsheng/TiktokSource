package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.antiaddiction.view.CountdownTextView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20535815Hd implements InterfaceC20804816Mp {
    public final Context LIZ;
    public final FeedItem LIZIZ;
    public final C20538015Hz LIZJ;
    public final C15C1 LIZLLL;
    public View LJ;
    public TextView LJFF;
    public TextView LJI;
    public CountdownTextView LJII;
    public TextView LJIIIIZZ;

    @Override // X.InterfaceC20804816Mp
    public final void LIZJ() {
    }

    @Override // X.InterfaceC20804816Mp
    public final void LIZIZ() {
        AnimationSet animationSetLIZ;
        View view = this.LJ;
        if (view != null) {
            animationSetLIZ = C291700BOr.LIZ(view, TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f)), TuplesKt.to(new PointF(0.0f, UIUtils.dip2Px(this.LIZ, 10.0f)), new PointF(0.0f, 0.0f)), PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
        } else {
            animationSetLIZ = null;
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.startAnimation(animationSetLIZ);
        }
        View view3 = this.LJ;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        CountdownTextView countdownTextView = this.LJII;
        if (countdownTextView != null) {
            countdownTextView.LJIJJLI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    @Override // X.InterfaceC20804816Mp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated() {
        /*
            r6 = this;
            android.widget.TextView r2 = r6.LJIIIIZZ
            if (r2 == 0) goto Ld
            Y.ACListenerS79S0100000_42 r1 = new Y.ACListenerS79S0100000_42
            r0 = 2
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        Ld:
            android.widget.TextView r1 = r6.LJIIIIZZ
            r5 = 0
            if (r1 == 0) goto L1f
            X.15C1 r0 = r6.LIZLLL
            if (r0 == 0) goto L84
            X.15C3 r0 = r0.LIZJ
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.LIZ
        L1c:
            r1.setText(r0)
        L1f:
            android.widget.TextView r1 = r6.LJFF
            if (r1 == 0) goto L2c
            X.15C1 r0 = r6.LIZLLL
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.LIZ
        L29:
            r1.setText(r0)
        L2c:
            android.widget.TextView r1 = r6.LJI
            if (r1 == 0) goto L39
            X.15C1 r0 = r6.LIZLLL
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.LIZIZ
        L36:
            r1.setText(r0)
        L39:
            X.15C1 r0 = r6.LIZLLL
            if (r0 == 0) goto L74
            boolean r1 = r0.LJFF
            r0 = 1
            if (r1 != r0) goto L74
            X.15Hz r0 = r6.LIZJ
            if (r0 == 0) goto L75
            long r0 = r0.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L75
            X.15Hz r0 = r6.LIZJ
            long r3 = r0.LJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L75
            long r0 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
        L61:
            com.bytedance.android.livesdk.antiaddiction.view.CountdownTextView r4 = r6.LJII
            if (r4 == 0) goto L74
            if (r5 == 0) goto L74
            long r2 = r5.longValue()
            kotlin.jvm.internal.ALambdaS873S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS873S0100000_42
            r0 = 5
            r1.<init>(r6, r0)
            r4.LJIJJ(r2, r1)
        L74:
            return
        L75:
            X.15Hz r0 = r6.LIZJ
            if (r0 == 0) goto L61
            long r0 = r0.LJFF
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            goto L61
        L80:
            r0 = r5
            goto L36
        L82:
            r0 = r5
            goto L29
        L84:
            r0 = r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20535815Hd.onViewCreated():void");
    }

    @Override // X.InterfaceC20804816Mp
    public final void LIZ(ViewGroup container) throws Throwable {
        TextView textView;
        TextView textView2;
        CountdownTextView countdownTextView;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d37c5, container, true);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25r_res_0x7f0abd0c);
        } else {
            textView = null;
        }
        this.LJFF = textView;
        View view = this.LJ;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._25q_res_0x7f0abd0b);
        } else {
            textView2 = null;
        }
        this.LJI = textView2;
        View view2 = this.LJ;
        if (view2 != null) {
            countdownTextView = (CountdownTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._25o_res_0x7f0abd09);
        } else {
            countdownTextView = null;
        }
        this.LJII = countdownTextView;
        View view3 = this.LJ;
        if (view3 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1sh_res_0x7f0ab4aa);
        }
        this.LJIIIIZZ = textView3;
    }

    public C20535815Hd(Context context, FeedItem feedItem, C20538015Hz c20538015Hz, C15C1 c15c1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = feedItem;
        this.LIZJ = c20538015Hz;
        this.LIZLLL = c15c1;
    }
}
