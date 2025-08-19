package X;

import Y.AComparatorS77S0000000_24;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BottomRightDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.experiment.CommentOptSettingsForDiggBuryContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038270d14 extends AbstractC1040340d4P<C1038060d0j> implements InterfaceC1038330d1A {
    public final boolean LJII = true;
    public ViewGroup LJIIIIZZ;
    public VHSharedDataComponent LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final boolean LJIIJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1040340d4P, X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        CommentItemViewState commentItemViewState;
        CommentRoot<?> commentRoot;
        VideoCommentPageParam videoCommentPageParam;
        boolean z;
        boolean z2;
        boolean z3;
        if (CommentFeatureSettingsForPublishTips.LIZ()) {
            C1038060d0j c1038060d0j = (C1038060d0j) this.LIZLLL;
            Comment comment = null;
            if (c1038060d0j != null) {
                commentItemViewState = c1038060d0j.LIZ;
                commentRoot = c1038060d0j.LIZIZ;
                videoCommentPageParam = c1038060d0j.LIZJ;
                z = c1038060d0j.LIZLLL;
                z2 = c1038060d0j.LJ;
                if (c1038060d0j != null && c1038060d0j.LJFF) {
                    CommentItemViewState commentItemViewState2 = c1038060d0j.LIZ;
                    if (commentItemViewState2 != null) {
                        comment = commentItemViewState2.getComment();
                    }
                    if (!C1044550dBC.LIZIZ(comment)) {
                        z3 = true;
                    }
                }
                LJIILLIIL(new C1038280d15(commentItemViewState, videoCommentPageParam, commentRoot, z3, z, z2));
            }
            commentItemViewState = null;
            commentRoot = null;
            videoCommentPageParam = null;
            z = false;
            z2 = false;
            z3 = false;
            LJIILLIIL(new C1038280d15(commentItemViewState, videoCommentPageParam, commentRoot, z3, z, z2));
        }
    }

    @Override // X.AbstractC1040340d4P
    public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJJ() {
        List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new BottomRightDataComponent(), new DiggComponent(), new BuryComponent(), new C1038030d0g());
        VHSharedDataComponent vHSharedDataComponent = this.LJIIIZ;
        if (vHSharedDataComponent != null) {
            listMutableListOf.add(vHSharedDataComponent);
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC1038330d1A
    public final void LJII(C1038280d15 c1038280d15) {
        LJIILLIIL(c1038280d15);
    }

    @Override // X.AbstractC1040340d4P
    public final <T> Object LJJIFFI(T t2) {
        if (t2 instanceof C1038060d0j) {
            return t2;
        }
        return LJIJI(t2);
    }

    @Override // X.InterfaceC1038330d1A
    public final void LJ(C1038300d17 componentContext) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        this.LJIIIZ = new VHSharedDataComponent(componentContext.LIZ, new C644350P9a(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC644360P9b[]{componentContext.LIZJ, componentContext.LIZLLL})), componentContext.LIZIZ);
    }

    @Override // X.AbstractC1040340d4P, X.AbstractC1040350d4Q
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] */
    public final void LJIILL(C1038060d0j state) {
        View view;
        View view2;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJIILL(state);
        boolean z = false;
        if (state.LJFF) {
            ViewGroup viewGroup = this.LJIIIIZZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        } else if (((Boolean) CommentOptSettingsForDiggBuryContainer.LIZ.getValue()).booleanValue()) {
            ViewGroup viewGroup2 = this.LJIIIIZZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
        } else {
            ViewGroup viewGroup3 = this.LJIIIIZZ;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIL(), R.id.d_t_res_0x7f0a1fe7) != null) {
            C1039820d3Z c1039820d3Z = (C1039820d3Z) LJIIIIZZ(C1039820d3Z.class);
            if (c1039820d3Z != null) {
                view = c1039820d3Z.LJIIIIZZ;
            } else {
                view = null;
            }
            if (view instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view;
            } else {
                C1039360d2p c1039360d2p = (C1039360d2p) LJIIIIZZ(C1039360d2p.class);
                if (c1039360d2p != null) {
                    view2 = c1039360d2p.LJIIIZ;
                } else {
                    view2 = null;
                }
                if (!(view2 instanceof ConstraintLayout)) {
                    return;
                } else {
                    constraintLayout = (ConstraintLayout) view2;
                }
            }
            if (constraintLayout != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
                if (foldableViewComponent != null && foldableViewComponent.LJJIFFI()) {
                    z = true;
                }
                if (!z) {
                    constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 3, R.id.d_t_res_0x7f0a1fe7, 3);
                    constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 4, R.id.d_t_res_0x7f0a1fe7, 4);
                }
                constraintSet.connect(R.id.osm, 3, R.id.d_t_res_0x7f0a1fe7, 4);
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJIII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1038060d0j LJIJI(java.lang.Object r17) {
        /*
            r16 = this;
            r5 = r17
            boolean r0 = r5 instanceof X.C1038280d15
            r11 = 0
            r8 = 0
            if (r0 == 0) goto L2a
            X.0d15 r5 = (X.C1038280d15) r5
            if (r5 == 0) goto L28
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r10 = r5.LIZ
        Le:
            X.0d0j r9 = new X.0d0j
            if (r5 == 0) goto L26
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r12 = r5.LJ
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r11 = r5.LJFF
        L16:
            if (r5 == 0) goto L23
            boolean r13 = r5.LIZJ
            boolean r14 = r5.LIZLLL
            boolean r8 = r5.LIZIZ
        L1e:
            r15 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15)
            return r9
        L23:
            r13 = 0
            r14 = 0
            goto L1e
        L26:
            r12 = r11
            goto L16
        L28:
            r10 = r11
            goto Le
        L2a:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r5 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r5
        L30:
            X.0d0j r4 = new X.0d0j
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r16)
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.comment.root.CommentRoot r6 = r0.LJJIII()
        L3c:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r16)
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r7 = r0.LJJIIZI()
        L46:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r3 = X.C1038390d1G.LIZIZ(r16)
            r2 = 1
            if (r3 == 0) goto La2
            if (r5 == 0) goto L53
            com.ss.android.ugc.aweme.comment.model.Comment r11 = r5.getComment()
        L53:
            X.0dFP r1 = X.C1047160dFP.LIZ
            boolean r0 = X.C1047160dFP.LJI(r11)
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r3.LJJII()
            if (r0 == 0) goto La2
            boolean r0 = r0.isHasItemDigg()
            if (r0 != r2) goto La2
        L67:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r16)
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.LJJIIZI()
            if (r0 == 0) goto La2
            boolean r0 = r0.getHideDiggBuryLayout()
            if (r0 != 0) goto La2
            if (r5 == 0) goto La2
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.getComment()
            if (r0 == 0) goto La2
            boolean r0 = X.C1044550dBC.LIZIZ(r0)
            if (r0 != 0) goto La2
            r10 = 1
        L88:
            r11 = 16
            r9 = r8
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r4
        L8f:
            com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r3.LJJII()
            if (r0 == 0) goto La2
            boolean r0 = r0.isHasItemDigg()
            if (r0 == 0) goto La2
            boolean r0 = r1.LJFF(r11)
            if (r0 == 0) goto La2
            goto L67
        La2:
            r10 = 0
            goto L88
        La4:
            r7 = r11
            goto L46
        La6:
            r6 = r11
            goto L3c
        La8:
            r5 = r11
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1038270d14.LJIJI(java.lang.Object):X.0d0j");
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        return LJIJI(obj);
    }

    @Override // X.InterfaceC1038330d1A
    public final void LJFF(final View rootView, View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        this.LJIIIIZZ = viewGroup;
        LJIILJJIL(rootView, new RecyclerView.ViewHolder(rootView) { // from class: X.0d19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(rootView);
                Intrinsics.checkNotNullParameter(rootView, "itemView");
            }
        });
    }

    @Override // X.AbstractC1040340d4P, X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams;
        View viewLJJ;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIL(), R.id.f5__res_0x7f0a2bc6);
        }
        ViewGroup viewGroup = this.LJIIIIZZ;
        if (viewGroup != null) {
            viewGroup.setPadding(viewGroup.getPaddingStart(), 0, viewGroup.getPaddingEnd(), viewGroup.getPaddingBottom());
        }
        ViewGroup viewGroup2 = this.LJIIIIZZ;
        if (viewGroup2 != null) {
            layoutParams = viewGroup2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> list = this.LJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC1040350d4Q abstractC1040350d4Q = (AbstractC1040350d4Q) it.next();
            if (!(abstractC1040350d4Q instanceof AbstractC1038310d18) || abstractC1040350d4Q == null) {
                abstractC1040350d4Q = null;
            }
            arrayList.add(abstractC1040350d4Q);
        }
        for (AbstractC1038310d18 abstractC1038310d18 : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.filterNotNull(arrayList), new AComparatorS77S0000000_24(3))) {
            if ((abstractC1038310d18 instanceof AbstractC1038310d18) && abstractC1038310d18 != null && (viewLJJ = abstractC1038310d18.LJJ(LJIIL(), LJIIJJI())) != null) {
                ViewGroup viewGroup3 = this.LJIIIIZZ;
                if (viewGroup3 != null) {
                    viewGroup3.addView(viewLJJ, 0, viewLJJ.getLayoutParams());
                }
                if (abstractC1038310d18.LJJI().getDefaultVisible()) {
                    viewLJJ.setVisibility(0);
                    linkedHashMap.put(Integer.valueOf(abstractC1038310d18.LJJI().getPosition()), abstractC1038310d18.LJJI());
                } else {
                    viewLJJ.setVisibility(8);
                }
            }
        }
    }
}
