package X;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;

/* renamed from: X.0XaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855400XaJ extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final DmtTextView a;
    public final DmtTextView b;
    public final CircleImageView c;
    public final FrameLayout d;
    public IMContact e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C855400XaJ(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.<init>(r7)
            r0 = 2131363997(0x7f0a089d, float:1.8347819E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.ss.android.ugc.aweme.base.ui.CircleImageView r0 = (com.ss.android.ugc.aweme.base.ui.CircleImageView) r0
            r6.c = r0
            r0 = 2131393134(0x7f0a7a6e, float:1.8406915E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            r6.a = r0
            r0 = 2131362724(0x7f0a03a4, float:1.8345237E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r2
            r6.b = r2
            r0 = 2131385511(0x7f0a5ca7, float:1.8391454E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r0 = 2131385512(0x7f0a5ca8, float:1.8391456E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r6.d = r3
            com.ss.android.ugc.aweme.im.sdk.abtest.ImColdStartFriendsOnlineNotifyExperiment r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImColdStartFriendsOnlineNotifyExperiment.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImColdStartFriendsOnlineNotifyExperiment.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.1Co9 r0 = (X.C2245621Co9) r0
            java.lang.Integer r0 = r0.LIZ()
            r5 = 1
            r1 = 0
            if (r0 == 0) goto Lc0
            int r0 = r0.intValue()
            if (r0 != r5) goto Lc0
            r0 = 2131245456(0x7f083990, float:1.8107389E38)
            r4.setImageResource(r0)
        L6f:
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r6.e
            if (r0 == 0) goto Lb8
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C855410XaK.LIZ
            X.0XaL r4 = X.C855410XaK.LIZIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C855410XaK.LIZ
            r1 = r0[r1]
            r4.getClass()
            java.lang.String r0 = "property"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r4.a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != r5) goto Lb8
            r0 = 2131835602(0x7f113ad2, float:1.9304347E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
        L96:
            r2.setText(r0)
            Y.ACListenerS45S0100000_8 r1 = new Y.ACListenerS45S0100000_8
            r0 = 62
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r7, r1)
            Y.ACListenerS45S0100000_8 r1 = new Y.ACListenerS45S0100000_8
            r0 = 63
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
            Y.ACListenerS57S0100000_20 r1 = new Y.ACListenerS57S0100000_20
            r0 = 128(0x80, float:1.794E-43)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Lb8:
            r0 = 2131825359(0x7f1112cf, float:1.9283572E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            goto L96
        Lc0:
            r0 = 2131245455(0x7f08398f, float:1.8107387E38)
            r4.setImageResource(r0)
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C855400XaJ.<init>(android.view.View):void");
    }
}
