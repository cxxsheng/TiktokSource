package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.experiment.CommentAnchorNewArchSetting;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0dbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060760dbL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CommonAnchorStruct commonAnchorStruct, boolean z, int i) {
        List<AnchorSceneInfo> list;
        Object next;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        if ((i & 2) != 0) {
            z = false;
        }
        if (!((Boolean) CommentAnchorNewArchSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Integer numValueOf = null;
        if (commonAnchorStruct != null && (list = commonAnchorStruct.anchorSceneInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorSceneInfo) next).sceneType == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
            if (anchorSceneInfo != null && anchorSceneInfo.isShow) {
                if (commonAnchorStruct != null) {
                    commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
                } else {
                    commonAnchorBasicInfoStruct = null;
                }
                C1060790dbO c1060790dbOLIZ = C21625319dQ.LIZ(commonAnchorBasicInfoStruct);
                if (z && !c1060790dbOLIZ.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentAnchor:Show failed, reason:");
                    sb.append(c1060790dbOLIZ.LIZIZ.getValue());
                    sb.append(", aid:");
                    sb.append((String) null);
                    sb.append(", time:");
                    sb.append(System.currentTimeMillis());
                    C1053000dOp.LJFF(StringBuilderCache.release(sb));
                    String value = c1060790dbOLIZ.LIZIZ.getValue();
                    if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null) {
                        numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct2.type);
                    }
                    String strValueOf = String.valueOf(numValueOf);
                    List<String> list2 = C1060750dbK.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("function_module", "comment_header_template_anchor_not_show");
                    eventMapBuilderNewBuilder.appendParam("error_msg", value);
                    eventMapBuilderNewBuilder.appendParam("anchor_type_real", strValueOf);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("track_abnormal_case", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentAnchorStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentAnchorStatistics", "mobAnchorNotShow", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
                return c1060790dbOLIZ.LIZ;
            }
        }
        if (!z) {
            return false;
        }
        C1053000dOp.LJI("CommentAnchor:Show failed, reason: can not show in comment");
        return false;
    }
}
