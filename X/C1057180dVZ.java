package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.widget.easteregg.CommentLynxEasterEggViewDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dVZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057180dVZ extends C1038650d1g<C961840b1n, C1057200dVb> {
    public final C1057070dVO e;
    public final List<InterfaceC1057460dW1> f;
    public ViewGroup g;

    public final void LJJIIJ(final boolean z) {
        final ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable(viewGroup, z) { // from class: X.0dVd
                public CallbackRunnable _d_p;
                public final /* synthetic */ ViewGroup b;

                @Override // java.lang.Runnable
                public final void run() {
                    C1057180dVZ c1057180dVZ = this.a;
                    int width = this.b.getWidth();
                    int height = this.b.getHeight();
                    Iterator it = ((ArrayList) c1057180dVZ.f).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1057460dW1) it.next()).LIZIZ(width, height);
                    }
                }
            }, 1000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0dVJ] */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Fragment commentListFragment;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ixe);
        ?? r3 = new InterfaceC1065840djX() { // from class: X.0dVJ
            @Override // X.InterfaceC1065840djX
            public final VideoCommentPageParam LIZ() {
                return this.LIZ.e.LIZIZ;
            }

            @Override // X.InterfaceC1065840djX
            public final boolean isShowing() {
                FragmentActivity fragmentActivity;
                C1045850dDI c1045850dDILIZIZ;
                C1057270dVi c1057270dVi = InterfaceC1057080dVP.LIZ;
                C1058840dYF c1058840dYF = this.LIZ.e.LIZLLL;
                c1057270dVi.getClass();
                InterfaceC1057080dVP interfaceC1057080dVPLIZ = C1057270dVi.LIZ(c1058840dYF);
                if (interfaceC1057080dVPLIZ != null && interfaceC1057080dVPLIZ.isShowing()) {
                    Context context = this.LIZ.e.LIZLLL.getContext();
                    if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity)) == null || !c1045850dDILIZIZ.f) {
                        return true;
                    }
                }
                return false;
            }
        };
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null) {
            CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate = new CommentLynxEasterEggViewDelegate((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bhh), fragmentActivity);
            ((ArrayList) this.f).add(commentLynxEasterEggViewDelegate);
            commentLynxEasterEggViewDelegate.LJFF(r3);
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dVY
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof AbstractC1058070dX0) {
                    C1057180dVZ c1057180dVZ = this.LIZ;
                    c1057180dVZ.getClass();
                    if (Intrinsics.areEqual(event, C1057440dVz.LIZ)) {
                        Iterator it = ((ArrayList) c1057180dVZ.f).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1057460dW1) it.next()).onHide();
                        }
                        return;
                    } else {
                        if (Intrinsics.areEqual(event, C1057430dVy.LIZ)) {
                            Iterator it2 = ((ArrayList) c1057180dVZ.f).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC1057460dW1) it2.next()).onRelease();
                            }
                            return;
                        }
                        return;
                    }
                }
                if (event instanceof AbstractC1056970dVE) {
                    C1057180dVZ c1057180dVZ2 = this.LIZ;
                    c1057180dVZ2.getClass();
                    if (Intrinsics.areEqual(event, C1056880dV5.LIZ)) {
                        c1057180dVZ2.LJJIIJ(false);
                        return;
                    }
                    if (Intrinsics.areEqual(event, C1056910dV8.LIZ)) {
                        c1057180dVZ2.LJJIIJ(true);
                        return;
                    }
                    if (event instanceof C1056830dV0) {
                        c1057180dVZ2.LJJIIJ(true);
                    } else {
                        if (!Intrinsics.areEqual(event, C1056900dV7.LIZ)) {
                            return;
                        }
                        Iterator it3 = ((ArrayList) c1057180dVZ2.f).iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC1057460dW1) it3.next()).onHide();
                        }
                    }
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = this.e.LIZLLL;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
        if (interfaceC1048380dHNLIZ != null) {
            commentListFragment = interfaceC1048380dHNLIZ.getCommentListFragment();
        } else {
            commentListFragment = null;
        }
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            InterfaceC1057460dW1 interfaceC1057460dW1 = (InterfaceC1057460dW1) it.next();
            if (interfaceC1057460dW1 instanceof CommentLynxEasterEggViewDelegate) {
                ((CommentLynxEasterEggViewDelegate) interfaceC1057460dW1).j = commentListFragment;
            }
        }
        LJJIIJ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057180dVZ(C1057070dVO cmtContext, C1057200dVb viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.f = new ArrayList();
    }
}
