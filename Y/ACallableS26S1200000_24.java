package Y;

import X.C098S;
import X.C1007470cDO;
import X.C1025120cfr;
import X.C1046610dEW;
import X.C1053000dOp;
import X.C1064340dh7;
import X.C1066410dkS;
import X.C1079690e5s;
import X.C1080250e6m;
import X.C1328480kZ9;
import X.C1667410tNo;
import X.C1748520vUd;
import X.C1838770xqC;
import X.C1848800y6N;
import X.InterfaceC1030850cp6;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.experiment.CommentPreloadLimitFix;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorLogOpt;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRelatedModule;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACallableS26S1200000_24 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS26S1200000_24 aCallableS26S1200000_24) {
        C1007470cDO c1007470cDOLIZ = C1080250e6m.LIZ((VideoItemParams) aCallableS26S1200000_24.l1, !FeedAnchorLogOpt.LIZ(), false, (QUIModuleBusinessScene) aCallableS26S1200000_24.l2, null);
        c1007470cDOLIZ.LIZLLL("anchor_gone_reason", aCallableS26S1200000_24.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_gone", c1007470cDOLIZ.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$mobAnchorEntranceGone$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$0(ACallableS26S1200000_24 aCallableS26S1200000_24) {
        C1053000dOp.LJI("CommentFetchModel: early chunk fetchList wait..");
        ((Task) aCallableS26S1200000_24.l1).waitForCompletion();
        if (((Task) aCallableS26S1200000_24.l1).isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentFetchModel: early chunk fetchList error: aid = ");
            sb.append(((CommentFetchModel) aCallableS26S1200000_24.l2).b);
            sb.append(" insertCids = ");
            sb.append(aCallableS26S1200000_24.s0);
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
            CommentFetchModel commentFetchModel = (CommentFetchModel) aCallableS26S1200000_24.l2;
            Exception error = ((Task) aCallableS26S1200000_24.l1).getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            commentFetchModel.LJJI(error);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CommentFetchModel: early chunk fetchList result: aid = ");
        sb2.append(((CommentFetchModel) aCallableS26S1200000_24.l2).b);
        sb2.append(" insertCids = ");
        sb2.append(aCallableS26S1200000_24.s0);
        C1053000dOp.LJI(StringBuilderCache.release(sb2));
        CommentFetchModel commentFetchModel2 = (CommentFetchModel) aCallableS26S1200000_24.l2;
        commentFetchModel2.w = true;
        commentFetchModel2.LJJII((Task) aCallableS26S1200000_24.l1, null, null);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS26S1200000_24 aCallableS26S1200000_24) throws Exception {
        C1053000dOp.LJI("CommentFetchModel: early fetchList wait..");
        ((Task) aCallableS26S1200000_24.l1).waitForCompletion();
        if (!((Task) aCallableS26S1200000_24.l1).isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentFetchModel: early fetchList result: aid = ");
            sb.append(((CommentFetchModel) aCallableS26S1200000_24.l2).b);
            sb.append(" insertCids = ");
            sb.append(aCallableS26S1200000_24.s0);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            CommentFetchModel commentFetchModel = (CommentFetchModel) aCallableS26S1200000_24.l2;
            commentFetchModel.w = false;
            CommentItemList commentItemList = (CommentItemList) ((Task) aCallableS26S1200000_24.l1).getResult();
            CommentFetchModel.LJJIIZ(commentFetchModel, commentItemList, 0, false, 6);
            return commentItemList;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CommentFetchModel: early fetchList error: aid = ");
        sb2.append(((CommentFetchModel) aCallableS26S1200000_24.l2).b);
        sb2.append(" insertCids = ");
        sb2.append(aCallableS26S1200000_24.s0);
        C1053000dOp.LJFF(StringBuilderCache.release(sb2));
        throw ((Task) aCallableS26S1200000_24.l1).getError();
    }

    public static final Object call$4(ACallableS26S1200000_24 aCallableS26S1200000_24) {
        String str;
        String str2;
        try {
            String str3 = C1848800y6N.LIZ;
            String strLIZLLL = C1748520vUd.LIZLLL((IMContact) aCallableS26S1200000_24.l1);
            String str4 = aCallableS26S1200000_24.s0;
            Map map = (Map) aCallableS26S1200000_24.l2;
            String str5 = null;
            if (map != null) {
                str = (String) map.get("enter_from");
            } else {
                str = null;
            }
            Map map2 = (Map) aCallableS26S1200000_24.l2;
            if (map2 != null) {
                str5 = (String) map2.get("click_from");
            }
            boolean zLJIIIIZZ = C1838770xqC.LJIIIIZZ((IMContact) aCallableS26S1200000_24.l1);
            ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
            LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(str4);
            boolean zLIZJ = EmojiServiceProxy.get().LIZJ(str4, linkedHashMapLJ);
            if (str5 == null || str5.length() == 0) {
                str5 = "input_field";
            }
            String emojiResourceMd5 = smartAdapter.getEmojiResourceMd5();
            if (zLJIIIIZZ) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            C1848800y6N.LLIIZ(strLIZLLL, emojiResourceMd5, linkedHashMapLJ, zLIZJ, str, str5, str2, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.aw.ImFastReplyLogManager$logMobSendEmoji$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logMobSendEmoji ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS26S1200000_24 aCallableS26S1200000_24) {
        CommentItemList result;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFetchModel: preload fetchList: aid = ");
        sb.append(((CommentFetchModel) aCallableS26S1200000_24.l1).b);
        sb.append(" insertCids = ");
        sb.append(aCallableS26S1200000_24.s0);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1046610dEW c1046610dEW = new C1046610dEW("CommentFetchModel: preload fetchList", ((CommentFetchModel) aCallableS26S1200000_24.l1).b);
        String str = aCallableS26S1200000_24.s0;
        if (str != null) {
            c1046610dEW.LIZ.put("insertCids", str);
        }
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
        Task<CommentItemList> task = CommentPreloadHelper.LJIIIIZZ;
        Task<CommentItemList> task2 = null;
        CommentItemList commentItemList = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            if (task != null) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.com59", "gcom1itli", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (System.currentTimeMillis() - CommentPreloadHelper.LJFF >= CommentPreloadOptAB.LJFF) {
                    C1066410dkS.LIZIZ(false, false);
                    C1053000dOp.LJI("CommentPreloadHelper getCommentItemList(): data expire");
                } else {
                    if (!task.isCompleted()) {
                        long j = CommentPreloadOptAB.LJI;
                        if (j < 0) {
                            task.waitForCompletion();
                        } else if (!task.waitForCompletion(j, TimeUnit.MILLISECONDS)) {
                            C1066410dkS.LIZIZ(false, true);
                            C1053000dOp.LJI("CommentPreloadHelper getCommentItemList(): wait timeout");
                        }
                    }
                    if (task.isFaulted()) {
                        C1053000dOp.LJI("CommentPreloadHelper getCommentItemList(): failed, " + task.getError());
                        C1066410dkS.LIZIZ(false, true);
                        if (((Boolean) CommentPreloadLimitFix.LIZ.getValue()).booleanValue() && C1079690e5s.LIZ(task.getError()) == 3002251) {
                            result = new CommentItemList();
                            result.error_code = 3002251;
                        } else {
                            result = null;
                        }
                    } else if (!task.isCancelled() && task.getResult() != null) {
                        C1053000dOp.LJI("CommentPreloadHelper getCommentItemList(): result");
                        C1066410dkS.LIZIZ(true, false);
                        result = task.getResult();
                    }
                    CommentPreloadHelper.LJIIIIZZ = null;
                    CommentPreloadHelper.LJI = null;
                    commentItemList = result;
                    if (commentItemList != null) {
                        c1046610dEW.LIZ.put("preload", "true");
                        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
                        return commentItemList;
                    }
                    return commentItemList;
                }
                return commentItemList;
            }
            C1053000dOp.LJI("CommentPreloadHelper getCommentItemList(): end");
            return null;
        } finally {
            CommentPreloadHelper.LJIIIIZZ = null;
            CommentPreloadHelper.LJI = null;
        }
    }

    public static final Object call$3(ACallableS26S1200000_24 aCallableS26S1200000_24) {
        Boolean boolValueOf;
        String aid;
        String authorUid;
        Object obj;
        InterfaceC1030850cp6 interfaceC1030850cp6;
        MensaContext mensaContextLLLLIILL;
        MensaParams mParams;
        C1025120cfr c1025120cfr = ((VideoItemParams) aCallableS26S1200000_24.l1).feedItemFragment;
        Boolean boolValueOf2 = null;
        if (c1025120cfr != null && (interfaceC1030850cp6 = (InterfaceC1030850cp6) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC1030850cp6.class)) != null && (mensaContextLLLLIILL = interfaceC1030850cp6.LLLLIILL()) != null && (mParams = mensaContextLLLLIILL.getMParams()) != null) {
            boolValueOf = Boolean.valueOf(mParams.LJJIII);
        } else {
            boolValueOf = null;
        }
        Pair[] pairArr = new Pair[8];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(((VideoItemParams) aCallableS26S1200000_24.l1).getEventType());
        pairArr[0] = TuplesKt.to("enter_from", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        Aweme aweme = ((LPPRelatedModule) aCallableS26S1200000_24.l2).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        pairArr[1] = TuplesKt.to("group_id", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        Aweme aweme2 = ((LPPRelatedModule) aCallableS26S1200000_24.l2).getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        sb3.append(authorUid);
        pairArr[2] = TuplesKt.to("author_id", StringBuilderCache.release(sb3));
        pairArr[3] = TuplesKt.to("click_method", "long_press");
        pairArr[4] = TuplesKt.to("process_id", aCallableS26S1200000_24.s0);
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        String str = ProfileManager.VERSION;
        if (!zLIZIZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_fold", obj);
        Aweme aweme3 = ((LPPRelatedModule) aCallableS26S1200000_24.l2).getAweme();
        if (aweme3 != null) {
            boolValueOf2 = Boolean.valueOf(aweme3.isAd());
        }
        if (!C098S.LIZIZ(boolValueOf2)) {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("if_ad", str);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(C1667410tNo.LIZJ(((LPPRelatedModule) aCallableS26S1200000_24.l2).getAweme()));
        pairArr[7] = TuplesKt.to("item_play_time", StringBuilderCache.release(sb4));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRelatedModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPRelatedModule$onCreateViewNormal$1$2$2", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS26S1200000_24(Object obj, Task<ChunkDataStream<CommentItemList>> task, CommentFetchModel commentFetchModel, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = task;
        this.s0 = commentFetchModel;
    }
}
