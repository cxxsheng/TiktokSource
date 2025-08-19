package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0YNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877530YNw {
    public final Context LIZ;
    public final View LIZIZ;
    public final InterfaceC877540YNx LIZJ;
    public Aweme LIZLLL;
    public View LJ;

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.LIZLLL = r6
            android.view.View r0 = r5.LJ
            r3 = 8
            if (r0 == 0) goto L15
            r0.setVisibility(r3)
        L15:
            int r1 = r7.hashCode()
            r0 = -1945953902(0xffffffff8c031992, float:-1.0099568E-31)
            r2 = 0
            if (r1 == r0) goto L9c
            r0 = -930301043(0xffffffffc88cbb8d, float:-288220.4)
            if (r1 == r0) goto L88
            r0 = 878980924(0x34642f3c, float:2.1251338E-7)
            if (r1 != r0) goto Lb0
            java.lang.String r0 = "type_strong"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto Lb0
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto Lbc
            r0 = 2131385209(0x7f0a5b79, float:1.8390842E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L3c:
            r5.LJ = r0
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZLLL
            if (r0 != 0) goto L4d
            java.lang.String r0 = "mAweme"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L4d:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L57
            java.lang.String r2 = r0.getFeedbackUrl()
        L57:
            r4.element = r2
            android.view.View r1 = r5.LJ
            if (r1 == 0) goto L67
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L64
            r3 = 0
        L64:
            r1.setVisibility(r3)
        L67:
            android.view.View r0 = r5.LJ
            if (r0 == 0) goto L7a
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L7a
            X.0YNx r1 = r5.LIZJ
            if (r1 == 0) goto L7a
            java.lang.String r0 = "search_feedback_show"
            r1.LIZ(r0)
        L7a:
            android.view.View r2 = r5.LJ
            if (r2 == 0) goto L87
            Y.ACListenerS22S0300000_21 r1 = new Y.ACListenerS22S0300000_21
            r0 = 3
            r1.<init>(r5, r4, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L87:
            return
        L88:
            java.lang.String r0 = "type_new_style"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto Lb0
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto Lbc
            r0 = 2131362974(0x7f0a049e, float:1.8345744E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            goto L3c
        L9c:
            java.lang.String r0 = "type_with_ad_tag"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto Lb0
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto Lbc
            r0 = 2131399485(0x7f0a933d, float:1.8419797E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            goto L3c
        Lb0:
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto Lbc
            r0 = 2131383444(0x7f0a5494, float:1.8387262E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            goto L3c
        Lbc:
            r0 = r2
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C877530YNw.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public C877530YNw(Context context, View view, InterfaceC877540YNx interfaceC877540YNx) {
        this.LIZ = context;
        this.LIZIZ = view;
        this.LIZJ = interfaceC877540YNx;
    }
}
