package X;

import Y.ACallableS119S0200000_24;
import Y.AContinuationS309S0200000_24;
import Y.AContinuationS672S0100000_24;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyEarlyRequestConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyTouchPreloadExp;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.ReplyRequestType;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0dDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046110dDi extends CommentFetchModel {
    public boolean C = true;
    public String D;
    public Comment E;
    public String F;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.AbstractC1023460cdB
    public final List<Comment> getItems() {
        CommentItemList commentItemList = (CommentItemList) this.mData;
        if (commentItemList != null) {
            return commentItemList.items;
        }
        return null;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        if (this.C && CollectionUtils.isEmpty(getItems())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) {
        handleData((CommentItemList) obj);
    }

    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel
    /* renamed from: LJJIIJ */
    public final void handleData(CommentItemList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.handleData(data);
        this.C = CollectionUtils.isEmpty(getItems());
    }

    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof C1045900dDN)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchReplyApiParam");
        LJJJ((C1045900dDN) obj);
    }

    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchReplyApiParam");
        LJJJ((C1045900dDN) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel
    public final void LJIIJJI(CommentItemList data) {
        AbstractC1045160dCB abstractC1045160dCBTc1;
        String text;
        AbstractC1045160dCB abstractC1045160dCBTc12;
        List<? extends Comment> mutableList;
        CommentItemList commentItemList;
        Intrinsics.checkNotNullParameter(data, "data");
        List<? extends Comment> list = data.items;
        if (this.mListQueryType == 1) {
            this.mData = data;
            data.items = new ArrayList();
        }
        if (list != null && !list.isEmpty()) {
            CommentItemList commentItemList2 = (CommentItemList) this.mData;
            if (commentItemList2 != null) {
                commentItemList2.LLFFF();
            }
            if (this.mListQueryType == 4 && (commentItemList = (CommentItemList) this.mData) != null) {
                commentItemList.items = new ArrayList();
            }
            CommentItemList commentItemList3 = (CommentItemList) this.mData;
            String text2 = null;
            if (commentItemList3 != null) {
                List<? extends Comment> list2 = commentItemList3.items;
                if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                    mutableList.addAll(list);
                } else {
                    mutableList = null;
                }
                commentItemList3.items = mutableList;
            }
            int i = this.mListQueryType;
            String str = "";
            if (i != 1) {
                if (i == 4) {
                    String str2 = this.D;
                    if (str2 != null) {
                        str = str2;
                    }
                    String str3 = this.F;
                    Comment comment = this.E;
                    if (comment != null) {
                        text = comment.getText();
                    } else {
                        text = null;
                    }
                    C1045240dCJ c1045240dCJ = new C1045240dCJ(str, data, list, null, text, str3);
                    InterfaceC1043310d9C interfaceC1043310d9C = this.f;
                    if (interfaceC1043310d9C != null && (abstractC1045160dCBTc12 = interfaceC1043310d9C.Tc1()) != null) {
                        abstractC1045160dCBTc12.LIZJ(c1045240dCJ);
                        return;
                    }
                    return;
                }
                return;
            }
            String str4 = this.D;
            if (str4 != null) {
                str = str4;
            }
            String str5 = this.F;
            Comment comment2 = this.E;
            if (comment2 != null) {
                text2 = comment2.getText();
            }
            C1045230dCI c1045230dCI = new C1045230dCI(str, data, list, text2, str5);
            InterfaceC1043310d9C interfaceC1043310d9C2 = this.f;
            if (interfaceC1043310d9C2 == null || (abstractC1045160dCBTc1 = interfaceC1043310d9C2.Tc1()) == null) {
                return;
            }
            abstractC1045160dCBTc1.LIZJ(c1045230dCI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.aweme.comment.model.CommentItemList] */
    @Override // com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel, X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        AbstractC1045160dCB abstractC1045160dCBTc1;
        List<? extends Comment> mutableList;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C1042340d7d.LIZ() && msg.what == 4) {
            resetLoadingStatus(msg);
            if (!(msg.obj instanceof Exception) && !needInterceptHandleData()) {
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.statistics.CommentReplyPreloadParams");
                C1046120dDj c1046120dDj = (C1046120dDj) obj;
                if (C1748690vUu.LIZIZ(c1046120dDj.LIZ.items)) {
                    LJJIJL(c1046120dDj.LIZ);
                    ?? r1 = c1046120dDj.LIZ;
                    List<? extends Comment> list = r1.items;
                    if (this.mListQueryType == 1) {
                        this.mData = r1;
                        r1.items = new ArrayList();
                    }
                    if (list != null && !list.isEmpty()) {
                        CommentItemList commentItemList = (CommentItemList) this.mData;
                        if (commentItemList != null) {
                            commentItemList.LLFFF();
                        }
                        CommentItemList commentItemList2 = (CommentItemList) this.mData;
                        if (commentItemList2 != null) {
                            List<? extends Comment> list2 = commentItemList2.items;
                            if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                                mutableList.addAll(list);
                            } else {
                                mutableList = null;
                            }
                            commentItemList2.items = mutableList;
                        }
                        if (this.mListQueryType == 1) {
                            String str = c1046120dDj.LIZIZ;
                            if (str == null) {
                                str = "";
                            }
                            C1045230dCI c1045230dCI = new C1045230dCI(str, c1046120dDj.LIZ, list, c1046120dDj.LIZLLL, c1046120dDj.LIZJ);
                            InterfaceC1043310d9C interfaceC1043310d9C = this.f;
                            if (interfaceC1043310d9C != null && (abstractC1045160dCBTc1 = interfaceC1043310d9C.Tc1()) != null) {
                                abstractC1045160dCBTc1.LIZJ(c1045230dCI);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        super.handleMsg(msg);
    }

    public final void LJJJ(C1045900dDN c1045900dDN) {
        String str;
        Integer enable;
        final Long l;
        final Integer num;
        int iIntValue;
        String strLJII;
        String string;
        String groupIdStr;
        this.c = "reply";
        this.D = c1045900dDN.LIZIZ;
        this.E = c1045900dDN.LJIJI;
        this.F = c1045900dDN.LJIILLIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentReplyListModel: fetchList: aid = ");
        final Integer num2 = null;
        sb.append(C1052020dNF.LJ(c1045900dDN.LIZ, null));
        sb.append(" commentId = ");
        sb.append(this.D);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        CommentRoot<?> commentRoot = c1045900dDN.LIZ;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment comment = c1045900dDN.LJIJI;
            if (comment != null) {
                string = Integer.valueOf(comment.getServiceId()).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "1201")) {
                int i = c1045900dDN.LJII;
                Comment comment2 = c1045900dDN.LJIJI;
                if (comment2 != null) {
                    groupIdStr = comment2.getGroupIdStr();
                } else {
                    groupIdStr = null;
                }
                Task taskLIZJ = CommentApi.LIZJ(LJJJJ(c1045900dDN, i, "1201", groupIdStr), null);
                if (taskLIZJ != null) {
                    LJJJIL(taskLIZJ, c1045900dDN);
                    return;
                }
                return;
            }
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            Lazy lazy = CommentListMergeManager.LIZ;
            InterfaceC1035860cxB interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(c1045900dDN.LJIJI);
            if (interfaceC1035860cxBLIZIZ != null) {
                Integer numQ2 = interfaceC1035860cxBLIZIZ.q2();
                if (numQ2 != null) {
                    iIntValue = numQ2.intValue();
                } else {
                    iIntValue = c1045900dDN.LJII;
                }
                interfaceC1035860cxBLIZIZ.LJ();
                Comment comment3 = c1045900dDN.LJIJI;
                if (comment3 == null || (strLJII = comment3.getCid()) == null) {
                    strLJII = C1052020dNF.LJII(this.i);
                }
                Task taskLIZJ2 = CommentApi.LIZJ(LJJJJ(c1045900dDN, iIntValue, "1201", strLJII), null);
                if (taskLIZJ2 != null) {
                    LJJJIL(taskLIZJ2, c1045900dDN);
                    return;
                }
                return;
            }
        }
        Task task = (Task) TypeIntrinsics.asMutableMap(C1044330dAq.LIZ).remove(c1045900dDN.LIZIZ);
        if (C1042340d7d.LIZ() && c1045900dDN.LJIL) {
            CommentApi.LJII(c1045900dDN).continueWith(new AContinuationS309S0200000_24(this, c1045900dDN, 1));
        } else {
            CommentReplyEarlyRequestConfig commentReplyEarlyRequestConfig = (CommentReplyEarlyRequestConfig) CommentReplyTouchPreloadExp.LIZIZ.getValue();
            if (commentReplyEarlyRequestConfig != null && (enable = commentReplyEarlyRequestConfig.getEnable()) != null && enable.intValue() == 1 && task != null) {
                Task.call(new ACallableS119S0200000_24(task, this, 2), ThreadPoolHelper.getIOExecutor()).continueWith(new C888750Yn0(this.mHandler, 0));
                c1045900dDN.LJJ = ReplyRequestType.EARLY_TOUCH.getValue();
            } else {
                CommentApi.LJII(c1045900dDN).continueWith(new AContinuationS672S0100000_24(this, 1)).continueWith(new C888750Yn0(this.mHandler, 0));
            }
        }
        final String str2 = c1045900dDN.LIZIZ;
        final String strLJ = C1052020dNF.LJ(c1045900dDN.LIZ, null);
        final Integer num3 = c1045900dDN.LJJ;
        C1045930dDQ c1045930dDQ = c1045900dDN.LJJI;
        if (c1045930dDQ != null) {
            l = c1045930dDQ.LIZ;
            num = c1045930dDQ.LIZIZ;
            num2 = c1045930dDQ.LIZJ;
        } else {
            l = null;
            num = null;
        }
        new Object(num, num2, l, num3, str2, strLJ) { // from class: X.0d7l
            public final String LIZ;
            public final String LIZIZ;
            public final Long LIZJ;
            public final Integer LIZLLL;
            public final Integer LJ;
            public final Integer LJFF;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1042420d7l)) {
                    return false;
                }
                C1042420d7l c1042420d7l = (C1042420d7l) obj;
                return Intrinsics.areEqual(this.LIZ, c1042420d7l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1042420d7l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1042420d7l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1042420d7l.LIZLLL) && Intrinsics.areEqual(this.LJ, c1042420d7l.LJ) && Intrinsics.areEqual(this.LJFF, c1042420d7l.LJFF);
            }

            public final int hashCode() {
                String str3 = this.LIZ;
                int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                String str4 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                Long l2 = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
                Integer num4 = this.LIZLLL;
                int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
                Integer num5 = this.LJ;
                int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
                Integer num6 = this.LJFF;
                return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ReplySendRequestMobParams(cid=");
                sb2.append(this.LIZ);
                sb2.append(", aid=");
                sb2.append(this.LIZIZ);
                sb2.append(", replyCommentTotal=");
                sb2.append(this.LIZJ);
                sb2.append(", parentCommentIndex=");
                sb2.append(this.LIZLLL);
                sb2.append(", expandedCount=");
                sb2.append(this.LJ);
                sb2.append(", preloadType=");
                sb2.append(this.LJFF);
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            }

            {
                this.LIZ = str2;
                this.LIZIZ = strLJ;
                this.LIZJ = l;
                this.LIZLLL = num;
                this.LJ = num2;
                this.LJFF = num3;
            }
        };
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", strLJ);
        eventMapBuilderNewBuilder.appendParam("comment_id", str2);
        eventMapBuilderNewBuilder.appendParam("reply_comment_total", l);
        eventMapBuilderNewBuilder.appendParam("one_level_comment_index", num);
        eventMapBuilderNewBuilder.appendParam("expanded_count", num2);
        Comparable comparable = num3;
        if (num3 == null) {
            comparable = "0";
        }
        eventMapBuilderNewBuilder.appendParam("preload_type", comparable);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_reply_send_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "sendCommentReplySendRequest", "(Lcom/ss/android/ugc/aweme/comment/statistics/ReplySendRequestMobParams;)V", "0");
    }

    public final void LJJJIL(Task task, C1045900dDN c1045900dDN) {
        if (c1045900dDN.LJIL) {
            task.continueWith(new AContinuationS309S0200000_24(this, c1045900dDN, 0));
            return;
        }
        Task taskContinueWith = task.continueWith(new AContinuationS672S0100000_24(this, 2));
        if (taskContinueWith == null) {
            return;
        }
        taskContinueWith.continueWith(new C888750Yn0(this.mHandler, 0));
    }

    public final void LJJIZ(Task<CommentItemList> task, C1045900dDN c1045900dDN) throws Exception {
        String text;
        if (!task.isFaulted()) {
            CommentFetchModel.LJJIIZ(this, task.getResult(), 0, false, 6);
            CommentItemList result = task.getResult();
            if (result == null) {
                return;
            }
            Message messageObtainMessage = this.mHandler.obtainMessage(4);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            String str = c1045900dDN.LIZIZ;
            String str2 = c1045900dDN.LJIILLIIL;
            Comment comment = c1045900dDN.LJIJI;
            if (comment != null) {
                text = comment.getText();
            } else {
                text = null;
            }
            messageObtainMessage.obj = new C1046120dDj(result, str, str2, text);
            this.mHandler.sendMessage(messageObtainMessage);
            return;
        }
        throw task.getError();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045 A[PHI: r4
      0x0045: PHI (r4v1 com.ss.android.ugc.aweme.feed.model.Aweme) = (r4v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r4v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:9:0x0033, B:14:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104 A[PHI: r1
      0x0104: PHI (r1v14 com.ss.android.ugc.aweme.feed.model.Aweme) = (r1v13 com.ss.android.ugc.aweme.feed.model.Aweme), (r1v20 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:32:0x007d, B:37:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1049840dJj LJJJJ(X.C1045900dDN r53, int r54, java.lang.String r55, java.lang.String r56) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1046110dDi.LJJJJ(X.0dDN, int, java.lang.String, java.lang.String):X.0dJj");
    }
}
