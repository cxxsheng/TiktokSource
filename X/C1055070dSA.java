package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentKeyboardPreloadOpt2;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitCommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.experiment.CommentKeyboardFragmentPanelLeakSettings;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055070dSA extends C1038850d20 {
    public final C1057070dVO g;
    public final RunnableC1055050dS8 h;

    @Override // X.C1038850d20, X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1056900dV7) {
            ThreadUtils.LIZ(this.h);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0dS8, java.lang.Runnable] */
    public C1055070dSA(C1057070dVO cmtContext) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.g = cmtContext;
        ?? r2 = new Runnable() { // from class: X.0dS8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommentColorMode commentColorModeYk1;
                C1055070dSA c1055070dSA = this.a;
                FragmentActivity fragmentActivity = c1055070dSA.g.LIZJ;
                if (fragmentActivity != null) {
                    if (CommentKeyboardFragmentPanelLeakSettings.LIZ() && (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed())) {
                        return;
                    }
                    InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) C1056400dUJ.LIZ(InterfaceC1053180dP7.class, c1055070dSA.g.LIZLLL);
                    if (interfaceC1053180dP7 != null && !interfaceC1053180dP7.tX0() && (((Number) CommentKeyboardPreloadOpt2.LIZ.getValue()).intValue() != 1 || !c1055070dSA.g.LIZIZ.isFromPreload())) {
                        return;
                    }
                    c1055070dSA.g.LIZIZ.setFromPostCommentPreload(true);
                    C1055080dSB c1055080dSB = new C1055080dSB(KeyboardTag.COMMENT, R.id.d_s_res_0x7f0a205e, R.layout.__res_0x7f0d044d, R.id.d_r);
                    c1055080dSB.LJI = true;
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("functionConfig", new C1055270dSU().LIZ());
                    CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
                    if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                        commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                    }
                    bundle.putSerializable("colorMode", Integer.valueOf(C846410X2e.LIZ(commentColorModeYk1)));
                    c1055080dSB.LJFF = bundle;
                    C1055060dS9.LIZ(fragmentActivity, c1055080dSB, PortraitCommentKeyboardFragmentPanel.class, new ALambdaS908S0100000_24(fragmentActivity, 279));
                }
            }
        };
        this.h = r2;
        ThreadUtils.LIZJ(1000L, r2);
        C1056400dUJ.LIZLLL(InterfaceC1051210dLw.class, new InterfaceC1051210dLw() { // from class: X.0dSE
            @Override // X.InterfaceC1051210dLw
            public final void cancel() {
                ThreadUtils.LIZ(this.a.h);
            }
        }, cmtContext.LIZLLL);
    }
}
