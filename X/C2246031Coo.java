package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "notice 老通道技术侧埋点, push sdk 技术侧埋点已迁移到 aweme-innerpush")
/* renamed from: X.1Coo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246031Coo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(NoticePushMessage noticePushMessage) {
        if (noticePushMessage == null || noticePushMessage.getInAppPushType() == null || noticePushMessage.getSourceType() == null) {
            return;
        }
        String inAppPushType = noticePushMessage.getInAppPushType();
        Intrinsics.checkNotNull(inAppPushType);
        String strLIZ = LIZ(inAppPushType);
        String sourceType = noticePushMessage.getSourceType();
        Intrinsics.checkNotNull(sourceType);
        LJ(strLIZ, sourceType);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LIZ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -314497661) {
            if (iHashCode != 98629247) {
                if (iHashCode != 841524962) {
                    if (iHashCode != 1567) {
                        if (iHashCode != 1568) {
                            switch (iHashCode) {
                                case 49:
                                    if (str.equals(ProfileManager.VERSION)) {
                                        return "follow_back";
                                    }
                                    break;
                                case 50:
                                    if (str.equals("2")) {
                                        return UGCMonitor.EVENT_COMMENT;
                                    }
                                    break;
                                case 51:
                                    if (str.equals("3")) {
                                        return "digg";
                                    }
                                    break;
                                case 52:
                                    if (str.equals("4")) {
                                        return "mention";
                                    }
                                    break;
                                case 53:
                                    if (str.equals("5")) {
                                        return "poi_fence";
                                    }
                                    break;
                                case 54:
                                    if (str.equals("6")) {
                                        return "publish";
                                    }
                                    break;
                                case 55:
                                    if (str.equals("7")) {
                                        return "follow";
                                    }
                                    break;
                                case 56:
                                    if (str.equals("8")) {
                                        return "live";
                                    }
                                    break;
                                case 57:
                                    if (str.equals(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                                        return "forward";
                                    }
                                    break;
                            }
                        } else if (str.equals("11")) {
                            return "direct_invite";
                        }
                    } else if (str.equals("10")) {
                        return "feed_live_share";
                    }
                } else if (str.equals("aggregation")) {
                    return "im_aggregation";
                }
            } else if (str.equals("group")) {
                return "im_group";
            }
        } else if (str.equals("private")) {
            return "im_private";
        }
        return str;
    }

    public static void LJ(String inAppPushType, String sourceType) {
        Intrinsics.checkNotNullParameter(inAppPushType, "inAppPushType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        LIZJ(inAppPushType, sourceType, "arrive", null, null);
    }

    public static void LIZIZ(int i, Message message) {
        String str;
        String str2;
        if (message != null) {
            int conversationType = message.getConversationType();
            if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
                str = "private";
            } else if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
                str = "group";
            } else {
                str = "";
            }
            if (i == 0) {
                str2 = "push";
            } else {
                str2 = "pull";
            }
            LJ(LIZ(str), str2);
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4, Map map) {
        HashMap map2 = new HashMap();
        map2.put("inapp_push_type", str);
        map2.put("source_type", str2);
        map2.put("action_type", str3);
        if (str4 != null) {
            map2.put("business_type", str4);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                map2.put(key, value);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inapp_push", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.InAppPushMobManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.InAppPushMobManager", "reportInAppPush", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        IMLog.LIZIZ("InAppPushMobManager", "reportInAppPush: " + map2);
    }
}
