package X;

import Y.ACListenerS15S0101000_24;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentImageViewWrapper;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0cz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037040cz5 extends AbstractC1037950d0Y {
    public ViewStubDelegate<LinearLayout> LJII;
    public final List<CommentImageViewWrapper> LJIIIIZZ = new ArrayList();
    public boolean LJIIIZ;

    public final void LJJI() {
        int size;
        Comment comment;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        List<CommentImageStruct> imageList;
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ((CommentImageViewWrapper) it.next()).LIZ.setVisibility(4);
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null && (comment2 = commentItemViewState2.getComment()) != null && (imageList = comment2.getImageList()) != null) {
            size = imageList.size();
        } else {
            size = 0;
        }
        int iMin = Math.min(size, 3);
        for (final int i = 0; i < iMin; i++) {
            CommentImageViewWrapper commentImageViewWrapper = (CommentImageViewWrapper) ((ArrayList) this.LJIIIIZZ).get(i);
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null) {
                comment = commentItemViewState.getComment();
            } else {
                comment = null;
            }
            commentImageViewWrapper.LIZ(comment, i, new ACListenerS15S0101000_24(this, i, 1), new View.OnLongClickListener() { // from class: X.055M
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C055M.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C055M c055m, View view) {
                    boolean zLJJI;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c055m.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.ImagesCommentComponent$showImage$3", "com_ss_android_ugc_aweme_comment_adapter_vh_components_ImagesCommentComponent$showImage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1039820d3Z c1039820d3Z = (C1039820d3Z) c055m.a.LJIIIIZZ(C1039820d3Z.class);
                    if (c1039820d3Z != null) {
                        zLJJI = c1039820d3Z.LJJI(i);
                    } else {
                        zLJJI = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLJJI);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            }, !this.LJIIIZ);
        }
        if (this.LJIIIZ) {
            this.LJIIIZ = false;
        }
    }

    public final void LJJ() {
        int size;
        int childCount;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        CommentItemViewState commentItemViewState;
        Comment comment;
        List<CommentImageStruct> imageList;
        ViewStubDelegate<LinearLayout> viewStubDelegate;
        ViewGroup viewGroup3;
        int childCount2 = 0;
        if (((ArrayList) this.LJIIIIZZ).isEmpty() && (viewStubDelegate = this.LJII) != null && (viewGroup3 = (ViewGroup) viewStubDelegate.LIZJ()) != null) {
            int childCount3 = viewGroup3.getChildCount();
            for (int i = 0; i < childCount3; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, i);
                CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                if (commentColorModeLIZ == null) {
                    commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
                }
                ((ArrayList) this.LJIIIIZZ).add(new CommentImageViewWrapper(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, true, commentColorModeLIZ));
            }
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (imageList = comment.getImageList()) != null) {
            size = imageList.size();
        } else {
            size = 0;
        }
        ViewStubDelegate<LinearLayout> viewStubDelegate2 = this.LJII;
        if (viewStubDelegate2 != null && (viewGroup2 = (ViewGroup) viewStubDelegate2.LIZJ()) != null) {
            childCount = viewGroup2.getChildCount();
        } else {
            childCount = 0;
        }
        if (size > childCount) {
            CommentImageViewWrapper commentImageViewWrapper = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIIIZZ);
            if (commentImageViewWrapper != null) {
                commentImageViewWrapper.LJIILIIL = true;
            }
            CommentImageViewWrapper commentImageViewWrapper2 = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIIIZZ);
            if (commentImageViewWrapper2 != null) {
                ViewStubDelegate<LinearLayout> viewStubDelegate3 = this.LJII;
                if (viewStubDelegate3 != null && (viewGroup = (ViewGroup) viewStubDelegate3.LIZJ()) != null) {
                    childCount2 = viewGroup.getChildCount();
                }
                commentImageViewWrapper2.LIZJ(size - childCount2);
                return;
            }
            return;
        }
        CommentImageViewWrapper commentImageViewWrapper3 = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIIIZZ);
        if (commentImageViewWrapper3 == null) {
            return;
        }
        commentImageViewWrapper3.LJIILIIL = false;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) throws InterruptedException {
        View viewLIZJ;
        FoldableViewComponent foldableViewComponent;
        CommentItemViewState commentItemViewState;
        Comment comment;
        List<CommentImageStruct> imageList;
        View viewLIZJ2;
        FoldableViewComponent foldableViewComponent2;
        View viewLIZJ3;
        View viewLIZJ4;
        View viewLIZJ5;
        FoldableViewComponent foldableViewComponent3;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        List<CommentImageStruct> imageList2;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        if (CommentListQualityOptExp.LIZ()) {
            if (C1037030cz4.LIZ() && (commentItemViewState2 = state.LIZ) != null && (comment2 = commentItemViewState2.getComment()) != null && (imageList2 = comment2.getImageList()) != null && imageList2.size() > 1) {
                ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(state, this, 16);
                ViewStubDelegate<LinearLayout> viewStubDelegate = this.LJII;
                if (viewStubDelegate != null && viewStubDelegate.LIZ()) {
                    aLambdaS549S0200000_24.invoke();
                    return;
                }
                ViewStubDelegate<LinearLayout> viewStubDelegate2 = this.LJII;
                if (viewStubDelegate2 == null) {
                    return;
                }
                viewStubDelegate2.LJ(aLambdaS549S0200000_24);
                return;
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate3 = this.LJII;
            if (viewStubDelegate3 == null || !viewStubDelegate3.LIZ()) {
                return;
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate4 = this.LJII;
            if (viewStubDelegate4 != null) {
                viewStubDelegate4.LJII(8);
            }
            Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                ((CommentImageViewWrapper) it.next()).LIZ.setVisibility(8);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate5 = this.LJII;
            if (viewStubDelegate5 == null || (viewLIZJ5 = viewStubDelegate5.LIZJ()) == null || (foldableViewComponent3 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) == null) {
                return;
            }
            foldableViewComponent3.LJJIIZ(viewLIZJ5);
            return;
        }
        if (C1037030cz4.LIZ() && (commentItemViewState = state.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (imageList = comment.getImageList()) != null && imageList.size() > 1) {
            ViewStubDelegate<LinearLayout> viewStubDelegate6 = this.LJII;
            if (viewStubDelegate6 != null && (viewLIZJ4 = viewStubDelegate6.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ4, null, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate7 = this.LJII;
            if (viewStubDelegate7 != null && (viewLIZJ3 = viewStubDelegate7.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ3, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate8 = this.LJII;
            if (viewStubDelegate8 != null) {
                viewStubDelegate8.LJII(0);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate9 = this.LJII;
            if (viewStubDelegate9 != null && (viewLIZJ2 = viewStubDelegate9.LIZJ()) != null && (foldableViewComponent2 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) != null) {
                foldableViewComponent2.LJJ(viewLIZJ2);
            }
            LJJ();
            LJJI();
            return;
        }
        ViewStubDelegate<LinearLayout> viewStubDelegate10 = this.LJII;
        if (viewStubDelegate10 == null || !viewStubDelegate10.LIZJ) {
            return;
        }
        viewStubDelegate10.LJII(8);
        Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it2.hasNext()) {
            ((CommentImageViewWrapper) it2.next()).LIZ.setVisibility(8);
        }
        ViewStubDelegate<LinearLayout> viewStubDelegate11 = this.LJII;
        if (viewStubDelegate11 == null || (viewLIZJ = viewStubDelegate11.LIZJ()) == null || (foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) == null) {
            return;
        }
        foldableViewComponent.LJJIIZ(viewLIZJ);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = C1037840d0N.LIZ(R.id.liu, itemView, CommentListQualityOptExp.LIZ());
    }
}
