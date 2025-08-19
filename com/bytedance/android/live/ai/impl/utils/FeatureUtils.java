package com.bytedance.android.live.ai.impl.utils;

import X.C04YG;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C266590AQc;
import X.C278430Aow;
import X.C911390ZiQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC912590ZkM;
import X.InterfaceC912620ZkP;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.SpliceLabel;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeatureUtils implements InterfaceC912620ZkP {
    public static String a;

    static {
        InterfaceC912590ZkM featureManager;
        FeatureUtils featureUtils = new FeatureUtils();
        a = "";
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJFF(featureUtils);
        }
    }

    public static JSONObject LJ() throws JSONException {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Long lValueOf;
        Long lValueOf2;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        JSONObject jSONObjectPutOpt = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            try {
                JSONObject jSONObjectPutOpt2 = new JSONObject().putOpt("user_gender", Integer.valueOf(currentUser.getGender())).putOpt("user_city", currentUser.getCity()).putOpt("user_location_city", currentUser.getLocationCity());
                FollowInfo followInfo = currentUser.getFollowInfo();
                if (followInfo != null) {
                    lValueOf = Long.valueOf(followInfo.getFollowerCount());
                } else {
                    lValueOf = null;
                }
                JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("user_fans_count", lValueOf);
                FollowInfo followInfo2 = currentUser.getFollowInfo();
                if (followInfo2 != null) {
                    lValueOf2 = Long.valueOf(followInfo2.getFollowingCount());
                } else {
                    lValueOf2 = null;
                }
                jSONObjectPutOpt = jSONObjectPutOpt3.putOpt("user_follow_count", lValueOf2).putOpt("user_age_range", Integer.valueOf(currentUser.getAgeRange())).putOpt("user_level", Integer.valueOf(currentUser.getLevel())).putOpt("user_privilege_level", Integer.valueOf(currentUser.getPrivilegeLevel())).putOpt("user_create_time", Long.valueOf(currentUser.getCreateTime())).putOpt("user_pay_scores", Long.valueOf(currentUser.getPayScores())).putOpt("user_secret", Integer.valueOf(currentUser.getSecret())).putOpt("user_income_share_percent", Integer.valueOf(currentUser.getIncomeSharePercent())).putOpt("user_watch_duration_month", Integer.valueOf(currentUser.getUserWatchMonth())).putOpt("user_watch_duration_month_valid", Boolean.valueOf(currentUser.getUserWatchMonthValid()));
                return jSONObjectPutOpt;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ut.fea10", "gusfea1", "org/json/JSONException", ProfileManager.VERSION);
                boolean z = C911390ZiQ.LIZ;
                C911390ZiQ.LIZIZ("LAI-FeatureUtils", "get params failed");
            }
        }
        return jSONObjectPutOpt;
    }

    public static Integer LIZ(String packageName) {
        IHostAction iHostActionLJJIFFI;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ == null || (iHostActionLJJIFFI = c1486130ofQ.action()) == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(iHostActionLJJIFFI.getInstalledVersion(packageName));
        Integer numValueOf2 = Integer.valueOf(iHostActionLJJIFFI.getInstalledVersionInCurrentProcess(packageName));
        if (numValueOf != null) {
            if (numValueOf2 != null) {
                return Integer.valueOf(Math.max(numValueOf2.intValue(), numValueOf.intValue()));
            }
            return numValueOf;
        }
        if (numValueOf2 == null) {
            return numValueOf;
        }
        return numValueOf2;
    }

    public static void LIZJ(String reportType) {
        long jDoubleValue;
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        C278430Aow c278430Aow = new SSettingKey<Map<String, ? extends Double>>() { // from class: X.0Aow
            {
                new LinkedHashMap();
                new LinkedHashMap();
                String[] strArr = {"key为触发时机，value为延时秒数；", "触发时机0: 表示aiService 启动时, 1: 表示端智能引擎加载完成时, 2: 开播预览页展现时"};
            }
        };
        if (c278430Aow.getValue().containsKey(reportType)) {
            Double d = c278430Aow.getValue().get(reportType);
            if (d != null) {
                jDoubleValue = (long) d.doubleValue();
            } else {
                jDoubleValue = 5;
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(jDoubleValue * 1000, false, false, AFLambdaS320S0000000_22.get$arr$(154));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0048 A[PHI: r9
      0x0048: PHI (r9v5 int) = (r9v4 int), (r9v1 int), (r9v1 int), (r9v1 int) binds: [B:30:0x0046, B:22:0x0031, B:24:0x0035, B:28:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r10) {
        /*
            if (r10 == 0) goto L6b
            java.lang.String r1 = r10.isEcomCart()
        L6:
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r3 = 1
            if (r0 != 0) goto L1b
            if (r10 == 0) goto L69
            com.bytedance.android.livesdkapi.depend.model.live.RoomCart r0 = r10.roomCart
            if (r0 == 0) goto L69
            int r0 = r0.getShowCartExt()
            if (r0 != r3) goto L69
        L1b:
            r9 = 0
        L1c:
            if (r10 == 0) goto L55
            com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r10.sceneTypeInfo
            if (r0 == 0) goto L67
            boolean r0 = r0.isLife()
            if (r0 != r3) goto L67
            r0 = 1
        L29:
            r7 = 1
            if (r0 != 0) goto L45
            if (r10 == 0) goto L55
            int r0 = r10.businessLive
            if (r0 != r3) goto L48
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r6 = r10.mRoomAuthStatus
            if (r6 == 0) goto L48
            long r4 = r6.commerceCard
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L45
            long r1 = r6.commerceCard
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L48
        L45:
            r9 = 1
            if (r10 == 0) goto L55
        L48:
            long r1 = r10.hasGamePromote
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto L54
            int r0 = r10.isGameRoom()
            if (r0 != r3) goto L55
        L54:
            r9 = 2
        L55:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L66
            boolean r0 = r0.isMultiLinkScene(r10)
            if (r0 != r3) goto L66
            r9 = 3
        L66:
            return r9
        L67:
            r0 = 0
            goto L29
        L69:
            r9 = -1
            goto L1c
        L6b:
            r1 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ai.impl.utils.FeatureUtils.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):int");
    }

    @Override // X.InterfaceC912620ZkP
    public final <T> T getFeature(String name) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        T t2;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "asr_error_msg") && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"client_asr_enable", "asr_live_mode_fit", "asr_output_model_fit", "asr_plugin_version_fit", "asr_model_version_fit", "asr_performance_fit", "anchor_asr_service_enable"});
            if (!((Boolean) featureManager.getFeature("client_asr_lab", Boolean.FALSE)).booleanValue()) {
                Iterator<T> it = listListOf.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (!((Boolean) featureManager.getFeature(str, Boolean.FALSE)).booleanValue()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(" is false");
                            t2 = (T) StringBuilderCache.release(sb);
                            break;
                        }
                    } else {
                        t2 = (T) Unit.INSTANCE;
                        break;
                    }
                }
                if (t2 != null) {
                    return t2;
                }
            }
        }
        return null;
    }

    public static JSONObject LIZLLL(IRoom iRoom) throws JSONException {
        WeakReference<IRoom> weakRoom;
        Long lValueOf;
        String anchorId;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        Integer numValueOf3;
        Integer numValueOf4;
        String city;
        String locationCity;
        String anchorId2;
        Long lValueOf5;
        Long lValueOf6;
        Long lValueOf7;
        Long lValueOf8;
        Long lValueOf9;
        Long lValueOf10;
        Long lValueOf11;
        Long lValueOf12;
        String str;
        Integer numValueOf5;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer numValueOf6;
        Integer numValueOf7;
        Integer numValueOf8;
        Integer numValueOf9;
        Long lValueOf13;
        Long lValueOf14;
        String text;
        Long lValueOf15;
        SpliceLabel spliceLabel;
        C266590AQc authorInfo;
        C266590AQc authorInfo2;
        C266590AQc authorInfo3;
        C266590AQc authorInfo4;
        C266590AQc authorInfo5;
        C266590AQc authorInfo6;
        IBaseUser owner;
        IBaseUser owner2;
        IBaseUser owner3;
        IBaseUser owner4;
        IBaseUser owner5;
        IFollowInfo followInfo;
        IBaseUser owner6;
        IFollowInfo followInfo2;
        IBaseUser owner7;
        IFollowInfo followInfo3;
        IRoomStats stats;
        InterfaceC912590ZkM featureManager;
        String str2;
        InterfaceC1162204Zt<Room> room;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        Long lValueOf16 = null;
        if (iFeatureService != null) {
            weakRoom = iFeatureService.getWeakRoom();
        } else {
            weakRoom = null;
        }
        if (iRoom == null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                iRoom = room.getValue();
            } else {
                iRoom = null;
            }
            if (iRoom == null) {
                if (weakRoom != null) {
                    iRoom = weakRoom.get();
                } else {
                    iRoom = null;
                }
            }
        }
        String str3 = "";
        if (Intrinsics.areEqual(a, "")) {
            IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null && (str2 = (String) featureManager.getFeature("solaria_features_topn_anchors", "")) != null) {
                str3 = str2;
            }
            a = str3;
        }
        try {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("enter_from_merge", LiveRoomEventParamUtils.getLiveRoomEnterFromMerge()).putOpt("enter_method", LiveRoomEventParamUtils.getLiveRoomEnterMethod()).putOpt("enter_room_action_type", LiveRoomEventParamUtils.getLiveRoomActionType());
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getRoomId());
            } else {
                lValueOf = null;
            }
            JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("room_id", lValueOf);
            if (iRoom != null) {
                anchorId = iRoom.getAnchorId();
            } else {
                anchorId = null;
            }
            JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("anchor_id", anchorId);
            if (iRoom != null) {
                numValueOf = Integer.valueOf(iRoom.getUserCount());
            } else {
                numValueOf = null;
            }
            JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("room_user_count", numValueOf);
            if (iRoom != null && (stats = iRoom.getStats()) != null) {
                numValueOf2 = Integer.valueOf(stats.getTotalUser());
            } else {
                numValueOf2 = null;
            }
            JSONObject jSONObjectPutOpt5 = jSONObjectPutOpt4.putOpt("room_total_user_count", numValueOf2);
            if (iRoom != null && (owner7 = iRoom.getOwner()) != null && (followInfo3 = owner7.getFollowInfo()) != null) {
                lValueOf2 = Long.valueOf(followInfo3.getFollowerCount());
            } else {
                lValueOf2 = null;
            }
            JSONObject jSONObjectPutOpt6 = jSONObjectPutOpt5.putOpt("anchor_fans_count", lValueOf2);
            if (iRoom != null && (owner6 = iRoom.getOwner()) != null && (followInfo2 = owner6.getFollowInfo()) != null) {
                lValueOf3 = Long.valueOf(followInfo2.getFollowingCount());
            } else {
                lValueOf3 = null;
            }
            JSONObject jSONObjectPutOpt7 = jSONObjectPutOpt6.putOpt("anchor_follow_count", lValueOf3);
            if (iRoom != null && (owner5 = iRoom.getOwner()) != null && (followInfo = owner5.getFollowInfo()) != null) {
                lValueOf4 = Long.valueOf(followInfo.getFollowStatus());
            } else {
                lValueOf4 = null;
            }
            JSONObject jSONObjectPutOpt8 = jSONObjectPutOpt7.putOpt("follow_status", lValueOf4);
            if (iRoom != null && (owner4 = iRoom.getOwner()) != null) {
                numValueOf3 = Integer.valueOf(owner4.getGender());
            } else {
                numValueOf3 = null;
            }
            JSONObject jSONObjectPutOpt9 = jSONObjectPutOpt8.putOpt("anchor_gender", numValueOf3);
            if (iRoom != null && (owner3 = iRoom.getOwner()) != null) {
                numValueOf4 = Integer.valueOf(owner3.getAgeRange());
            } else {
                numValueOf4 = null;
            }
            JSONObject jSONObjectPutOpt10 = jSONObjectPutOpt9.putOpt("anchor_age_range", numValueOf4);
            if (iRoom != null && (owner2 = iRoom.getOwner()) != null) {
                city = owner2.getCity();
            } else {
                city = null;
            }
            JSONObject jSONObjectPutOpt11 = jSONObjectPutOpt10.putOpt("anchor_city", city);
            if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                locationCity = owner.getLocationCity();
            } else {
                locationCity = null;
            }
            JSONObject jSONObjectPutOpt12 = jSONObjectPutOpt11.putOpt("anchor_location_city", locationCity);
            String str4 = a;
            if (iRoom == null || (anchorId2 = iRoom.getAnchorId()) == null) {
                anchorId2 = "0";
            }
            JSONObject jSONObjectPutOpt13 = jSONObjectPutOpt12.putOpt("is_topn_room", Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) anchorId2, false, 2, (Object) null)));
            if (iRoom instanceof Room) {
                User owner8 = ((Room) iRoom).getOwner();
                if (owner8 != null) {
                    lValueOf5 = Long.valueOf(owner8.getCreateTime());
                } else {
                    lValueOf5 = null;
                }
                JSONObject jSONObjectPutOpt14 = jSONObjectPutOpt13.putOpt("anchor_create_time", lValueOf5);
                User owner9 = ((Room) iRoom).getOwner();
                if (owner9 != null) {
                    lValueOf6 = Long.valueOf(owner9.getModifyTime());
                } else {
                    lValueOf6 = null;
                }
                JSONObject jSONObjectPutOpt15 = jSONObjectPutOpt14.putOpt("anchor_modify_time", lValueOf6);
                User owner10 = ((Room) iRoom).getOwner();
                if (owner10 != null && (authorInfo6 = owner10.getAuthorInfo()) != null) {
                    lValueOf7 = Long.valueOf(authorInfo6.LIZJ);
                } else {
                    lValueOf7 = null;
                }
                JSONObject jSONObjectPutOpt16 = jSONObjectPutOpt15.putOpt("anchor_video_share_count", lValueOf7);
                User owner11 = ((Room) iRoom).getOwner();
                if (owner11 != null && (authorInfo5 = owner11.getAuthorInfo()) != null) {
                    lValueOf8 = Long.valueOf(authorInfo5.LIZ);
                } else {
                    lValueOf8 = null;
                }
                JSONObject jSONObjectPutOpt17 = jSONObjectPutOpt16.putOpt("anchor_video_total_count", lValueOf8);
                User owner12 = ((Room) iRoom).getOwner();
                if (owner12 != null && (authorInfo4 = owner12.getAuthorInfo()) != null) {
                    lValueOf9 = Long.valueOf(authorInfo4.LIZIZ);
                } else {
                    lValueOf9 = null;
                }
                JSONObject jSONObjectPutOpt18 = jSONObjectPutOpt17.putOpt("anchor_video_total_play_count", lValueOf9);
                User owner13 = ((Room) iRoom).getOwner();
                if (owner13 != null && (authorInfo3 = owner13.getAuthorInfo()) != null) {
                    lValueOf10 = Long.valueOf(authorInfo3.LIZLLL);
                } else {
                    lValueOf10 = null;
                }
                JSONObject jSONObjectPutOpt19 = jSONObjectPutOpt18.putOpt("anchor_video_total_series_count", lValueOf10);
                User owner14 = ((Room) iRoom).getOwner();
                if (owner14 != null && (authorInfo2 = owner14.getAuthorInfo()) != null) {
                    lValueOf11 = Long.valueOf(authorInfo2.LJ);
                } else {
                    lValueOf11 = null;
                }
                JSONObject jSONObjectPutOpt20 = jSONObjectPutOpt19.putOpt("anchor_variety_show_play_count", lValueOf11);
                User owner15 = ((Room) iRoom).getOwner();
                if (owner15 != null && (authorInfo = owner15.getAuthorInfo()) != null) {
                    lValueOf12 = Long.valueOf(authorInfo.LJFF);
                } else {
                    lValueOf12 = null;
                }
                JSONObject jSONObjectPutOpt21 = jSONObjectPutOpt20.putOpt("anchor_video_total_favorite_count", lValueOf12).putOpt("room_item_explicit_info", ((Room) iRoom).itemExplicitInfo).putOpt("room_toolbar_status", Integer.valueOf(LIZIZ((Room) iRoom))).putOpt("room_live_mode", ((Room) iRoom).getStreamType().sceneName).putOpt("create_time", Long.valueOf(((Room) iRoom).getCreateTime())).putOpt("status", Integer.valueOf(((Room) iRoom).getStatus())).putOpt(MiPushMessage.KEY_TITLE, ((Room) iRoom).getTitle());
                StreamUrl streamUrl = ((Room) iRoom).getStreamUrl();
                if (streamUrl != null) {
                    str = streamUrl.defaultResolution;
                } else {
                    str = null;
                }
                JSONObject jSONObjectPutOpt22 = jSONObjectPutOpt21.putOpt("default_resolution", str);
                StreamUrl streamUrl2 = ((Room) iRoom).getStreamUrl();
                if (streamUrl2 != null) {
                    numValueOf5 = Integer.valueOf(streamUrl2.streamOrientation);
                } else {
                    numValueOf5 = null;
                }
                JSONObject jSONObjectPutOpt23 = jSONObjectPutOpt22.putOpt("stream_orientation", numValueOf5);
                RoomAuthStatus roomAuthStatus = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus != null) {
                    boolValueOf = Boolean.valueOf(roomAuthStatus.enableChat);
                } else {
                    boolValueOf = null;
                }
                JSONObject jSONObjectPutOpt24 = jSONObjectPutOpt23.putOpt("auth_chat", boolValueOf);
                RoomAuthStatus roomAuthStatus2 = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus2 != null) {
                    boolValueOf2 = Boolean.valueOf(roomAuthStatus2.enableDigg);
                } else {
                    boolValueOf2 = null;
                }
                JSONObject jSONObjectPutOpt25 = jSONObjectPutOpt24.putOpt("auth_digg", boolValueOf2);
                RoomAuthStatus roomAuthStatus3 = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus3 != null) {
                    numValueOf6 = Integer.valueOf(roomAuthStatus3.douPlus);
                } else {
                    numValueOf6 = null;
                }
                JSONObject jSONObjectPutOpt26 = jSONObjectPutOpt25.putOpt("auth_douPlus", numValueOf6);
                RoomAuthStatus roomAuthStatus4 = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus4 != null) {
                    numValueOf7 = Integer.valueOf(roomAuthStatus4.gamePointsPlaying);
                } else {
                    numValueOf7 = null;
                }
                JSONObject jSONObjectPutOpt27 = jSONObjectPutOpt26.putOpt("auth_gamePointsPlaying", numValueOf7);
                RoomAuthStatus roomAuthStatus5 = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus5 != null) {
                    numValueOf8 = Integer.valueOf(roomAuthStatus5.previewChatExpose);
                } else {
                    numValueOf8 = null;
                }
                JSONObject jSONObjectPutOpt28 = jSONObjectPutOpt27.putOpt("auth_previewChatExpose", numValueOf8);
                RoomAuthStatus roomAuthStatus6 = ((Room) iRoom).getRoomAuthStatus();
                if (roomAuthStatus6 != null) {
                    boolean zIsEnableStrokeUpDownGuide = roomAuthStatus6.isEnableStrokeUpDownGuide();
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    numValueOf9 = Integer.valueOf(zIsEnableStrokeUpDownGuide ? 1 : 0);
                } else {
                    numValueOf9 = null;
                }
                JSONObject jSONObjectPutOpt29 = jSONObjectPutOpt28.putOpt("auth_strokeUpDownGuide", numValueOf9).putOpt("like_count", Long.valueOf(((Room) iRoom).diggCount)).putOpt("live_room_mode", Long.valueOf(((Room) iRoom).getLiveRoomMode()));
                LabelInfo labelInfo = ((Room) iRoom).assistLabel;
                if (labelInfo != null) {
                    lValueOf13 = Long.valueOf(labelInfo.getLabelType());
                } else {
                    lValueOf13 = null;
                }
                JSONObject jSONObjectPutOpt30 = jSONObjectPutOpt29.putOpt("assist_label_label_type", lValueOf13);
                LabelInfo labelInfo2 = ((Room) iRoom).assistLabel;
                if (labelInfo2 != null) {
                    lValueOf14 = Long.valueOf(labelInfo2.getDisplayType());
                } else {
                    lValueOf14 = null;
                }
                JSONObject jSONObjectPutOpt31 = jSONObjectPutOpt30.putOpt("assist_label_display_type", lValueOf14);
                LabelInfo labelInfo3 = ((Room) iRoom).assistLabel;
                if (labelInfo3 != null && (spliceLabel = labelInfo3.getSpliceLabel()) != null) {
                    text = spliceLabel.getText();
                } else {
                    text = null;
                }
                JSONObject jSONObjectPutOpt32 = jSONObjectPutOpt31.putOpt("assist_label_splice_label_text", text);
                LabelInfo labelInfo4 = ((Room) iRoom).dynamicLabel;
                if (labelInfo4 != null) {
                    lValueOf15 = Long.valueOf(labelInfo4.getLabelType());
                } else {
                    lValueOf15 = null;
                }
                JSONObject jSONObjectPutOpt33 = jSONObjectPutOpt32.putOpt("dynamic_label_label_type", lValueOf15);
                LabelInfo labelInfo5 = ((Room) iRoom).dynamicLabel;
                if (labelInfo5 != null) {
                    lValueOf16 = Long.valueOf(labelInfo5.getDisplayType());
                }
                jSONObjectPutOpt33.putOpt("dynamic_label_display_type", lValueOf16);
            }
            boolean z = C911390ZiQ.LIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt13);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C911390ZiQ.LIZ("LAI-FeatureUtils", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Intrinsics.checkNotNull(jSONObjectPutOpt13);
            return jSONObjectPutOpt13;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ut.fea10", "grofea1", "org/json/JSONException", ProfileManager.VERSION);
            boolean z2 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("LAI-FeatureUtils", "get params failed");
            return new JSONObject();
        }
    }
}
