package X;

import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SI {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZLLL(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r8.getMParams()
            X.19SL r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r5 = r0.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment.LIZ
            java.lang.String r1 = X.C19RT.LJ(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r8)
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment.LIZJ(r0, r1)
            r6 = 1
            r3 = 0
            if (r0 != 0) goto L52
            boolean r0 = X.C19SK.LIZ
            java.lang.String r1 = X.C19RT.LJ(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r8)
            boolean r0 = X.C19SK.LIZ(r0, r1)
            if (r0 != 0) goto L52
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ
            java.lang.String r1 = X.C19RT.LJ(r8)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r8)
            boolean r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ(r0, r1)
            if (r0 != 0) goto L52
            r1 = 0
        L40:
            r7 = 0
            if (r5 == 0) goto L4f
            java.lang.CharSequence r0 = r5.getText()
            if (r0 == 0) goto L4f
            int r0 = r0.length()
            if (r0 != 0) goto L54
        L4f:
            if (r1 == 0) goto L54
            return r3
        L52:
            r1 = 1
            goto L40
        L54:
            if (r5 == 0) goto L62
            int r2 = r5.getWidth()
            if (r2 != 0) goto Lab
            int r2 = r5.getMeasuredWidth()
            if (r2 != 0) goto Lab
        L62:
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r8.getMParams()
            X.19SL r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout r1 = r0.LJFF
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r8.getMParams()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = r0.LIZJ
            if (r1 == 0) goto Lae
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Lac
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r4 = androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(r1)
        L80:
            if (r2 == 0) goto Lc1
            int r0 = X.C819030Vxq.LIZJ(r2, r7)
        L86:
            int r4 = r4 + r0
            if (r5 == 0) goto L8f
            android.content.Context r0 = r5.getContext()
            if (r0 != 0) goto L95
        L8f:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
        L95:
            int r2 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth2(r0)
            int r2 = r2 - r4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "safeDescViewWidth, but both width & measureWidth are 0, safeWidth "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            X.C1241470iIo.LIZIZ(r8, r0, r3)
        Lab:
            return r2
        Lac:
            r4 = 0
            goto L80
        Lae:
            r0 = 94
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r4 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        Lc1:
            r0 = 9
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19SI.LIZLLL(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):int");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19S6] */
    public static final C19S6 LIZJ(C19SN c19sn, C19SN other) {
        Intrinsics.checkNotNullParameter(c19sn, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new C19SN(c19sn.LIZ | other.LIZ) { // from class: X.19S6
        };
    }

    public static final Layout LIZIZ(MensaContext mensaContext, CharSequence charSequence, TextView textView) {
        CharSequence charSequence2 = charSequence;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        int iLIZLLL = LIZLLL(mensaContext);
        if (Build.VERSION.SDK_INT >= 28) {
            DynamicLayout.Builder justificationMode = DynamicLayout.Builder.obtain(charSequence2, textView.getPaint(), iLIZLLL).setBreakStrategy(textView.getBreakStrategy()).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setUseLineSpacingFromFallbacks(true).setJustificationMode(textView.getJustificationMode());
            Intrinsics.checkNotNullExpressionValue(justificationMode, "setJustificationMode(...)");
            DynamicLayout dynamicLayoutBuild = justificationMode.build();
            Intrinsics.checkNotNull(dynamicLayoutBuild);
            return dynamicLayoutBuild;
        }
        return new DynamicLayout(charSequence2, textView.getPaint(), iLIZLLL, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier(), textView.getIncludeFontPadding());
    }

    public static final Layout LIZ(MensaContext mensaContext, String victim, TextView offender, CharSequence charSequence) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        Intrinsics.checkNotNullParameter(victim, "victim");
        Intrinsics.checkNotNullParameter(offender, "offender");
        while (true) {
            try {
                objCreateFailure = LIZIZ(mensaContext, charSequence, offender);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.ext.men22", "getelay", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Layout layout = (Layout) objCreateFailure;
            if (layout == null) {
                charSequence = "";
            } else {
                return layout;
            }
        }
    }

    public static final Layout LJ(MensaContext mensaContext, String victim, ScrollMentionTextView offender, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(mensaContext, "<this>");
        Intrinsics.checkNotNullParameter(victim, "victim");
        Intrinsics.checkNotNullParameter(offender, "offender");
        Layout layout = offender.getLayout();
        if (layout != null) {
            return layout;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safeDescLayout ");
        sb.append(victim);
        sb.append(" be a real victim！");
        C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb), false);
        if (charSequence == null) {
            charSequence = offender.getText();
        }
        return LIZ(mensaContext, victim, offender, charSequence);
    }
}
