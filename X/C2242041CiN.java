package X;

import Y.AObjectS183S0100000_48;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticePageHeaderTitleVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242041CiN extends BaseNoticePresenter<NoticePageHeaderTitleVM> {
    public ViewGroup c;
    public DuxTextView d;
    public DuxImageView e;
    public View f;
    public final NoticeFilterPopUIManager g;

    public C2242041CiN() {
        super(NoticePageHeaderTitleVM.class);
        this.g = new NoticeFilterPopUIManager();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS183S0100000_48(this, 98));
    }

    public final void X(boolean z) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        if (z) {
            f = 180.0f;
        } else {
            f = 0.0f;
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null && (viewPropertyAnimatorAnimate = duxImageView.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null) {
            duration.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        this.c = (ViewGroup) getQuery().find(R.id.pnd).viewNullable();
        this.d = (DuxTextView) getQuery().find(R.id._2s2_res_0x7f0abb0a).viewNullable();
        this.e = (DuxImageView) getQuery().find(R.id.m_j_res_0x7f0a5967).viewNullable();
        View viewViewNullable = getQuery().find(R.id.scb).viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.setBackground(SkinResourceManager.INSTANCE.getDotBackground(viewViewNullable.getContext(), R.drawable.__res_0x7f080913));
        } else {
            viewViewNullable = null;
        }
        this.f = viewViewNullable;
        this.g.LIZIZ(getQContext(), new InterfaceC2241951CiE() { // from class: X.1CiM
            @Override // X.InterfaceC2241951CiE
            public final void onDismiss() {
                this.LIZ.X(false);
            }

            @Override // X.InterfaceC2241951CiE
            public final void LIZ(C1365050lW8 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.X(true);
                this.LIZ.T().fl1(event);
            }

            @Override // X.InterfaceC2241951CiE
            public final void LIZIZ(String title, C1364990lW2 event) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(event, "event");
                DuxTextView duxTextView = this.LIZ.d;
                if (duxTextView != null) {
                    duxTextView.setText(title);
                }
            }
        });
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            C19448610wD.LJ(this.f, 7, 7);
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LIZLLL(this.d, 17);
            } else {
                C19448610wD.LIZJ(this.d, 17);
            }
            C19448610wD.LJ(this.e, 10, 10);
        }
    }
}
