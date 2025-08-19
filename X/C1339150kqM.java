package X;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.button.DuxButton;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* renamed from: X.0kqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339150kqM extends RecyclerView.ViewHolder {
    public final IDetailFeedContext<DetailFeedParam> a;
    public final ConstraintLayout b;
    public final TextView c;
    public final SimpleDraweeView d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;
    public final DuxButton j;
    public final int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1339150kqM(android.view.View r7, com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.detail.param.DetailFeedParam> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.<init>(r7)
            r6.a = r8
            boolean r0 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r5 = 0
            if (r0 == 0) goto L6f
            r0 = r7
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
        L12:
            r6.b = r0
            r0 = 2131409489(0x7f0aba51, float:1.8440087E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.c = r0
            r0 = 2131384568(0x7f0a58f8, float:1.8389542E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.facebook.drawee.view.SimpleDraweeView r0 = (com.facebook.drawee.view.SimpleDraweeView) r0
            r6.d = r0
            r0 = 2131409487(0x7f0aba4f, float:1.8440083E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.e = r0
            r0 = 2131409488(0x7f0aba50, float:1.8440085E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.f = r0
            r0 = 2131384569(0x7f0a58f9, float:1.8389544E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r6.g = r0
            r0 = 2131409485(0x7f0aba4d, float:1.844008E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.h = r0
            r0 = 2131409486(0x7f0aba4e, float:1.8440081E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.i = r0
            r0 = 2131367226(0x7f0a153a, float:1.8354368E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.bytedance.dux.button.DuxButton r0 = (com.bytedance.dux.button.DuxButton) r0
            r6.j = r0
            if (r8 == 0) goto L71
            goto L73
        L6f:
            r0 = r5
            goto L12
        L71:
            r1 = r5
            goto L87
        L73:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r8.LJJIL()     // Catch: java.lang.Throwable -> L9b
            com.ss.android.ugc.aweme.detail.param.DetailFeedParam r0 = (com.ss.android.ugc.aweme.detail.param.DetailFeedParam) r0     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L71
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.extra     // Catch: java.lang.Throwable -> L9b
            if (r1 == 0) goto L71
            java.lang.String r0 = "music_list_config"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L9b
        L87:
            java.lang.Class<com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig> r0 = com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L9b
            com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig r0 = (com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig) r0     // Catch: java.lang.Throwable -> L9b
            int r0 = r0.getStyle()     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9b
            goto Lae
        L9b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ds.br.mu.cha63.cha64"
            java.lang.String r0 = "<i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lae:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lb5
            r5 = r1
        Lb5:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto Lc0
            int r0 = r5.intValue()
        Lbd:
            r6.k = r0
            return
        Lc0:
            r0 = 1
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339150kqM.<init>(android.view.View, com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext):void");
    }
}
