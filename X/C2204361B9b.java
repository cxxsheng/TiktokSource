package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2FailIconLazyExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204361B9b extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!((Boolean) C2FailIconLazyExp.LIZ.getValue()).booleanValue() && (viewGroup = (ViewGroup) findViewById(R.id.cv_)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d110b, viewGroup, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onBindData(r10)
            X.0ME3 r0 = r9.getPageContext()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments r0 = r0.getArguments()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig r0 = r0.LIZIZ
            X.1B9X r0 = r0.LIZIZ
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L5a
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            r5 = 0
            if (r0 == 0) goto L7d
            com.ss.ugc.aweme.FallCardStruct r0 = r10.fallCardStruct
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.FallCardCoverBgColor r0 = r0.coverBgColor
            if (r0 == 0) goto L88
            java.lang.String r8 = r0.forDark
        L29:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L7a
            java.lang.String r7 = "#0FFFFFFF"
        L31:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            java.lang.String r6 = "C2RecBaseCardBg"
            if (r0 == 0) goto L5b
            java.lang.String r0 = "color from server is empty"
            com.ss.android.agilelogger.ALog.i(r6, r0)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r7)
        L42:
            r0 = 2131367695(0x7f0a170f, float:1.835532E38)
            android.view.View r0 = r9.findViewById(r0)
            if (r0 == 0) goto L4f
            android.graphics.drawable.Drawable r5 = r0.getBackground()
        L4f:
            boolean r0 = r5 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L5a
            android.graphics.drawable.GradientDrawable r5 = (android.graphics.drawable.GradientDrawable) r5
            if (r5 == 0) goto L5a
            r5.setColor(r1)
        L5a:
            return
        L5b:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r8)     // Catch: java.lang.IllegalArgumentException -> L60
            goto L42
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.c2p.im.new8.car.ba.cov.cov18"
            java.lang.String r2 = "fil1covbascov"
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "color from server is illegal: "
            java.lang.String r0 = O.O.C(r0, r8)
            com.ss.android.agilelogger.ALog.i(r6, r0)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r7)
            goto L42
        L7a:
            java.lang.String r7 = "#0D161823"
            goto L31
        L7d:
            com.ss.ugc.aweme.FallCardStruct r0 = r10.fallCardStruct
            if (r0 == 0) goto L88
            com.ss.ugc.aweme.FallCardCoverBgColor r0 = r0.coverBgColor
            if (r0 == 0) goto L88
            java.lang.String r8 = r0.forWhite
            goto L29
        L88:
            r8 = r5
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2204361B9b.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
