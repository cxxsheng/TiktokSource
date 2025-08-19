package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.log.ReportType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038800d1v extends AbstractC1038640d1f<C1038870d22, C1038840d1z> implements InterfaceC1038860d21 {
    public final C1047690dGG g;
    public FrameLayout h;
    public AbstractC1038810d1w i;

    public final void LJJIJ() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        AbstractC1038810d1w abstractC1038810d1w = this.i;
        if (abstractC1038810d1w != null) {
            abstractC1038810d1w.LJII();
        }
        this.i = null;
    }

    @Override // X.InterfaceC1038860d21
    public final <T extends AbstractC1038810d1w> void HR0(Class<T> itemClz) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(itemClz, "itemClz");
        AbstractC1038810d1w abstractC1038810d1w = this.i;
        if (abstractC1038810d1w != null) {
            cls = abstractC1038810d1w.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls, itemClz)) {
            LJJIJ();
        }
    }

    @Override // X.AbstractC1038640d1f
    public final void LJJIIJZLJL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lws);
        this.h = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackground(null);
        }
        LJJIJ();
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0d1x
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1038800d1v c1038800d1v = this.LIZ;
                    if (((C1047950dGg) event).LIZIZ) {
                        c1038800d1v.LJJIJ();
                        FrameLayout frameLayout3 = c1038800d1v.h;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    c1038800d1v.getClass();
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    public final void LJJIIZI(AbstractC1038810d1w abstractC1038810d1w) {
        View view;
        ViewGroup viewGroupLIZLLL = abstractC1038810d1w.LIZLLL();
        if (viewGroupLIZLLL == null) {
            return;
        }
        if (LJJIIJ() && !this.e && (view = this.d) != null) {
            this.e = true;
            LJJIIJZLJL(view);
        }
        abstractC1038810d1w.LIZ(this.g, viewGroupLIZLLL);
        CommentColorMode commentColorMode = this.g.g;
        if (C1041280d5v.LJFF(commentColorMode)) {
            abstractC1038810d1w.LJI();
        } else if (C1041280d5v.LIZLLL(commentColorMode)) {
            abstractC1038810d1w.LJ();
        } else if (C1041280d5v.LJ(commentColorMode)) {
            abstractC1038810d1w.LJFF();
        }
        this.i = abstractC1038810d1w;
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            frameLayout2.addView(viewGroupLIZLLL);
        }
    }

    @Override // X.InterfaceC1038860d21
    public final void SQ0(AbstractC1038810d1w item) {
        NotLoginParam notLoginParam;
        Intrinsics.checkNotNullParameter(item, "item");
        C1047690dGG c1047690dGG = this.g;
        VideoCommentPageParam videoCommentPageParam = c1047690dGG.h;
        Fragment fragment = c1047690dGG.e;
        int iLIZJ = 0;
        if (videoCommentPageParam != null && (notLoginParam = videoCommentPageParam.getNotLoginParam()) != null && notLoginParam.isShowLoginGuide() && (fragment instanceof CommentListFragment)) {
            C1052960dOl.LJI("dismiss InputBarHeader when show login guide button");
            return;
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout != null && frameLayout.getChildCount() == 0) {
            if (item.LIZIZ()) {
                LJJIIZI(item);
                return;
            }
            return;
        }
        int iLIZJ2 = item.LIZJ();
        AbstractC1038810d1w abstractC1038810d1w = this.i;
        if (abstractC1038810d1w != null) {
            iLIZJ = abstractC1038810d1w.LIZJ();
        }
        if (iLIZJ2 > iLIZJ && item.LIZIZ()) {
            LJJIJ();
            LJJIIZI(item);
        } else {
            C1064340dh7.LIZIZ.LIZIZ("comment_log_header_tips", new C1046610dEW("current high priority item is showing", ""), ReportType.NORMAL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1038800d1v(C1047690dGG cmtContext, C1038840d1z viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.g = cmtContext;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1038860d21.class, this, fragment);
        }
    }
}
