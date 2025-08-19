package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForSearchParamTracker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041840d6p {
    public static final List<C1041850d6q> LIZ = new ArrayList();
    public static final Map<String, Integer> LIZIZ = new HashMap();

    public static String LIZIZ(int i) {
        if (i >= 0) {
            return ((C1041850d6q) ((ArrayList) LIZ).get(i)).LIZ;
        }
        return "";
    }

    public static int LIZJ(String str) {
        Integer num = (Integer) ((HashMap) LIZIZ).get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static String LIZLLL(String str) {
        String cid;
        List<C1041850d6q> list = LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((C1041850d6q) next).LIZ, str)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Comment comment = ((C1041850d6q) it2.next()).LIZLLL;
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            arrayList2.add(cid);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static void LIZ(C1041850d6q node, InterfaceC1051350dMA interfaceC1051350dMA) {
        int i;
        String cid;
        String aid;
        String aid2;
        String str;
        String aid3;
        String str2;
        String cid2;
        String strLJIIIIZZ;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(node, "node");
        ArrayList arrayList = (ArrayList) LIZ;
        arrayList.add(node);
        Map<String, Integer> map = LIZIZ;
        String str3 = node.LIZ;
        HashMap map2 = (HashMap) map;
        int i2 = 1;
        if (map2.containsKey(str3)) {
            Integer num = (Integer) map2.get(node.LIZ);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            i = iIntValue + 1;
        } else {
            i = 1;
        }
        map2.put(str3, Integer.valueOf(i));
        node.LJFF = arrayList.size() - 1;
        String str4 = null;
        String strRelease = "";
        if (node.LJ) {
            if (((Boolean) CommentFeatureSettingsForSearchParamTracker.LIZ.getValue()).booleanValue()) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJIIJ(node, interfaceC1051350dMA);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParamIfNotNull("current_action", node.LIZ);
                eventMapBuilderNewBuilder.appendParamIfNotNull("previous_action", LIZIZ(arrayList.indexOf(node) - 1));
                eventMapBuilderNewBuilder.appendParamIfNotNull("p_previous_action", LIZIZ(arrayList.indexOf(node) - 2));
                eventMapBuilderNewBuilder.appendParamIfNotNull("user_id", AccountProxyService.userService().getCurUserId());
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(node.LIZJ);
                if (awemeLIZIZ != null) {
                    aid3 = awemeLIZIZ.getAid();
                } else {
                    aid3 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("item_id", aid3);
                CommentRoot<?> commentRoot = node.LIZJ;
                if (commentRoot != null) {
                    str2 = commentRoot.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("service_id", str2);
                Comment comment = node.LIZLLL;
                if (comment != null) {
                    cid2 = comment.getCid();
                } else {
                    cid2 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", cid2);
                eventMapBuilderNewBuilder.appendParamIfNotNull("action_scene", node.LJI);
                Comment comment2 = node.LIZLLL;
                if (comment2 != null) {
                    strLJIIIIZZ = C1044620dBJ.LJIIIIZZ(comment2);
                } else {
                    strLJIIIIZZ = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("comment_user_id", strLJIIIIZZ);
                Comment comment3 = node.LIZLLL;
                if (comment3 != null) {
                    numValueOf = Integer.valueOf(comment3.getAiCloneComment());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_ai_comment", numValueOf);
                Comment comment4 = node.LIZLLL;
                if (comment4 != null) {
                    numValueOf2 = Integer.valueOf(comment4.getReplyAiCloneComment());
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_reply_ai_comment", numValueOf2);
                String str5 = node.LIZIZ;
                if (str5 == null) {
                    str5 = "";
                }
                eventMapBuilderNewBuilder.appendParam(C0O3W.LIZJ(str5));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_action", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.actionMode.CommentActionNodeList", "com.ss.android.ugc.aweme.comment.actionMode.CommentActionNodeList", "reportInstantEvent", "(Lcom/ss/android/ugc/aweme/comment/actionMode/CommentActionNode;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", "0");
            }
        }
        if (Intrinsics.areEqual(node.LIZ, "panel_dismiss")) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("cell_digg_tap", LIZJ("cell_digg_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_digg_tap_list", LIZLLL("cell_digg_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_digg_cancel_tap", LIZJ("cell_digg_cancel_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_digg_cancel_tap_list", LIZLLL("cell_digg_cancel_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_buried_tap", LIZJ("cell_buried_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_buried_tap_list", LIZLLL("cell_buried_tap"));
            eventMapBuilderNewBuilder2.appendParam("cell_buried_cancel_tap", LIZJ("cell_buried_tap_list"));
            eventMapBuilderNewBuilder2.appendParam("cell_buried_cancel_tap_list", LIZLLL("cell_buried_tap_list"));
            eventMapBuilderNewBuilder2.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(node.LIZJ);
            if (awemeLIZIZ2 != null) {
                aid2 = awemeLIZIZ2.getAid();
            } else {
                aid2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("item_id", aid2);
            CommentRoot<?> commentRoot2 = node.LIZJ;
            if (commentRoot2 != null) {
                str = commentRoot2.LIZIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder2.appendParam("service_id", str);
            eventMapBuilderNewBuilder2.appendParam("action_total_count", node.LJFF + 1);
            String str6 = node.LIZIZ;
            if (str6 == null) {
                str6 = "";
            }
            eventMapBuilderNewBuilder2.appendParam(C0O3W.LIZJ(str6));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_actions", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.actionMode.CommentActionNodeList", "com.ss.android.ugc.aweme.comment.actionMode.CommentActionNodeList", "reportActionOverEvent", "(Lcom/ss/android/ugc/aweme/comment/actionMode/CommentActionNode;)V", "0");
            map2.clear();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAction ");
        sb.append(node.LIZ);
        sb.append('[');
        sb.append(node.LJFF);
        sb.append("]  cid: ");
        Comment comment5 = node.LIZLLL;
        if (comment5 != null) {
            cid = comment5.getCid();
        } else {
            cid = null;
        }
        sb.append(cid);
        sb.append("  aid: ");
        Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(node.LIZJ);
        if (awemeLIZIZ3 != null) {
            aid = awemeLIZIZ3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("  serviceId: ");
        CommentRoot<?> commentRoot3 = node.LIZJ;
        if (commentRoot3 != null) {
            str4 = commentRoot3.LIZIZ;
        }
        sb.append(str4);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(node.LIZ, "panel_dismiss")) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                C1041850d6q c1041850d6q = (C1041850d6q) ((ArrayList) LIZ).get(size);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1041850d6q.LIZ);
                sb2.append('[');
                sb2.append(c1041850d6q.LJFF);
                sb2.append("]--");
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
                size--;
                i2++;
                if (i2 >= 31) {
                    break;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CommentActionChain ");
            sb3.append(strRelease);
            C1053000dOp.LJI(StringBuilderCache.release(sb3));
            ((ArrayList) LIZ).clear();
        }
    }
}
