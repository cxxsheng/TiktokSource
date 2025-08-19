package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.CommentInputContainerUiModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentInputBarViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.at.CommentInputBarAtModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.emoji.CommentInputBarEmojiModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.image.CommentInputBarImageModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.multi.CommentInputBarMultiModule;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037690d08 extends AbstractC1038750d1q<C1037410czg, C1037650d04> implements InterfaceC1037660d05 {
    public final C1047690dGG LJ;

    @Override // X.AbstractC1038750d1q
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        final C1047690dGG c1047690dGG = this.LJ;
        arrayList.add(new AbstractC1038750d1q<C1037630d02, CommentInputBarViewModel>(c1047690dGG) { // from class: X.0d09
            public final C1047690dGG LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new CommentInputBarViewModel(this.LJ, new C1037630d02(null));
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ArrayList arrayList2 = new ArrayList();
                final C1047690dGG c1047690dGG2 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1061440dcR, C1061390dcM>(c1047690dGG2) { // from class: X.0dcQ
                    public final C1047690dGG LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1061390dcM(this.LJ, new C1061440dcR(0, false, false));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final LifecycleOwner LJII() {
                        C1047690dGG c1047690dGG3 = this.LJ;
                        Fragment fragment = c1047690dGG3.e;
                        if (fragment == null) {
                            return c1047690dGG3.b;
                        }
                        return fragment;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1047690dGG2, "cmtContext");
                        this.LJ = c1047690dGG2;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1061390dcM viewModel = (C1061390dcM) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1061420dcP(viewModel);
                    }
                });
                final C1047690dGG c1047690dGG3 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG3) { // from class: X.0d23
                    public final C1047690dGG LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038920d27(C1038870d22.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1047690dGG3, "context");
                        this.LJ = c1047690dGG3;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038920d27 viewModel = (C1038920d27) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentInputBarAtModule(this.LJ, viewModel);
                    }
                });
                final C1047690dGG c1047690dGG4 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG4) { // from class: X.0d24
                    public final C1047690dGG LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038920d27(C1038870d22.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1047690dGG4, "context");
                        this.LJ = c1047690dGG4;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038920d27 viewModel = (C1038920d27) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentInputBarEmojiModule(this.LJ, viewModel);
                    }
                });
                final C1047690dGG c1047690dGG5 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG5) { // from class: X.0d25
                    public final C1047690dGG LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038920d27(C1038870d22.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1047690dGG5, "context");
                        this.LJ = c1047690dGG5;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038920d27 viewModel = (C1038920d27) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentInputBarImageModule(this.LJ, viewModel);
                    }
                });
                final C1047690dGG c1047690dGG6 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG6) { // from class: X.0d26
                    public final C1047690dGG LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038920d27(C1038870d22.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1047690dGG6, "context");
                        this.LJ = c1047690dGG6;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038920d27 viewModel = (C1038920d27) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentInputBarMultiModule(this.LJ, viewModel);
                    }
                });
                return arrayList2;
            }

            {
                Intrinsics.checkNotNullParameter(c1047690dGG, "context");
                this.LJ = c1047690dGG;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                CommentInputBarViewModel viewModel = (CommentInputBarViewModel) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new CommentListInputBarModule(this.LJ, viewModel);
            }
        });
        if (!C1037450czk.LIZ) {
            arrayList.add(new C1037440czj(this.LJ));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0czg] */
    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        C1047690dGG c1047690dGG = this.LJ;
        return new C1038620d1d<C1037410czg>(c1047690dGG, new InterfaceC374110Ees(new C1063160dfD(c1047690dGG.h)) { // from class: X.0czg
            public final C1063160dfD<VideoCommentPageParam> LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1037410czg) && Intrinsics.areEqual(this.LIZ, ((C1037410czg) obj).LIZ);
            }

            public final int hashCode() {
                C1063160dfD<VideoCommentPageParam> c1063160dfD = this.LIZ;
                if (c1063160dfD == null) {
                    return 0;
                }
                return c1063160dfD.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentInputContainerState(pageParam=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = c1063160dfD;
            }
        }, this) { // from class: X.0d04
            public final InterfaceC1037660d05 g;
            public boolean h;

            @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                InterfaceC1037640d03 interfaceC1037640d03;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    kl1(event);
                    return;
                }
                if (event instanceof C1037670d06) {
                    if (!this.h) {
                        this.h = true;
                        this.g.LIZ();
                    }
                    InterfaceC1037480czn interfaceC1037480czn = (InterfaceC1037480czn) al1(InterfaceC1037480czn.class);
                    if (interfaceC1037480czn == null) {
                        return;
                    }
                    interfaceC1037480czn.xL();
                    return;
                }
                if (!(event instanceof C1037680d07) || (interfaceC1037640d03 = (InterfaceC1037640d03) al1(InterfaceC1037640d03.class)) == null) {
                    return;
                }
                interfaceC1037640d03.Df(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(initialState);
                Intrinsics.checkNotNullParameter(c1047690dGG, "cmtContext");
                Intrinsics.checkNotNullParameter(initialState, "initialState");
                Intrinsics.checkNotNullParameter(this, "addExternalBarComponent");
                this.g = this;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S>] */
    @Override // X.InterfaceC1037660d05
    public final void LIZ() {
        C1037440czj c1037440czj = new C1037440czj(this.LJ);
        ((ArrayList) this.LIZLLL).add(c1037440czj);
        if (this.LIZJ) {
            UIModule uIModule = this.LIZIZ;
            StateViewModel<?> stateViewModel = null;
            if (uIModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiModule");
                uIModule = null;
            }
            View view = uIModule.d;
            if (view != null) {
                ?? r0 = this.LIZ;
                if (r0 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    stateViewModel = r0;
                }
                c1037440czj.LJIIIZ(view, stateViewModel);
                c1037440czj.LIZIZ();
            }
        }
    }

    public C1037690d08(C1047690dGG context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = context;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1037650d04 viewModel = (C1037650d04) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new CommentInputContainerUiModule(this.LJ, viewModel);
    }
}
