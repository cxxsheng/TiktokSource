package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0yMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859060yMv {
    public final ImageView LIZ;
    public final ViewStub LIZIZ;
    public final ViewStub LIZJ;
    public DmtTextView LIZLLL;
    public DmtTextView LJ;

    public static ChatSession.VerifyType LIZIZ(IMUser iMUser) {
        if (iMUser != null) {
            if (TextUtils.isEmpty(iMUser.getEnterpriseVerifyReason()) && iMUser.getVerificationType() == 2) {
                return ChatSession.VerifyType.MUSICIAN;
            }
            if (!TextUtils.isEmpty(iMUser.getEnterpriseVerifyReason())) {
                return ChatSession.VerifyType.ENTERPRISE;
            }
            if (!TextUtils.isEmpty(iMUser.getCustomVerify()) || !TextUtils.isEmpty(iMUser.getWeiboVerify())) {
                return ChatSession.VerifyType.OTHER;
            }
        }
        return ChatSession.VerifyType.NONE;
    }

    public final void LIZ(final AbstractC1859050yMu abstractC1859050yMu) {
        ViewStub viewStub;
        ViewStub viewStub2;
        this.LIZ.setVisibility(8);
        if (this.LJ != null) {
            abstractC1859050yMu.LJJIJL().getClass();
            this.LJ.setVisibility(8);
        }
        DmtTextView dmtTextView = this.LIZLLL;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(abstractC1859050yMu.LJJIJL().LIZLLL())) {
            if (this.LIZLLL == null && (viewStub2 = this.LIZIZ) != null && viewStub2.getParent() != null) {
                View viewInflate = this.LIZIZ.inflate();
                if (viewInflate instanceof DmtTextView) {
                    this.LIZLLL = (DmtTextView) viewInflate;
                }
            }
            DmtTextView dmtTextView2 = this.LIZLLL;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
                this.LIZLLL.setText(abstractC1859050yMu.LJJIJL().LIZLLL());
                return;
            }
            return;
        }
        if (abstractC1859050yMu.LJIIJJI() != 1) {
            if (!(abstractC1859050yMu instanceof ChatSession)) {
                return;
            }
            if (!((ChatSession) abstractC1859050yMu).LJL()) {
                ChatSession chatSession = (ChatSession) abstractC1859050yMu;
                if (chatSession.LJJZZIII() <= 0) {
                    return;
                }
                chatSession.LJJZ(new InterfaceC1754890veu() { // from class: X.0yN2
                    @Override // X.InterfaceC1754890veu
                    public final void LIZ(IMUser iMUser) {
                        C1859060yMv c1859060yMv = this.LIZ;
                        AbstractC1859050yMu abstractC1859050yMu2 = abstractC1859050yMu;
                        c1859060yMv.getClass();
                        ChatSession.VerifyType verifyTypeLIZIZ = C1859060yMv.LIZIZ(iMUser);
                        ((ChatSession) abstractC1859050yMu2).LJLJLLL(verifyTypeLIZIZ);
                        C1859060yMv.LIZJ(c1859060yMv.LIZ, verifyTypeLIZIZ);
                    }
                });
                return;
            }
        }
        if (this.LJ == null && (viewStub = this.LIZJ) != null && viewStub.getParent() != null) {
            View viewInflate2 = this.LIZJ.inflate();
            if (viewInflate2 instanceof DmtTextView) {
                this.LJ = (DmtTextView) viewInflate2;
            }
        }
        if (this.LJ == null) {
            return;
        }
        abstractC1859050yMu.LJJIJL().getClass();
        this.LJ.setVisibility(0);
    }

    public static void LIZJ(ImageView imageView, ChatSession.VerifyType verifyType) {
        imageView.setVisibility(0);
        int i = C1859090yMy.LIZ[verifyType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    imageView.setVisibility(4);
                } else {
                    imageView.setImageResource(R.drawable.im_ic_verifiy);
                }
            } else {
                imageView.setImageResource(R.drawable.im_icon_profile_enterprise);
            }
        } else {
            imageView.setImageResource(R.drawable.im_icon_personal_original_music);
        }
        if (verifyType == ChatSession.VerifyType.ENTERPRISE || verifyType == ChatSession.VerifyType.OTHER) {
            imageView.setVisibility(4);
        }
        if (verifyType == ChatSession.VerifyType.MUSICIAN) {
            imageView.setVisibility(4);
        }
    }

    public C1859060yMv(ImageView imageView, ViewStub viewStub, ViewStub viewStub2) {
        this.LIZ = imageView;
        this.LIZIZ = viewStub;
        this.LIZJ = viewStub2;
    }
}
