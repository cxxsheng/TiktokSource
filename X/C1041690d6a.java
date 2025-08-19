package X;

import android.view.View;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.CommentVHPreloadDelayOpt;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreCreateViewOptHolderManager;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041690d6a extends C1038850d20 {
    public final InterfaceC1041790d6k g;
    public final CommentPreBindWrapper h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        if (this.h != null) {
            this.g.getAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0dFz
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    super.onChanged();
                    CommentPreBindWrapper commentPreBindWrapper = this.LIZ.h;
                    if (commentPreBindWrapper != null) {
                        commentPreBindWrapper.LIZ();
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2) {
                    super.onItemRangeChanged(i, i2);
                    CommentPreBindWrapper commentPreBindWrapper = this.LIZ.h;
                    if (commentPreBindWrapper != null) {
                        commentPreBindWrapper.LIZ();
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    super.onItemRangeInserted(i, i2);
                    CommentPreBindWrapper commentPreBindWrapper = this.LIZ.h;
                    if (commentPreBindWrapper != null) {
                        commentPreBindWrapper.LIZ();
                        if (this.LIZ.h != null) {
                            System.currentTimeMillis();
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeRemoved(int i, int i2) {
                    super.onItemRangeRemoved(i, i2);
                    CommentPreBindWrapper commentPreBindWrapper = this.LIZ.h;
                    if (commentPreBindWrapper != null) {
                        commentPreBindWrapper.LIZ();
                        if (this.LIZ.h != null) {
                            System.currentTimeMillis();
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeMoved(int i, int i2, int i3) {
                    super.onItemRangeMoved(i, i2, i3);
                    CommentPreBindWrapper commentPreBindWrapper = this.LIZ.h;
                    if (commentPreBindWrapper != null) {
                        commentPreBindWrapper.LIZ();
                        if (this.LIZ.h != null) {
                            System.currentTimeMillis();
                        }
                    }
                }
            });
        }
        C1059710dZe.LIZ(this.g.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0d6U
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                ICommentItem iCommentItemLIZ;
                Comment comment;
                CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager;
                C1040850d5E c1040850d5E = (C1040850d5E) obj;
                C1041690d6a c1041690d6a = this.LIZ;
                if (!c1041690d6a.i) {
                    C1041590d6Q c1041590d6QLIZLLL = c1041690d6a.g.LIZLLL();
                    c1041590d6QLIZLLL.getClass();
                    if (((Number) CommentVHPreloadDelayOpt.LIZ.getValue()).intValue() == 1 && (commentPreCreateViewOptHolderManager = c1041590d6QLIZLLL.LJ) != null) {
                        commentPreCreateViewOptHolderManager.LIZ();
                    }
                    this.LIZ.i = true;
                }
                RecyclerView.ViewHolder viewHolder = c1040850d5E.LIZIZ;
                if (viewHolder != 0 && (iCommentItemLIZ = C1041620d6T.LIZ(viewHolder)) != null && (iCommentItemLIZ instanceof InterfaceC1040120d43) && (comment = ((InterfaceC1040120d43) iCommentItemLIZ).getComment()) != null && comment.getUser() != null && (viewHolder instanceof InterfaceC1041650d6W) && (viewHolder instanceof AbstractC1040360d4R)) {
                    ((InterfaceC1041650d6W) viewHolder).onBind(null);
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041750d6g.class, new Consumer() { // from class: X.0d6V
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager;
                int i;
                View view;
                RecyclerView.ViewHolder viewHolder = ((C1041750d6g) obj).LIZIZ;
                if (viewHolder != 0) {
                    if (viewHolder instanceof InterfaceC1041650d6W) {
                        ((InterfaceC1041650d6W) viewHolder).onUnbind();
                    }
                    C1041590d6Q c1041590d6QLIZLLL = this.LIZ.g.LIZLLL();
                    c1041590d6QLIZLLL.getClass();
                    InterfaceC1041670d6Y interfaceC1041670d6Y = c1041590d6QLIZLLL.LJFF;
                    if (interfaceC1041670d6Y != null && (viewHolder instanceof InterfaceC1041660d6X)) {
                        interfaceC1041670d6Y.LIZ(((InterfaceC1041660d6X) viewHolder).getAnchorView());
                    }
                    if (viewHolder.getItemViewType() == 221 && (view = viewHolder.itemView) != null) {
                        view.removeOnLayoutChangeListener(c1041590d6QLIZLLL.LJII);
                    }
                    if (CommentListQualityOptExp.LIZJ() && viewHolder.getItemViewType() == 2 && (commentPreCreateViewOptHolderManager = c1041590d6QLIZLLL.LJ) != null) {
                        int itemViewType = viewHolder.getItemViewType();
                        synchronized (commentPreCreateViewOptHolderManager.LIZLLL) {
                            List list = (List) ((LinkedHashMap) commentPreCreateViewOptHolderManager.LIZLLL).get(Integer.valueOf(itemViewType));
                            if (list != null) {
                                int size = list.size();
                                C1041610d6S c1041610d6S = commentPreCreateViewOptHolderManager.LJ.get(itemViewType);
                                if (c1041610d6S != null) {
                                    i = c1041610d6S.LIZIZ;
                                } else {
                                    i = 1;
                                }
                                int i2 = size - i;
                                if (i2 > 0) {
                                    int i3 = 0;
                                    do {
                                        CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list);
                                        i3++;
                                    } while (i3 < i2);
                                }
                            }
                        }
                    }
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041710d6c.class, new Consumer() { // from class: X.0d6b
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                String cid;
                C1041710d6c c1041710d6c = (C1041710d6c) obj;
                RecyclerView.ViewHolder viewHolder = c1041710d6c.LIZIZ;
                if (viewHolder != null) {
                    int i = c1041710d6c.LIZJ;
                    List<ICommentItem> data = this.LIZ.g.getAdapter().getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    if (i == 0 && (viewHolder instanceof AbstractC1040100d41) && (CollectionsKt___CollectionsKt.getOrNull(data, 0) instanceof InterfaceC1040120d43)) {
                        String awemeId = null;
                        ICommentItem iCommentItem = (ICommentItem) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                        if (iCommentItem instanceof InterfaceC1040120d43) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CommentAdapter#onBind: cid=");
                            InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem;
                            Comment comment = interfaceC1040120d43.getComment();
                            if (comment != null) {
                                cid = comment.getCid();
                            } else {
                                cid = null;
                            }
                            sb.append(cid);
                            sb.append(", aid=");
                            Comment comment2 = interfaceC1040120d43.getComment();
                            if (comment2 != null) {
                                awemeId = comment2.getAwemeId();
                            }
                            sb.append(awemeId);
                            C1053000dOp.LJI(StringBuilderCache.release(sb));
                        }
                    }
                    C1041690d6a c1041690d6a = this.LIZ;
                    VideoCommentPageParam videoCommentPageParamLIZ = c1041690d6a.g.LIZ();
                    if ((viewHolder instanceof InterfaceC1041550d6M) || (viewHolder instanceof C1042300d7Z)) {
                        C1059010dYW.LJIIJJI(false, videoCommentPageParamLIZ, false, 5);
                        if (viewHolder instanceof C1039490d32) {
                            C1059010dYW.LJIIJJI(false, videoCommentPageParamLIZ, true, 1);
                        }
                        CommentPreBindWrapper commentPreBindWrapper = c1041690d6a.h;
                        if (commentPreBindWrapper != null) {
                            commentPreBindWrapper.LIZIZ();
                        }
                    }
                }
            }
        });
    }

    public C1041690d6a(InterfaceC1041790d6k adapterContext, CommentPreBindWrapper commentPreBindWrapper) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
        this.h = commentPreBindWrapper;
    }
}
