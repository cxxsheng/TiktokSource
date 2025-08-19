package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055160dSJ extends AbstractC1055280dSV<Object> implements InterfaceC1051110dLm {
    public View f;

    @Override // X.InterfaceC1051110dLm
    public final void mn0() {
        LJIIL(this.f);
    }

    public final boolean LJIIIZ() {
        Aweme awemeLIZIZ;
        AwemeControl awemeControl;
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        boolean z = false;
        if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && (awemeControl = awemeLIZIZ.getAwemeControl()) != null && !awemeControl.canComment()) {
            z = true;
        }
        return !z;
    }

    public final boolean LJIIJ() {
        if (!C1047100dFJ.LJII(this.c.LJIIJJI()) && !C1047100dFJ.LIZJ(this.c.LJIIJJI())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1051110dLm
    public final boolean Y9() {
        if (!LJIIJ() && LJIIIZ() && !this.c.LJIIIIZZ().isAtDisabled()) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL() {
        if (!LJIIJ() && LJIIIZ() && !this.c.LJIIIIZZ().isAtDisabled()) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.AbstractC1055280dSV
    public final void LJI(boolean z) {
        LJIILIIL();
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1611));
        }
        this.f = viewLIZ;
        LJIILIIL();
    }

    public final void LJIIL(View view) {
        int iIntValue;
        CharSequence charSequenceCS;
        CommentColorMode commentColorModeYk1;
        if (view == null) {
            return;
        }
        InterfaceC1055120dSF interfaceC1055120dSF = this.c.B;
        int iIntValue2 = 0;
        if (interfaceC1055120dSF != null && interfaceC1055120dSF.Qo0(view)) {
            this.c.f2862m = true;
            C1055220dSP c1055220dSP = new C1055220dSP();
            c1055220dSP.LIZ = this.c.f;
            Integer num = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            c1055220dSP.LJFF = iIntValue;
            InterfaceC1055630dT4 interfaceC1055630dT4 = this.c.A;
            Boolean boolValueOf = null;
            if (interfaceC1055630dT4 != null) {
                charSequenceCS = interfaceC1055630dT4.CS();
            } else {
                charSequenceCS = null;
            }
            c1055220dSP.LIZJ = charSequenceCS;
            c1055220dSP.LJIIL = "button";
            Integer numLJFF = this.c.LJFF();
            if (numLJFF != null) {
                iIntValue2 = numLJFF.intValue();
            }
            c1055220dSP.LIZIZ = iIntValue2;
            c1055220dSP.LJIIIZ = this.c.LJIIIIZZ();
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LIZ = "click_at_icon";
            CommentMobParameters commentMobParameters = new CommentMobParameters(c1053310dPK);
            commentMobParameters.setCommentTrackNode(this.c);
            c1055220dSP.LJIIIIZZ = commentMobParameters;
            C1055130dSG c1055130dSG = this.c;
            if (!c1055130dSG.f) {
                if (Intrinsics.areEqual(c1055130dSG.getEventType(), "comment_board")) {
                    commentColorModeYk1 = C1055500dSr.LIZ();
                } else {
                    CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this.c.b);
                    if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                        commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                    }
                }
                c1055220dSP.LIZIZ(commentColorModeYk1);
            }
            InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
            if (interfaceC1055400dSh != null) {
                C1055300dSX c1055300dSXLIZ = c1055220dSP.LIZ();
                InterfaceC1055710dTC interfaceC1055710dTC = this.c.z;
                if (interfaceC1055710dTC != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1055710dTC.ad1());
                }
                c1055300dSXLIZ.LJIILIIL = boolValueOf;
                c1055300dSXLIZ.LJIILJJIL = Boolean.valueOf(C1055430dSk.LIZ(this.c));
                interfaceC1055400dSh.bI(c1055300dSXLIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055160dSJ(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1051110dLm.class, this);
        managerContext.w = this;
    }
}
