package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055140dSH extends AbstractC1055280dSV<Object> implements InterfaceC1055740dTF {
    public View f;

    public final boolean LJIIIZ() {
        if (!C1047100dFJ.LJII(this.c.LJIIJJI()) && !C1047100dFJ.LIZJ(this.c.LJIIJJI())) {
            return false;
        }
        return true;
    }

    public final void LJIIJ() {
        CommentRoot<?> commentRootLJIIJJI;
        if (LJIIIZ() || (((commentRootLJIIJJI = this.c.LJIIJJI()) != null && !C1042140d7J.LIZ(commentRootLJIIJJI)) || this.c.LJIIIIZZ().isEmojiDisabled())) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    @Override // X.InterfaceC1055740dTF
    public final boolean m3() {
        CommentRoot<?> commentRootLJIIJJI;
        if (LJIIIZ() || (((commentRootLJIIJJI = this.c.LJIIJJI()) != null && !C1042140d7J.LIZ(commentRootLJIIJJI)) || this.c.LJIIIIZZ().isEmojiDisabled())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1055740dTF
    public final void zg1() {
        CharSequence charSequenceCS;
        CommentColorMode commentColorModeYk1;
        InterfaceC1055120dSF interfaceC1055120dSF = this.c.B;
        int iIntValue = 0;
        if (interfaceC1055120dSF != null && interfaceC1055120dSF.Lk0(this.f)) {
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LIZ = "click_emoji_icon";
            C1055220dSP c1055220dSP = new C1055220dSP();
            C1055130dSG c1055130dSG = this.c;
            c1055220dSP.LIZ = c1055130dSG.f;
            Integer numLJFF = c1055130dSG.LJFF();
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            }
            c1055220dSP.LIZIZ = iIntValue;
            InterfaceC1055630dT4 interfaceC1055630dT4 = this.c.A;
            Boolean boolValueOf = null;
            if (interfaceC1055630dT4 != null) {
                charSequenceCS = interfaceC1055630dT4.CS();
            } else {
                charSequenceCS = null;
            }
            c1055220dSP.LIZJ = charSequenceCS;
            c1055220dSP.LJ = true;
            c1055220dSP.LJIIIZ = this.c.LJIIIIZZ();
            CommentMobParameters commentMobParameters = new CommentMobParameters(c1053310dPK);
            commentMobParameters.setCommentTrackNode(this.c);
            c1055220dSP.LJIIIIZZ = commentMobParameters;
            C1055130dSG c1055130dSG2 = this.c;
            if (!c1055130dSG2.f) {
                if (Intrinsics.areEqual(c1055130dSG2.getEventType(), "comment_board")) {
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
            C1041840d6p.LIZ(new C1041850d6q("input_emoji_tap", C0O3W.LIZIZ(this.c.e), this.c.LJIIJJI(), null, false, 120), this.c);
        }
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.AbstractC1055280dSV
    public final void LJI(boolean z) {
        LJIIJ();
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        this.f = viewLIZ;
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1613));
        }
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055140dSH(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1055740dTF.class, this);
        managerContext.y = this;
    }
}
