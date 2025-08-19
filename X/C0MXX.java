package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MXX extends ExViewStub {
    public DuxImageView a;
    public DuxTextView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1ba7;
    }

    public C0MXX(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        C1720800ulv.LIZIZ(parentView);
        this.a = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.nse);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.yg__res_0x7f0a9fef);
        this.b = duxTextView;
        if (this.a != null && duxTextView != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parentView=");
        sb.append(parentView);
        sb.append(", iv=");
        sb.append(this.a);
        sb.append(", tv=");
        sb.append(this.b);
        C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 14);
        setVisibility(8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r5, final X.C581480MkZ r6) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.dux.image.DuxImageView r3 = r4.a
            if (r3 != 0) goto La
            return
        La:
            com.bytedance.dux.text.DuxTextView r1 = r4.b
            if (r1 != 0) goto Lf
            return
        Lf:
            int r0 = r5.hashCode()
            r2 = 0
            switch(r0) {
                case 49: goto L1d;
                case 50: goto L39;
                case 51: goto L55;
                default: goto L17;
            }
        L17:
            r0 = 8
            r4.setVisibility(r0)
            return
        L1d:
            java.lang.String r0 = "1"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r4.setVisibility(r2)
            r0 = 2131246102(0x7f083c16, float:1.81087E38)
            r3.setImageResource(r0)
            r0 = 2131838733(0x7f11470d, float:1.9310698E38)
            r1.setText(r0)
            java.lang.String r3 = "quick_reply"
            java.lang.String r2 = "https://api.amemv.com/insights/elite/quick_reply_page/management?hide_nav_bar=1&font_scale=1.0&from=im"
            goto L70
        L39:
            java.lang.String r0 = "2"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r4.setVisibility(r2)
            r0 = 2131245955(0x7f083b83, float:1.81084E38)
            r3.setImageResource(r0)
            r0 = 2131837833(0x7f114389, float:1.9308872E38)
            r1.setText(r0)
            java.lang.String r3 = "keyword_reply"
            java.lang.String r2 = "aweme://lynxview?dynamic=3&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fmp_lynx_message_manager_page%2FkeywordList.js&channel=mp_lynx_message_manager_page&bundle=keywordList.js&hide_nav_bar=1&hasNoAuth=0&from=im"
            goto L70
        L55:
            java.lang.String r0 = "3"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r4.setVisibility(r2)
            r0 = 2131246238(0x7f083c9e, float:1.8108975E38)
            r3.setImageResource(r0)
            r0 = 2131839763(0x7f114b13, float:1.9312787E38)
            r1.setText(r0)
            java.lang.String r3 = "smart_assistant"
            java.lang.String r2 = "https://leads.oceanengine.com/mobile/smart-assistant/index.html?should_full_screen=1&hide_nav_bar=1&from=im"
        L70:
            android.view.View r1 = r4.getParentView()
            if (r1 == 0) goto L7e
            X.0FT0 r0 = new X.0FT0
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MXX.LIZJ(java.lang.String, X.0MkZ):void");
    }
}
