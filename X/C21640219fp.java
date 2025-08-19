package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21640219fp {
    public static final void LIZJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public static final void LIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (str == null) {
            return;
        }
        try {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.uti.anc29", "seancbacgrocol", "java/lang/Exception", ProfileManager.VERSION);
            C21641219fz.LIZJ("setAnchorTextStyle setAnchorBackGroundColor", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.dux.text.DuxTextView r4, com.ss.ugc.aweme.AnchorPreSeparator r5, com.ss.ugc.aweme.AnchorPreSeparator r6, java.lang.Float r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "defaultPreSeparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r1 = 0
            r2 = 0
            if (r5 == 0) goto L6e
            int r0 = r5.type
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r3.intValue()
            if (r0 <= 0) goto L6e
            int r3 = r3.intValue()
        L1e:
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType.Default
            int r0 = r0.getValue()
            if (r3 == r0) goto L30
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType.Vertical
            int r0 = r0.getValue()
            if (r3 != r0) goto L4c
            java.lang.String r2 = "|"
        L30:
            boolean r0 = com.ss.android.ugc.aweme.commercialize.track.AutoTrackerHostTrackServiceKt.isNotEmptyStr(r2)
            if (r0 == 0) goto L46
            r4.setText(r2)
            r4.setVisibility(r1)
        L3c:
            if (r7 == 0) goto L45
            float r0 = r7.floatValue()
            r4.setTextSize(r1, r0)
        L45:
            return
        L46:
            r0 = 8
            r4.setVisibility(r0)
            goto L3c
        L4c:
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType.Dots
            int r0 = r0.getValue()
            if (r3 != r0) goto L57
            java.lang.String r2 = "·"
            goto L30
        L57:
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType.Custom
            int r0 = r0.getValue()
            if (r3 != r0) goto L68
            if (r5 == 0) goto L65
            java.lang.String r2 = r5.differentialChar
            if (r2 != 0) goto L30
        L65:
            java.lang.String r2 = r6.differentialChar
            goto L30
        L68:
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorPreSeparatorType.NoPreSeparator
            r0.getValue()
            goto L30
        L6e:
            int r3 = r6.type
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21640219fp.LIZIZ(com.bytedance.dux.text.DuxTextView, com.ss.ugc.aweme.AnchorPreSeparator, com.ss.ugc.aweme.AnchorPreSeparator, java.lang.Float):void");
    }
}
