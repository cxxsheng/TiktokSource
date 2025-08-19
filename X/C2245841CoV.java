package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245841CoV {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(SocialInnerPushMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InnerPushMessage message = msg.getMessage();
        if (message != null) {
            return message.getTitle();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String LIZ(SocialInnerPushMessage msg, boolean z) {
        String text;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            String specNoticeType = msg.getSpecNoticeType();
            if (specNoticeType != null) {
                switch (specNoticeType.hashCode()) {
                    case -1268958287:
                        if (specNoticeType.equals("follow")) {
                            return "关注了你";
                        }
                        break;
                    case -1107435254:
                        if (specNoticeType.equals("comment_reply")) {
                            return "评论了你";
                        }
                        break;
                    case 740200230:
                        if (specNoticeType.equals("publication_at")) {
                            return "提到了你";
                        }
                        break;
                    case 899150355:
                        if (specNoticeType.equals("comment_at")) {
                            return "提到了你";
                        }
                        break;
                    case 950398559:
                        if (specNoticeType.equals(UGCMonitor.EVENT_COMMENT)) {
                            return "评论了你";
                        }
                        break;
                }
            }
            InnerPushMessage message = msg.getMessage();
            if (message != null && (text = message.getText()) != null) {
                return text;
            }
        } else {
            String aggrNoticeType = msg.getAggrNoticeType();
            if (aggrNoticeType != null) {
                switch (aggrNoticeType.hashCode()) {
                    case -2026635240:
                        if (aggrNoticeType.equals("followback")) {
                            return "回关了你,快去打个招呼吧👋";
                        }
                        break;
                    case -1268958287:
                        if (aggrNoticeType.equals("follow")) {
                            return "关注了你";
                        }
                        break;
                    case -914629680:
                        if (aggrNoticeType.equals("digg_mention")) {
                            return "点赞了你@Ta的作品";
                        }
                        break;
                    case -250286814:
                        if (aggrNoticeType.equals("digg_recommend")) {
                            return "点赞了你推荐的作品";
                        }
                        break;
                    case -235365105:
                        if (aggrNoticeType.equals("publish")) {
                            return "发布了新作品,快来看看吧";
                        }
                        break;
                    case 3083301:
                        if (aggrNoticeType.equals("digg")) {
                            return "点赞了你";
                        }
                        break;
                    case 91156633:
                        if (aggrNoticeType.equals("new_year_red_packet")) {
                            return "领取了你的视频红包";
                        }
                        break;
                    case 950345194:
                        if (aggrNoticeType.equals("mention")) {
                            return "提到了你";
                        }
                        break;
                    case 950398559:
                        if (aggrNoticeType.equals(UGCMonitor.EVENT_COMMENT)) {
                            return "评论了你";
                        }
                        break;
                }
            }
        }
        return "";
    }
}
