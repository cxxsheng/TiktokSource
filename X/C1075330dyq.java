package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075330dyq extends AbstractC1075310dyo {
    public View LIZIZ;
    public InterfaceC1658360t9D LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1075330dyq(InterfaceC1072640duV tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.InterfaceC1318950kJm
    public final void LIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b6e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b6f);
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS61S0100000_24(this, 120));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    @Override // X.InterfaceC1318950kJm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update(int r7) {
        /*
            r6 = this;
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt.LIZ()
            if (r0 == 0) goto Ld
            r0 = 2
            if (r7 == r0) goto Lc
            r0 = 3
            if (r7 != r0) goto Ld
        Lc:
            return
        Ld:
            X.0duV r0 = r6.LIZ
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getCurrentAweme()
            if (r4 == 0) goto Lbc
            X.0duV r0 = r6.LIZ
            if (r0 == 0) goto Lbc
            androidx.fragment.app.FragmentActivity r5 = r0.getActivityP()
            if (r5 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            r3 = 0
            if (r0 == 0) goto L61
            int r1 = r0.getAdSourceType()
            r0 = 1
            if (r1 != r0) goto L61
        L2f:
            r2 = 8
            if (r0 == 0) goto L39
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJI(r4)
            if (r0 == 0) goto Lb5
        L39:
            int r1 = r4.getAwemeType()
            r0 = 135(0x87, float:1.89E-43)
            if (r1 == r0) goto Lb5
            boolean r0 = r4.isLive()
            if (r0 != 0) goto Lb5
            boolean r0 = X.C21629519e6.LJJJJJ(r4)
            if (r0 != 0) goto Lb5
            boolean r0 = X.C21629519e6.LJJIJIIJIL(r4)
            if (r0 != 0) goto Lb5
            boolean r0 = X.C1693090u3E.LJII(r4)
            if (r0 == 0) goto L63
            android.view.View r0 = r6.LIZIZ
            if (r0 == 0) goto L60
            r0.setVisibility(r2)
        L60:
            return
        L61:
            r0 = 0
            goto L2f
        L63:
            boolean r0 = r4.isSeriesAweme()
            if (r0 != 0) goto L6f
            boolean r0 = r4.isMixAweme()
            if (r0 == 0) goto L83
        L6f:
            com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider r0 = com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider.INSTANCE
            com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService r0 = r0.getPlayletHelper()
            boolean r0 = r0.LJIIZILJ(r4)
            if (r0 != 0) goto L83
            android.view.View r0 = r6.LIZIZ
            if (r0 == 0) goto L82
            r0.setVisibility(r2)
        L82:
            return
        L83:
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r0 = X.C21600419Yp.LIZJ(r5)
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurFeedViewHolder()
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.getFeedVM()
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r0 = r0.U5
            if (r0 == 0) goto Lad
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lad
            android.view.View r0 = r6.LIZIZ
            if (r0 == 0) goto Lac
            r0.setVisibility(r2)
        Lac:
            return
        Lad:
            android.view.View r0 = r6.LIZIZ
            if (r0 == 0) goto Lb4
            r0.setVisibility(r3)
        Lb4:
            return
        Lb5:
            android.view.View r0 = r6.LIZIZ
            if (r0 == 0) goto Lbc
            r0.setVisibility(r2)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075330dyq.update(int):void");
    }
}
