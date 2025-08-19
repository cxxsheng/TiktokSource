package X;

import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048170dH2 extends C1038620d1d<C1048200dH5> implements InterfaceC1039000d2F {
    public final C1047690dGG g;
    public long h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final boolean fl1() {
        return C1038630d1e.LIZ;
    }

    @Override // X.InterfaceC1039000d2F
    public final String I71() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1116ad, ol1(this.h));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void ll1(Function1<? super C1048200dH5, C1048200dH5> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        super.ll1(reducer);
        Fragment fragment = this.g.e;
        if (fragment != null) {
            Intrinsics.checkNotNull(fragment);
            InterfaceC1048230dH8 interfaceC1048230dH8 = (InterfaceC1048230dH8) C1056400dUJ.LIZ(InterfaceC1048230dH8.class, fragment);
            if (interfaceC1048230dH8 != null) {
                interfaceC1048230dH8.ZX0();
            }
        }
    }

    public final CharSequence ol1(long j) {
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(j));
        if (!CommentListQualityOptExp.LIZJ() && LargeFontModeService.LIZ().inFeatureListExperimentGroups() && StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            return StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        return displayCount;
    }

    public final String ml1(long j) {
        boolean showCommentCount;
        CommentListPanelConfig commentListPanelConfig;
        CommentControlUtil commentControlUtil = CommentControlUtil.LIZ;
        C1047690dGG c1047690dGG = this.g;
        VideoCommentPageParam videoCommentPageParam = c1047690dGG.h;
        CommentRoot<?> commentRoot = c1047690dGG.d;
        commentControlUtil.getClass();
        boolean z = !CommentControlUtil.LJII(videoCommentPageParam, commentRoot);
        VideoCommentPageParam videoCommentPageParam2 = this.g.h;
        if (videoCommentPageParam2 != null && (commentListPanelConfig = videoCommentPageParam2.getCommentListPanelConfig()) != null) {
            showCommentCount = commentListPanelConfig.getShowCommentCount();
        } else {
            showCommentCount = false;
        }
        if (!showCommentCount) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1116ae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (j != 0 && !z) {
            return C0G61.LIZ(ol1(j));
        }
        String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110259);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pl1(final com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r10) {
        /*
            r9 = this;
            X.0dGG r0 = r9.g
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r6 = r0.d
            long r3 = nl1(r9, r6)
            X.0dGG r0 = r9.g
            androidx.fragment.app.FragmentActivity r0 = r0.b
            X.0dHJ r0 = X.C1041290d5w.LIZIZ(r0)
            r8 = 0
            r5 = 1
            if (r0 == 0) goto L79
            X.0dGG r0 = r9.g
            androidx.fragment.app.FragmentActivity r0 = r0.b
            X.0dHJ r0 = X.C1041290d5w.LIZIZ(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.c
            if (r0 == r5) goto L79
            if (r0 == 0) goto L79
            r7 = 0
        L26:
            X.0dGG r0 = r9.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L76
            boolean r0 = r0.isFromLogin()
            if (r0 != r5) goto L76
            r1 = 500(0x1f4, double:2.47E-321)
        L34:
            X.0dGG r0 = r9.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L3d
            r0.setFromLogin(r8)
        L3d:
            X.0dGG r0 = r9.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L4a
            boolean r0 = r0.isForceHideKeyboard()
            if (r0 != r5) goto L4a
        L49:
            return
        L4a:
            X.0dGG r0 = r9.g
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
            if (r0 == 0) goto L57
            boolean r0 = r0.isFromPreload()
            if (r0 != r5) goto L57
            return
        L57:
            if (r7 == 0) goto L49
            boolean r0 = X.C1047100dFJ.LJII(r6)
            if (r0 != 0) goto L49
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r5 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r5.<init>(r0)
            java.lang.String r0 = "CommentTitleViewModel_showKeyBoardByCmtCount2"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r5, r0)
            X.0dH4 r0 = new X.0dH4
            r0.<init>()
            r5.postDelayed(r0, r1)
            return
        L76:
            r1 = 0
            goto L34
        L79:
            r7 = 1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048170dH2.pl1(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (r2 != false) goto L34;
     */
    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(X.C08TW r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof X.C1039060d2L
            if (r0 == 0) goto L14
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 204(0xcc, float:2.86E-43)
            r1.<init>(r6, r0)
            r6.ll1(r1)
        L13:
            return
        L14:
            boolean r0 = r7 instanceof X.C1039050d2K
            if (r0 == 0) goto L25
            X.0d2K r7 = (X.C1039050d2K) r7
            kotlin.jvm.internal.ALambdaS497S0200000_24 r1 = new kotlin.jvm.internal.ALambdaS497S0200000_24
            r0 = 39
            r1.<init>(r7, r6, r0)
            r6.ll1(r1)
            return
        L25:
            boolean r0 = r7 instanceof X.C1039010d2G
            if (r0 == 0) goto L31
            X.0d2G r7 = (X.C1039010d2G) r7
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r7.LIZ
            r6.pl1(r0)
            return
        L31:
            boolean r0 = r7 instanceof X.C1057280dVj
            if (r0 == 0) goto L47
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentOptSettingsForTitleHeight.LIZJ()
            if (r0 != 0) goto L13
            r0 = 35
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r0 = kotlin.jvm.internal.AFLambdaS382S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r0 = (kotlin.jvm.internal.AFLambdaS382S0000000_24) r0
            r6.ll1(r0)
            return
        L47:
            boolean r0 = r7 instanceof X.C1047950dGg
            r5 = 0
            if (r0 == 0) goto L82
            X.0dGg r7 = (X.C1047950dGg) r7
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r4 = r7.LIZ
            boolean r3 = r7.LIZIZ
            r2 = 0
            if (r3 == 0) goto L57
            r6.i = r2
        L57:
            boolean r0 = r6.i
            r1 = 1
            if (r0 != 0) goto L6b
            if (r4 == 0) goto L62
            java.lang.String r5 = r4.getEnterCommentMethod()
        L62:
            java.lang.String r0 = "click_comment_button"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto L6b
            r2 = 1
        L6b:
            if (r3 != 0) goto L7f
            if (r2 == 0) goto L7b
        L6f:
            r6.i = r1
        L71:
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 205(0xcd, float:2.87E-43)
            r1.<init>(r6, r0)
            r6.ll1(r1)
        L7b:
            r6.pl1(r4)
            return
        L7f:
            if (r2 == 0) goto L71
            goto L6f
        L82:
            boolean r0 = r7 instanceof X.C1047940dGf
            if (r0 == 0) goto L13
            X.0dGf r7 = (X.C1047940dGf) r7
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r2 = r7.LIZ
            if (r2 == 0) goto L13
            long r0 = com.ss.android.ugc.aweme.comment.root.CommentRoot.LIZ(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L13
            long r0 = com.ss.android.ugc.aweme.comment.root.CommentRoot.LIZ(r2)
            r6.h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048170dH2.cl1(X.08TW):void");
    }

    public static long nl1(C1048170dH2 c1048170dH2, CommentRoot commentRoot) {
        c1048170dH2.getClass();
        return C1048150dH0.LIZ(commentRoot, new C1048120dGx(c1048170dH2, null), 0L, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1048170dH2(C1047690dGG cmtContext, C1048200dH5 initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1048150dH0.LIZ.LIZJ(fragment, new AObjectS162S0100000_24(this, 35));
            C1056400dUJ.LIZLLL(InterfaceC1039000d2F.class, this, fragment);
        }
    }
}
