package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308570BwS extends AbstractC308660Bwb {
    public final DataCenter a;
    public final IRoom b;
    public boolean c;

    public final void Zk1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMatchEnd from: ");
        sb.append(str);
        ALogger.i("DynamicRoomBattleRandomMatchVM", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_show_self_waiting_behavior", MapsKt__MapsKt.mapOf(TuplesKt.to("play_mode", "room_battle"), TuplesKt.to("ringing", Boolean.FALSE)));
        }
        this.c = false;
    }

    public C308570BwS(IRoom iRoom, DataCenter dataCenter) {
        this.a = dataCenter;
        this.b = iRoom;
    }

    public final void Yk1(C0Q39 c0q39, JsonObject updateExtraInfo) {
        String asString;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        boolean asBoolean;
        String asString2;
        DataCenter dataCenter;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(updateExtraInfo, "updateExtraInfo");
        JsonElement jsonElement = updateExtraInfo.get("type");
        if (jsonElement != null && (asString = jsonElement.getAsString()) != null) {
            boolean zBooleanValue3 = false;
            switch (asString.hashCode()) {
                case -1529565272:
                    if (!asString.equals("start_match")) {
                        return;
                    }
                    if (!this.c) {
                        DataCenter dataCenter2 = this.a;
                        if (dataCenter2 != null) {
                            dataCenter2.lambda$put$1("cmd_show_self_waiting_behavior", MapsKt__MapsKt.mapOf(TuplesKt.to("play_mode", "room_battle"), TuplesKt.to("ringing", Boolean.TRUE)));
                        }
                        IconBubbleCommand iconBubbleCommand = new IconBubbleCommand("跨房匹配中", null, C0BP6.LIZ(0, null).toString(), 10, null, null, 1, 14, MapsKt__MapsKt.emptyMap(), 1, null, null, null);
                        DataCenter dataCenter3 = this.a;
                        if (dataCenter3 != null && (bool3 = (Boolean) dataCenter3.get("cmd_multi_scene_game_behavior_shown")) != null) {
                            zBooleanValue = bool3.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        DataCenter dataCenter4 = this.a;
                        if (dataCenter4 != null && (bool2 = (Boolean) dataCenter4.get("cmd_multi_interact_behavior_shown")) != null) {
                            zBooleanValue2 = bool2.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        DataCenter dataCenter5 = this.a;
                        if (dataCenter5 != null && (bool = (Boolean) dataCenter5.get("cmd_multi_room_link_behavior_shown")) != null) {
                            zBooleanValue3 = bool.booleanValue();
                        }
                        if (C309360Bxj.LIZLLL()) {
                            if (zBooleanValue3) {
                                DataCenter dataCenter6 = this.a;
                                if (dataCenter6 != null) {
                                    dataCenter6.lambda$put$1("cmd_show_self_bubble_on_room_link", iconBubbleCommand);
                                }
                            } else {
                                DataCenter dataCenter7 = this.a;
                                if (dataCenter7 != null) {
                                    dataCenter7.lambda$put$1("cmd_show_self_bubble_on_more", iconBubbleCommand);
                                }
                            }
                        } else if (zBooleanValue) {
                            DataCenter dataCenter8 = this.a;
                            if (dataCenter8 != null) {
                                dataCenter8.lambda$put$1("cmd_show_self_bubble_on_scene_game", iconBubbleCommand);
                            }
                        } else if (zBooleanValue2) {
                            DataCenter dataCenter9 = this.a;
                            if (dataCenter9 != null) {
                                dataCenter9.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", iconBubbleCommand);
                            }
                        } else {
                            DataCenter dataCenter10 = this.a;
                            if (dataCenter10 != null) {
                                dataCenter10.lambda$put$1("cmd_show_self_bubble_on_more", iconBubbleCommand);
                            }
                        }
                    }
                    this.c = true;
                    return;
                case -1326754011:
                    if (!asString.equals("result_reply_room_battle")) {
                        return;
                    }
                    break;
                case -563217108:
                    if (!asString.equals("result_cancel_invite_cross_room_link")) {
                        return;
                    }
                    break;
                case -302323862:
                    if (!asString.equals("lifecycle")) {
                        return;
                    }
                    break;
                case -282943616:
                    if (!asString.equals("check_invite_cross_room_link")) {
                        return;
                    }
                    break;
                case -27011313:
                    if (!asString.equals("show_feedback_reply_room_battle")) {
                        return;
                    }
                    break;
                case 645106545:
                    if (!asString.equals("get_match_info")) {
                        return;
                    }
                    JsonElement jsonElement2 = updateExtraInfo.get("isMatching");
                    if (jsonElement2 != null) {
                        asBoolean = jsonElement2.getAsBoolean();
                    } else {
                        asBoolean = false;
                    }
                    JsonElement jsonElement3 = updateExtraInfo.get("operatorUserId");
                    String str = "";
                    if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                        asString2 = "";
                    }
                    this.c = asBoolean;
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                        str = currentUserIdStr;
                    }
                    if ((asBoolean && !Intrinsics.areEqual(str, asString2)) || (dataCenter = this.a) == null) {
                        return;
                    }
                    dataCenter.lambda$put$1("cmd_show_self_waiting_behavior", MapsKt__MapsKt.mapOf(TuplesKt.to("play_mode", "room_battle"), TuplesKt.to("ringing", Boolean.valueOf(asBoolean))));
                    return;
                case 675037128:
                    if (!asString.equals("result_invite_room_battle")) {
                        return;
                    }
                    break;
                case 781465000:
                    if (!asString.equals("result_reply_cross_room_link")) {
                        return;
                    }
                    break;
                case 1277826251:
                    if (!asString.equals("result_invite_cross_room_link")) {
                        return;
                    }
                    break;
                case 1945793889:
                    if (!asString.equals("end_match")) {
                        return;
                    }
                    Zk1("handleLynxCmd");
                    return;
                default:
                    return;
            }
            LinkRoomFightContext.i.getClass();
            InterfaceC308280Bvz interfaceC308280BvzLIZIZ = C308710Bwg.LIZIZ();
            if (interfaceC308280BvzLIZIZ == null) {
                return;
            }
            interfaceC308280BvzLIZIZ.qa(asString, updateExtraInfo, c0q39);
        }
    }
}
