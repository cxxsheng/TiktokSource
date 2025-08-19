package X;

import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentVideoAbstractStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043970dAG extends C1038850d20 {
    public final InterfaceC1041790d6k g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1059710dZe.LIZ(this.g.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0dAi
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) throws NumberFormatException {
                String groupId;
                RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if (viewHolder != null) {
                    CommentAdapterMobs commentAdapterMobsLJI = this.LIZ.g.LJI();
                    commentAdapterMobsLJI.getClass();
                    if (viewHolder instanceof C1043560d9b) {
                        commentAdapterMobsLJI.LJFF = System.currentTimeMillis();
                    }
                    if (viewHolder instanceof InterfaceC1041550d6M) {
                        if (C1047100dFJ.LJFF(commentAdapterMobsLJI.LIZLLL(), commentAdapterMobsLJI.LIZIZ())) {
                            commentAdapterMobsLJI.LJ();
                        }
                    }
                    if (commentAdapterMobsLJI.LIZ.LLLZZ(viewHolder) && commentAdapterMobsLJI.LIZ.LLZ()) {
                        if (C1047100dFJ.LJFF(commentAdapterMobsLJI.LIZLLL(), commentAdapterMobsLJI.LIZIZ())) {
                            commentAdapterMobsLJI.LJ();
                        }
                    }
                    ICommentItem iCommentItemLLLZIIL = commentAdapterMobsLJI.LIZ.LLLZIIL(viewHolder);
                    if (iCommentItemLLLZIIL != null && (iCommentItemLLLZIIL instanceof CommentItemViewState)) {
                        CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItemLLLZIIL;
                        Comment comment = commentItemViewState.getComment();
                        String authorUid = null;
                        if (comment != null && comment.getUser() != null) {
                            try {
                                long j = Long.parseLong(C1043910dAA.LIZ(iCommentItemLLLZIIL));
                                if (j != 0) {
                                    commentAdapterMobsLJI.LIZLLL.put(Long.valueOf(j), Long.valueOf(System.currentTimeMillis()));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.com110", "ovatt1twi", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            Comment comment2 = commentItemViewState.getComment();
                            if (comment2 != null && comment2.isAuthorDigged()) {
                                String strLIZJ = commentAdapterMobsLJI.LIZJ();
                                VideoCommentPageParam videoCommentPageParamLIZLLL = commentAdapterMobsLJI.LIZLLL();
                                if (videoCommentPageParamLIZLLL != null) {
                                    groupId = videoCommentPageParamLIZLLL.getGroupId();
                                } else {
                                    groupId = null;
                                }
                                VideoCommentPageParam videoCommentPageParamLIZLLL2 = commentAdapterMobsLJI.LIZLLL();
                                if (videoCommentPageParamLIZLLL2 != null) {
                                    authorUid = videoCommentPageParamLIZLLL2.getAuthorUid();
                                }
                                C1062810dee.LIZLLL(commentItemViewState.getComment(), strLIZJ, groupId, authorUid);
                            }
                            Comment comment3 = commentItemViewState.getComment();
                            if (comment3 != null && comment3.getAliasAweme() != null) {
                                commentAdapterMobsLJI.LJIIIIZZ(commentItemViewState.getComment(), "", false);
                            }
                            C19353610gt.LIZJ("comment_list").LJIILLIIL();
                        }
                    }
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041750d6g.class, new Consumer() { // from class: X.0dAh
            /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
            @Override // androidx.core.util.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r16) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 293
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1044240dAh.accept(java.lang.Object):void");
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041710d6c.class, new Consumer() { // from class: X.0dAF
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Integer numValueOf;
                Aweme awemeLIZIZ;
                VideoAbstract videoAbstract;
                C1041710d6c c1041710d6c = (C1041710d6c) obj;
                RecyclerView.ViewHolder viewHolder = c1041710d6c.LIZIZ;
                if (viewHolder != null) {
                    int i = c1041710d6c.LIZJ;
                    CommentAdapterMobs commentAdapterMobsLJI = this.LIZ.g.LJI();
                    commentAdapterMobsLJI.getClass();
                    int itemViewType = commentAdapterMobsLJI.LIZ.getItemViewType(i);
                    if (itemViewType != 10) {
                        if (itemViewType != 221) {
                            if (itemViewType == 400 && (viewHolder instanceof C1043560d9b) && (commentAdapterMobsLJI.LIZ().get(i) instanceof CommentVideoAbstractStruct)) {
                                CommentRoot<?> commentRoot = ((C1043560d9b) viewHolder).c;
                                if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (videoAbstract = awemeLIZIZ.videoAbstract) != null) {
                                    numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
                                } else {
                                    numValueOf = null;
                                }
                                commentAdapterMobsLJI.LJI = numValueOf;
                                return;
                            }
                            return;
                        }
                        if (!(viewHolder instanceof CommentVideoDescViewHolder)) {
                            return;
                        }
                        commentAdapterMobsLJI.LJFF(viewHolder.getAdapterPosition(), "describe");
                        return;
                    }
                    commentAdapterMobsLJI.LJFF(viewHolder.getAdapterPosition(), "ad");
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1042910d8Y.class, new Consumer() { // from class: X.0dAs
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                String authorUid;
                String groupId;
                String authorUid2;
                Long lValueOf;
                String authorUid3;
                CommentAdapterMobs commentAdapterMobsLJI = this.LIZ.g.LJI();
                VideoCommentPageParam videoCommentPageParamLIZLLL = commentAdapterMobsLJI.LIZLLL();
                String groupId2 = null;
                if (videoCommentPageParamLIZLLL != null) {
                    authorUid = videoCommentPageParamLIZLLL.getAuthorUid();
                } else {
                    authorUid = null;
                }
                boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
                int iLJ = C1044780dBZ.LJ(commentAdapterMobsLJI.LIZ());
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                VideoCommentPageParam videoCommentPageParamLIZLLL2 = commentAdapterMobsLJI.LIZLLL();
                if (videoCommentPageParamLIZLLL2 != null) {
                    groupId = videoCommentPageParamLIZLLL2.getGroupId();
                } else {
                    groupId = null;
                }
                eventJsonBuilder.addValuePair("group_id", groupId);
                VideoCommentPageParam videoCommentPageParamLIZLLL3 = commentAdapterMobsLJI.LIZLLL();
                if (videoCommentPageParamLIZLLL3 != null) {
                    authorUid2 = videoCommentPageParamLIZLLL3.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                eventJsonBuilder.addValuePair("author_id", authorUid2);
                eventJsonBuilder.addValuePair("comment_num", Integer.valueOf(iLJ));
                VideoCommentPageParam videoCommentPageParamLIZLLL4 = commentAdapterMobsLJI.LIZLLL();
                if (videoCommentPageParamLIZLLL4 != null) {
                    lValueOf = Long.valueOf(videoCommentPageParamLIZLLL4.getCommentCount());
                } else {
                    lValueOf = null;
                }
                eventJsonBuilder.addValuePair("comment_fake_num", lValueOf);
                eventJsonBuilder.addValuePair("is_author", Boolean.valueOf(zEquals));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_view_to_bottom", eventJsonBuilder.build(), "com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs", "com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs", "mobViewToBottom", "()V", "0");
                if (commentAdapterMobsLJI.LJII) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    VideoCommentPageParam videoCommentPageParamLIZLLL5 = commentAdapterMobsLJI.LIZLLL();
                    if (videoCommentPageParamLIZLLL5 != null) {
                        authorUid3 = videoCommentPageParamLIZLLL5.getAuthorUid();
                    } else {
                        authorUid3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid3);
                    VideoCommentPageParam videoCommentPageParamLIZLLL6 = commentAdapterMobsLJI.LIZLLL();
                    if (videoCommentPageParamLIZLLL6 != null) {
                        groupId2 = videoCommentPageParamLIZLLL6.getGroupId();
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", groupId2);
                    eventMapBuilderNewBuilder.appendParam("enter_from", commentAdapterMobsLJI.LIZJ());
                    eventMapBuilderNewBuilder.appendParam("event_type", "show");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("set_comment_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs", "com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs", "mobViewToBottom", "()V", "0");
                }
            }
        });
    }

    public C1043970dAG(InterfaceC1041790d6k adapterContext) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
    }
}
