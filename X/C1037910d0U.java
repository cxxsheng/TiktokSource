package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.scrolltofirst.ScrollToFirstViewModel;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037910d0U extends UIModule<C1037920d0V, ScrollToFirstViewModel> {
    public final C1047690dGG e;
    public ViewStub f;
    public ViewGroup g;
    public boolean h;

    public final void LJJIIJZLJL() {
        ViewGroup viewGroup;
        NotLoginParam notLoginParam;
        C1047690dGG c1047690dGG = this.e;
        VideoCommentPageParam videoCommentPageParam = c1047690dGG.h;
        Fragment fragment = c1047690dGG.e;
        if ((videoCommentPageParam == null || (notLoginParam = videoCommentPageParam.getNotLoginParam()) == null || !notLoginParam.isShowLoginGuide() || !(fragment instanceof CommentListFragment)) && (viewGroup = this.g) != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ecg);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0d0X
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1047950dGg c1047950dGg = (C1047950dGg) event;
                    if (C1037970d0a.LIZ(c1047950dGg.LIZ) && c1047950dGg.LIZIZ) {
                        this.LIZ.h = false;
                        return;
                    }
                    return;
                }
                if (event instanceof C0URA) {
                    this.LIZ.LJJIIJ(((C0URA) event).LIZ);
                    return;
                }
                if (!(event instanceof C0URB)) {
                    return;
                }
                int i = ((C0URB) event).LIZ;
                if (i == 0) {
                    this.LIZ.LJJIIJZLJL();
                    return;
                }
                ViewGroup viewGroup = this.LIZ.g;
                if (viewGroup == null) {
                    return;
                }
                viewGroup.setVisibility(i);
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        int iIntValue;
        C1037920d0V s = (C1037920d0V) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        int i = s.LIZ;
        if (i > 0) {
            LJJIIJ(i);
        }
        C1063160dfD<Integer> c1063160dfD = s.LIZIZ;
        if (c1063160dfD != null) {
            Integer num = c1063160dfD.LIZ;
            if (num != null && num.intValue() == 0) {
                LJJIIJZLJL();
                return;
            }
            ViewGroup viewGroup = this.g;
            if (viewGroup == null) {
                return;
            }
            Integer num2 = s.LIZIZ.LIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 8;
            }
            viewGroup.setVisibility(iIntValue);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(int r5) {
        /*
            r4 = this;
            X.0dGG r0 = r4.e
            androidx.fragment.app.Fragment r3 = r0.e
            if (r3 != 0) goto L7
            return
        L7:
            java.lang.Class<X.0cy6> r0 = X.InterfaceC1036430cy6.class
            X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r3)
            X.0cy6 r0 = (X.InterfaceC1036430cy6) r0
            r2 = 0
            if (r0 == 0) goto L72
            int r0 = r0.getContainerHeight()
        L16:
            if (r5 < r0) goto L6e
            android.view.ViewGroup r0 = r4.g
            if (r0 != 0) goto L2f
            android.view.ViewStub r0 = r4.f
            if (r0 == 0) goto L2f
            android.view.View r1 = r0.inflate()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r4.g = r1
            r4.h = r2
        L2f:
            android.view.ViewGroup r0 = r4.g
            if (r0 == 0) goto L6e
            boolean r0 = r4.h
            if (r0 != 0) goto L6e
            r4.LJJIIJZLJL()
            android.view.ViewGroup r2 = r4.g
            if (r2 == 0) goto L47
            Y.ACListenerS15S0101000_24 r1 = new Y.ACListenerS15S0101000_24
            r0 = 2
            r1.<init>(r4, r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L47:
            java.lang.Class<X.0dHG> r0 = X.InterfaceC1048310dHG.class
            X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r3)
            X.0dHG r0 = (X.InterfaceC1048310dHG) r0
            r3 = 0
            if (r0 == 0) goto L6f
            androidx.recyclerview.widget.RecyclerView r2 = r0.LJIJI()
            if (r2 == 0) goto L70
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r2.getLayoutManager()
        L5c:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L63
            r3 = r1
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
        L63:
            if (r2 == 0) goto L6e
            Y.ASListenerS8S0200000_24 r1 = new Y.ASListenerS8S0200000_24
            r0 = 2
            r1.<init>(r3, r4, r0)
            r2.addOnScrollListener(r1)
        L6e:
            return
        L6f:
            r2 = r3
        L70:
            r1 = r3
            goto L5c
        L72:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1037910d0U.LJJIIJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037910d0U(C1047690dGG cmtContext, ScrollToFirstViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
    }
}
