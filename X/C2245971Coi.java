package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Coi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245971Coi {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String innerPushEnterFrom;
        IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin;
        IIMMainProxy imMainProxy;
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy imMainProxy2;
        IIMXRtcProxy xrtcProxy2;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy == null || (innerPushEnterFrom = proxy.getInnerPushEnterFrom()) == null) {
            innerPushEnterFrom = "others";
        }
        if (Intrinsics.areEqual(innerPushEnterFrom, "others")) {
            if (C1752390vas.LIZJ()) {
                return "live";
            }
            if (C1865790yXm.LJ()) {
                return "chat";
            }
            if (IMProxy.get().getExperimentService().LJJJZ() && (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false)) != null && (imMainProxy = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getImMainProxy()) != null && (xrtcProxy = imMainProxy.getXrtcProxy()) != null && xrtcProxy.LJIIJJI() && (imMainProxy2 = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getImMainProxy()) != null && (xrtcProxy2 = imMainProxy2.getXrtcProxy()) != null && !xrtcProxy2.LIZ()) {
                return "chat_call_detail";
            }
            return innerPushEnterFrom;
        }
        return innerPushEnterFrom;
    }

    public static boolean LIZLLL(NotificationContent notificationContent) {
        Message imMessage;
        BaseContent baseContent;
        if (notificationContent != null && (imMessage = notificationContent.getImMessage()) != null && imMessage.getMsgType() == 1) {
            Message imMessage2 = notificationContent.getImMessage();
            Object contentObj = null;
            if (imMessage2 != null) {
                contentObj = imMessage2.getContentObj();
            }
            if ((contentObj instanceof SystemContent) && (baseContent = (BaseContent) contentObj) != null && baseContent.getType() == 159) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.util.Map r11) {
        /*
            java.lang.String r1 = "s:mentioned_users"
            boolean r0 = r11.containsKey(r1)
            r8 = 0
            if (r0 == 0) goto L88
            java.lang.Object r2 = r11.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L88
            X.0Mdr r0 = X.InterfaceC577330Mds.LIZ
            r0.getClass()
            X.C577320Mdr.LIZ()
            com.bytedance.im.core.client.mi.IIMSdkClient r0 = com.bytedance.ies.im.core.sdk.SDKManager.o
            long r10 = r0.getUid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = ","
            r1.<init>(r0)
            java.util.List r2 = r1.split(r2, r8)
            boolean r0 = r2.isEmpty()
            r9 = 1
            if (r0 != 0) goto L82
            int r0 = r2.size()
            java.util.ListIterator r1 = r2.listIterator(r0)
        L40:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L40
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r2, r0)
        L5c:
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.Object[] r7 = r1.toArray(r0)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r6 = r7.length
            r5 = 0
        L66:
            if (r5 >= r6) goto L88
            r0 = r7[r5]
            long r1 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L73
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L7f
            goto L87
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.no.leg.inn29"
            java.lang.String r2 = "ismenmestr30"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L7f:
            int r5 = r5 + 1
            goto L66
        L82:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L5c
        L87:
            return r9
        L88:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245971Coi.LIZJ(java.util.Map):boolean");
    }

    public static void LJFF(String reason, String trace) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(trace, "trace");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_inner_push_abort_case", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason), TuplesKt.to("trace", trace)), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.InnerPushMobHelper", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.InnerPushMobHelper", "logImInnerPushAbortCase", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(NotificationContent notificationContent, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (notificationContent != null) {
            Integer conversationType = notificationContent.getConversationType();
            int i = IMEnum.ConversationType.SINGLE_CHAT;
            if (conversationType != null && conversationType.intValue() == i) {
                HashMap map = new HashMap();
                map.put("chat_type", "private");
                map.put("action_type", actionType);
                map.put("alert_method", "slide_down");
                C1866710yZG.LJFF("inner_push_button", map);
                return;
            }
            Integer conversationType2 = notificationContent.getConversationType();
            int i2 = IMEnum.ConversationType.GROUP_CHAT;
            if (conversationType2 == null || conversationType2.intValue() != i2) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("chat_type", "group");
            map2.put("action_type", actionType);
            map2.put("alert_method", "slide_down");
            C1866710yZG.LJFF("inner_push_button", map2);
        }
    }

    public static void LJI(Message message, String str, String str2) {
        C2245991Cok c2245991Cok = new C2245991Cok(null, 268435455);
        if (message != null) {
            c2245991Cok.LJIILIIL = str2;
            if (str == null) {
                int conversationType = message.getConversationType();
                if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
                    str = "private";
                } else if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
                    str = "group";
                } else {
                    str = "";
                }
            }
            c2245991Cok.LIZ = str;
        }
        C2245981Coj.LIZIZ("inner_push_reach", c2245991Cok, false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C2245991Cok LIZIZ(NotificationContent notificationContent, String str, String str2) {
        C2246011Com newMessageArriveMetrics;
        boolean z;
        String strLJJJLZIJ;
        Object contentObj;
        BaseContent baseContent;
        Integer numValueOf;
        ApplyCloseFriendCardContent applyCloseFriendCardContent;
        StoryPictureContent storyPictureContent;
        String str3;
        String uuid;
        Map<String, String> localExt;
        boolean z2;
        if (notificationContent != null) {
            newMessageArriveMetrics = notificationContent.getNewMessageArriveMetrics();
        } else {
            newMessageArriveMetrics = null;
        }
        C2245991Cok c2245991Cok = new C2245991Cok(newMessageArriveMetrics, 268173311);
        if (notificationContent != null) {
            String strLIZ = LIZ();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(notificationContent.getConversationId());
            c2245991Cok.LIZIZ = str;
            c2245991Cok.LIZJ = strLIZ;
            c2245991Cok.LJFF = notificationContent.getMessageType();
            c2245991Cok.LJIIJJI = notificationContent.getBaseContent();
            c2245991Cok.LJIIL = notificationContent.getMsgExt();
            c2245991Cok.LIZLLL = str2;
            c2245991Cok.LJIILL = notificationContent.getConversationId();
            c2245991Cok.LJIJJLI = notificationContent.getFromSecUid();
            c2245991Cok.LJIL = notificationContent.getFromUserId();
            c2245991Cok.LJIJJ = notificationContent.getMsgId();
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                z = true;
            } else {
                z = false;
            }
            String str4 = "";
            if (!z) {
                strLJJJLZIJ = "";
            } else {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            }
            c2245991Cok.LJIILLIIL = strLJJJLZIJ;
            if (notificationContent.getType() == 17) {
                c2245991Cok.LJIJI = "close_friends";
            }
            if (notificationContent.getType() == 1) {
                c2245991Cok.LIZ = "aggregate";
                c2245991Cok.LJI = "aggregation";
                Map<String, String> map = c2245991Cok.LJIIL;
                if (map != null && LIZJ(map)) {
                    c2245991Cok.LJI = "group_at";
                }
            } else if (notificationContent.getType() == 6) {
                if (notificationContent.isAssemble()) {
                    c2245991Cok.LIZ = "follow_aggregate";
                } else {
                    c2245991Cok.LIZ = "follow_back";
                }
            } else if (notificationContent.getType() == 12) {
                if (notificationContent.isAssemble()) {
                    c2245991Cok.LIZ = "shuren_follow_back_push_aggregate";
                } else {
                    c2245991Cok.LIZ = "shuren_follow_back";
                }
            } else if (notificationContent.getType() == 8) {
                if (notificationContent.isAssemble()) {
                    c2245991Cok.LIZ = "like_aggregate";
                } else {
                    c2245991Cok.LIZ = "like";
                }
            } else if (notificationContent.getType() == 7) {
                if (notificationContent.isAssemble()) {
                    c2245991Cok.LIZ = "comment_aggregate";
                } else {
                    c2245991Cok.LIZ = UGCMonitor.EVENT_COMMENT;
                }
            } else if (notificationContent.getType() == 11) {
                c2245991Cok.LIZ = "publish";
                c2245991Cok.LJ = notificationContent.getAId();
            } else if (notificationContent.getType() == 13) {
                c2245991Cok.LIZ = UGCMonitor.TYPE_REPOST;
                c2245991Cok.LJ = notificationContent.getAId();
            } else if (notificationContent.getType() == 9) {
                if (notificationContent.isAssemble()) {
                    c2245991Cok.LIZ = "at_aggregate";
                } else {
                    c2245991Cok.LIZ = "at";
                }
            } else if (notificationContent.getType() == 4) {
                c2245991Cok.LIZ = "live";
            } else if (notificationContent.getType() == 14) {
                c2245991Cok.LIZ = "live_hot_video";
            } else if (notificationContent.getType() == 10) {
                String pushType = notificationContent.getPushType();
                if (pushType != null) {
                    int iHashCode = pushType.hashCode();
                    if (iHashCode != 55) {
                        switch (iHashCode) {
                            case 49:
                                if (pushType.equals(ProfileManager.VERSION)) {
                                    c2245991Cok.LIZ = "follow_aggregate";
                                    break;
                                }
                                break;
                            case 50:
                                if (pushType.equals("2")) {
                                    c2245991Cok.LIZ = "comment_aggregate";
                                    break;
                                }
                                break;
                            case 51:
                                if (pushType.equals("3")) {
                                    c2245991Cok.LIZ = "like_aggregate";
                                    break;
                                }
                                break;
                            case 52:
                                if (pushType.equals("4")) {
                                    c2245991Cok.LIZ = "at_aggregate";
                                    break;
                                }
                                break;
                        }
                    } else if (pushType.equals("7")) {
                        c2245991Cok.LIZ = "shuren_follow_back_push_aggregate";
                    }
                }
            } else if (notificationContent.getType() == 100) {
                c2245991Cok.LIZ = "inapp_push";
            } else if (notificationContent.isAssemble()) {
                c2245991Cok.LIZ = "launch_aggregate";
                c2245991Cok.LJI = "aggregation";
                if (c2245991Cok.LJIIJJI instanceof ExchangeAnswerContent) {
                    c2245991Cok.LJI = "exchange_answer";
                }
                Map<String, String> map2 = c2245991Cok.LJIIL;
                if (map2 != null && LIZJ(map2)) {
                    c2245991Cok.LJI = "group_at";
                }
                if (ABIMExchangeLocationSetting.LIZ()) {
                    BaseContent baseContent2 = c2245991Cok.LJIIJJI;
                    if ((baseContent2 instanceof ExchangePictureContent) && (storyPictureContent = (StoryPictureContent) baseContent2) != null && storyPictureContent.isExchangeLocation()) {
                        c2245991Cok.LJI = "exchange_photo";
                    }
                }
                BaseContent baseContent3 = c2245991Cok.LJIIJJI;
                if ((baseContent3 instanceof ApplyCloseFriendCardContent) && (applyCloseFriendCardContent = (ApplyCloseFriendCardContent) baseContent3) != null) {
                    if (applyCloseFriendCardContent.isApplyComplete()) {
                        c2245991Cok.LJI = "close_friends_accepttance";
                    } else {
                        c2245991Cok.LJI = "close_friends_invitation";
                    }
                }
                BaseContent baseContent4 = c2245991Cok.LJIIJJI;
                if (baseContent4 != null && (numValueOf = Integer.valueOf(baseContent4.getType())) != null && (numValueOf.intValue() == 11408 || numValueOf.intValue() == 11407)) {
                    c2245991Cok.LJI = "moment_like";
                }
            } else if (LIZLLL(notificationContent)) {
                c2245991Cok.LIZ = "chat_background";
            } else {
                Integer conversationType = notificationContent.getConversationType();
                int i = IMEnum.ConversationType.SINGLE_CHAT;
                if (conversationType != null && conversationType.intValue() == i) {
                    c2245991Cok.LIZ = "private";
                    Message message = LightCameraInteractiveHelper.LIZ;
                    if (LightCameraInteractiveHelper.LJI(notificationContent.getImMessage())) {
                        c2245991Cok.LJI = "doing_what";
                    }
                    Message imMessage = notificationContent.getImMessage();
                    if (imMessage != null) {
                        contentObj = imMessage.getContentObj();
                    } else {
                        contentObj = null;
                    }
                    if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null && baseContent.getType() == 701) {
                        c2245991Cok.LIZ = "follow_back";
                    }
                } else {
                    Integer conversationType2 = notificationContent.getConversationType();
                    int i2 = IMEnum.ConversationType.GROUP_CHAT;
                    if (conversationType2 != null && conversationType2.intValue() == i2) {
                        c2245991Cok.LIZ = "group";
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(notificationContent.getConversationId());
                        Map<String, String> map3 = c2245991Cok.LJIIL;
                        if (map3 != null && (LIZJ(map3) || (ConversationExtKt.LLLIIIIL(conversationLJII2) && map3.containsKey("s:mentioned_in_collections") && (!TextUtils.isEmpty(map3.get("s:mentioned_in_collections")))))) {
                            c2245991Cok.LJI = "group_at";
                        }
                    } else if (notificationContent.getType() == 17) {
                        if (notificationContent.isAssemble()) {
                            c2245991Cok.LIZ = "close_friends_aggregate";
                        } else {
                            c2245991Cok.LIZ = "close_friends";
                        }
                    }
                }
            }
            Integer num = c2245991Cok.LJFF;
            BaseContent baseContent5 = c2245991Cok.LJIIJJI;
            if (num != null) {
                num.intValue();
                if (baseContent5 != null && (8 == num.intValue() || 77 == num.intValue() || 168 == num.intValue() || 12 == num.intValue() || 110 == num.intValue() || 7 == num.intValue())) {
                    if (baseContent5 instanceof ShareAwemeContent) {
                        if (c2245991Cok.LJIIZILJ == null) {
                            c2245991Cok.LJIIZILJ = new LinkedHashMap();
                        }
                        Map<String, String> map4 = c2245991Cok.LJIIZILJ;
                        if (map4 != null) {
                            String shareId = ((ShareAwemeContent) baseContent5).getShareId();
                            if (shareId == null) {
                                shareId = "";
                            }
                            map4.put("share_id", shareId);
                        }
                    } else if (baseContent5 instanceof ImBulletViewContent) {
                        if (c2245991Cok.LJIIZILJ == null) {
                            c2245991Cok.LJIIZILJ = new LinkedHashMap();
                        }
                        Map<String, String> map5 = c2245991Cok.LJIIZILJ;
                        if (map5 != null) {
                            String shareId2 = ((ImBulletViewContent) baseContent5).getShareId();
                            if (shareId2 == null) {
                                shareId2 = "";
                            }
                            map5.put("share_id", shareId2);
                        }
                    } else if (baseContent5 instanceof TextContent) {
                        if (c2245991Cok.LJIIZILJ == null) {
                            c2245991Cok.LJIIZILJ = new LinkedHashMap();
                        }
                        Map<String, String> map6 = c2245991Cok.LJIIZILJ;
                        if (map6 != null) {
                            String shareId3 = ((TextContent) baseContent5).getShareId();
                            if (shareId3 == null) {
                                shareId3 = "";
                            }
                            map6.put("share_id", shareId3);
                        }
                    }
                }
            }
            if (notificationContent.getType() == 6 || notificationContent.getType() == 12) {
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("params_for_activity", "ug_activity"));
                Map<String, String> map7 = c2245991Cok.LJIIZILJ;
                if (map7 != null) {
                    mapMutableMapOf.putAll(map7);
                }
                c2245991Cok.LJIIZILJ = mapMutableMapOf;
            }
            c2245991Cok.LJJ = notificationContent.getLikeReplyStr();
            c2245991Cok.LJJI = "other";
            Message imMessage2 = notificationContent.getImMessage();
            if (imMessage2 != null && imMessage2.isBeenMentionedAnyway()) {
                c2245991Cok.LJJI = "at_by_others";
            } else {
                if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null) {
                    str3 = localExt.get("a:s_un_read_group_owner_msg");
                } else {
                    str3 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str3)) {
                    Message imMessage3 = notificationContent.getImMessage();
                    if (imMessage3 != null) {
                        uuid = imMessage3.getUuid();
                    } else {
                        uuid = null;
                    }
                    if (Intrinsics.areEqual(uuid, str3)) {
                        c2245991Cok.LJJI = "unread_group_owner_msg";
                    }
                }
            }
            if (conversationLJII != null && conversationLJII.isMute() && ConversationExtKt.LLILIL(conversationLJII)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c2245991Cok.LJJIFFI = z2;
            c2245991Cok.LJJII = ConversationExtKt.LJJJJ(conversationLJII);
            if (ConversationExtKt.LLJJ(conversationLJII)) {
                str4 = "social_group";
            } else if (ConversationExtKt.LLILZ(conversationLJII)) {
                str4 = "public_group";
            }
            c2245991Cok.LJJIII = str4;
        }
        return c2245991Cok;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0268, code lost:
    
        if (r17.equals("click_text") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0224, code lost:
    
        if (r17.equals("click") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0226, code lost:
    
        r7 = "click";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r16, java.lang.String r17, java.util.Map r18, boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245971Coi.LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent, java.lang.String, java.util.Map, boolean):void");
    }

    public static void LJ(String str, String str2, C2246131Coy c2246131Coy, String str3, boolean z) {
        Integer numValueOf;
        String string;
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "InnerPushMobHelper-logComment";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam2);
        if (iMUserLJJIFFI != null) {
            numValueOf = Integer.valueOf(iMUserLJJIFFI.getFollowStatus());
        } else {
            numValueOf = null;
        }
        String strLIZ = LIZ();
        if (numValueOf == null || (string = numValueOf.toString()) == null) {
            string = "";
        }
        String str4 = c2246131Coy.LJII;
        String str5 = c2246131Coy.LIZ;
        String str6 = c2246131Coy.LJIIIIZZ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", "inner_push_fast_reply");
        c1849320y7D.LJJIFFI("enter_from", strLIZ);
        c1849320y7D.LJJIFFI("relation_tag", string);
        c1849320y7D.LJJIFFI("author_id", "");
        PlatformAbility.LIZIZ.getAwemeComment().LJIIJJI();
        c1849320y7D.LJJIFFI("parent_comment_id", str6);
        c1849320y7D.LJJIFFI("group_id", str5);
        if (z) {
            c1849320y7D.LJJIFFI("reply_comment_id", str4);
            c1849320y7D.LJJIFFI("reply_uid", str);
        }
        C1866710yZG.LJFF(str3, c1849320y7D.builder());
    }
}
