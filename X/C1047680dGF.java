package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047680dGF extends AbstractC1055530dSu<C1047690dGG> implements InterfaceC1047440dFr {
    public final Fragment a;
    public final InterfaceC1048240dH9 b;
    public C1038930d28 c;
    public final List<AbstractC1047660dGD> d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1047440dFr
    public final C1047690dGG Nc0() {
        return (C1047690dGG) getMCmtContext();
    }

    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public final InterfaceC1061360dcJ buildCmtContext() {
        CommentColorMode colorMode;
        InterfaceC1048240dH9 interfaceC1048240dH9 = this.b;
        FragmentActivity activity = this.a.getActivity();
        Intrinsics.checkNotNull(activity);
        C1047690dGG c1047690dGG = new C1047690dGG(interfaceC1048240dH9, activity);
        Fragment fragment = this.a;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        c1047690dGG.e = fragment;
        c1047690dGG.j = 3;
        C1043750d9u commentListVM = C1037980d0b.LIZ(this.a);
        Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
        c1047690dGG.i = commentListVM;
        FragmentActivity activity2 = this.a.getActivity();
        Intrinsics.checkNotNull(activity2);
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(activity2);
        if (commentColorViewModelLIZIZ == null || (colorMode = commentColorViewModelLIZIZ.Yk1()) == null) {
            colorMode = CommentColorMode.MODE_LIGHT;
        }
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        c1047690dGG.g = colorMode;
        c1047690dGG.f = false;
        return c1047690dGG;
    }

    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1038930d28 c1038930d28 = this.c;
        if (c1038930d28 != null) {
            c1038930d28.LJIIIIZZ(view);
        }
        super.onViewCreated(view);
    }

    @Override // X.InterfaceC1047440dFr
    public final void pg0(AbstractC1047660dGD absCmtListFragmentListener) {
        Intrinsics.checkNotNullParameter(absCmtListFragmentListener, "absCmtListFragmentListener");
        ((ArrayList) this.d).add(absCmtListFragmentListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047680dGF(Fragment fragment, InterfaceC1048240dH9 pageOwner) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        this.a = fragment;
        this.b = pageOwner;
        C1056400dUJ.LIZLLL(InterfaceC1047440dFr.class, this, this.a);
        this.d = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0d28] */
    @Override // X.AbstractC1055530dSu
    public final View onCreateView(Context context, LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final C1047690dGG c1047690dGG = (C1047690dGG) getMCmtContext();
        this.c = new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG) { // from class: X.0d28
            public final C1047690dGG LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new C1038920d27(C1038870d22.LIZ);
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ArrayList arrayList = new ArrayList();
                boolean z = C1044770dBY.LIZ;
                if (C1044770dBY.LIZ) {
                    final C1047690dGG c1047690dGG2 = this.LJ;
                    arrayList.add(new AbstractC1038750d1q<C1037380czd, C1039190d2Y>(c1047690dGG2) { // from class: X.0d2X
                        public final C1047690dGG LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            C1047690dGG c1047690dGG3 = this.LJ;
                            return new C1039190d2Y(c1047690dGG3, new C1037380czd(c1047690dGG3.d, c1047690dGG3.h));
                        }

                        @Override // X.AbstractC1038750d1q
                        public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                            ArrayList arrayList2 = new ArrayList();
                            C1047690dGG c1047690dGG3 = this.LJ;
                            arrayList2.add(new C1044940dBp(c1047690dGG3.e, c1047690dGG3.b, "COMMENT_REPLY_TREE", null));
                            C1047690dGG c1047690dGG4 = this.LJ;
                            arrayList2.add(new C1039250d2e(3, c1047690dGG4.e, c1047690dGG4.b));
                            C1047690dGG c1047690dGG5 = this.LJ;
                            arrayList2.add(new C1039200d2Z(c1047690dGG5.b, c1047690dGG5.e));
                            return arrayList2;
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1047690dGG2, "context");
                            this.LJ = c1047690dGG2;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            C1039190d2Y viewModel = (C1039190d2Y) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            C1047190dFS c1047190dFS = new C1047190dFS(this.LJ, viewModel);
                            viewModel.getClass();
                            viewModel.g = c1047190dFS;
                            return c1047190dFS;
                        }
                    });
                }
                arrayList.add(new C1039070d2M(this.LJ));
                arrayList.add(new C1037690d08(this.LJ));
                arrayList.add(new C1037790d0I(this.LJ));
                return arrayList;
            }

            {
                Intrinsics.checkNotNullParameter(c1047690dGG, "cmtContext");
                this.LJ = c1047690dGG;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1038920d27 viewModel = (C1038920d27) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new UIModule<C1038870d22, C1038920d27<C1038870d22>>(this.LJ, viewModel) { // from class: X.0czb
                    public final C1047690dGG e;
                    public View f;

                    @Override // X.InterfaceC1038770d1s
                    public final void JU(InterfaceC374110Ees s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                    public final void LJJII(View rootView) {
                        View view;
                        Intrinsics.checkNotNullParameter(rootView, "rootView");
                        super.LJJII(rootView);
                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_q);
                        CommentColorMode commentColorMode = this.e.g;
                        if (C1041280d5v.LJFF(commentColorMode)) {
                            View view2 = this.f;
                            if (view2 != null) {
                                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e.b, R.color.__res_0x7f0600fc));
                                return;
                            }
                            return;
                        }
                        if (!C1041280d5v.LIZLLL(commentColorMode) || (view = this.f) == null) {
                            return;
                        }
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e.b, R.color.__res_0x7f06009d));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewModel);
                        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        this.e = cmtContext;
                    }
                };
            }
        };
        Lifecycle lifecycle = this.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1058670dXy.LIZ(lifecycle, this.c);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("CommentArchExp list_new");
        commentLoggerBuilderLIZIZ.LIZLLL = "ReplyTreeFragment";
        commentLoggerBuilderLIZIZ.LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04b0, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
