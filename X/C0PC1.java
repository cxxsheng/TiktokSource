package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PC1, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PC1 extends C0PA6 {
    public static final /* synthetic */ int LIZIZ = 0;

    public static C0PC9 LIZ(C0PC8 changeActionCall, C0C8G c0c8g) {
        InterfaceC299080Bh9 interfaceC299080Bh9DD;
        long id;
        int asInt;
        int asInt2;
        long asLong;
        InterfaceC299080Bh9 interfaceC299080Bh9DD2;
        long id2;
        long asLong2;
        long asLong3;
        InterfaceC299080Bh9 interfaceC299080Bh9DD3;
        long id3;
        String asString;
        String asString2;
        InterfaceC299080Bh9 interfaceC299080Bh9DD4;
        long id4;
        String asString3;
        InterfaceC299080Bh9 interfaceC299080Bh9DD5;
        String asString4;
        Intrinsics.checkNotNullParameter(changeActionCall, "changeActionCall");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeGuestLinkChangeCall, callScene=");
        sb.append(changeActionCall.LIZ());
        sb.append(" changeAction=");
        sb.append(changeActionCall.LIZIZ());
        ALogger.d("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb));
        String asString5 = null;
        if (changeActionCall.LIZ() != MultiLinkHybLinkCallScene.GuestLinkControl && !(changeActionCall.LIZIZ() instanceof MultiLinkHybGuestLinkChangeAction)) {
            ALogger.i("HybLinkManager-GuestLinkChangeRoute", "routeGuestLinkChangeCall but not match");
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        C0PC6 c0pc6LIZIZ = changeActionCall.LIZIZ();
        boolean asBoolean = true;
        if (c0pc6LIZIZ == MultiLinkHybGuestLinkChangeAction.OwnerJoinChannel) {
            try {
                JsonObject jsonObjectLIZJ = changeActionCall.LIZJ();
                if (jsonObjectLIZJ.has("room_id") && jsonObjectLIZJ.has("rtc_ext_info")) {
                    if (c0c8g != null && (interfaceC299080Bh9DD = c0c8g.DD()) != null) {
                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom != null) {
                            id = currentRoom.getId();
                        } else {
                            id = 0;
                        }
                        long asLong4 = jsonObjectLIZJ.get("room_id").getAsLong();
                        JsonElement jsonElement = jsonObjectLIZJ.get("link_type");
                        if (jsonElement != null) {
                            asInt = jsonElement.getAsInt();
                        } else {
                            asInt = 0;
                        }
                        JsonElement jsonElement2 = jsonObjectLIZJ.get("video_capture_device");
                        if (jsonElement2 != null) {
                            asInt2 = jsonElement2.getAsInt();
                        } else {
                            asInt2 = 0;
                        }
                        String asString6 = jsonObjectLIZJ.get("rtc_ext_info").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                        JsonElement jsonElement3 = jsonObjectLIZJ.get("live_core_info");
                        if (jsonElement3 != null) {
                            asString5 = jsonElement3.getAsString();
                        }
                        JsonElement jsonElement4 = jsonObjectLIZJ.get("call_duration");
                        if (jsonElement4 != null) {
                            asLong = jsonElement4.getAsLong();
                        } else {
                            asLong = 0;
                        }
                        JsonElement jsonElement5 = jsonObjectLIZJ.get("need_check_per");
                        if (jsonElement5 != null) {
                            asBoolean = jsonElement5.getAsBoolean();
                        }
                        interfaceC299080Bh9DD.LJFF(id, asLong4, asInt, asInt2, asString6, asString5, asLong, asBoolean);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("routeGuestLinkChangeCall OwnerJoinChannel param channel_id=");
                    sb2.append(jsonObjectLIZJ.has("room_id"));
                    sb2.append(" rtc_ext_info=");
                    sb2.append(jsonObjectLIZJ.has("rtc_ext_info"));
                    sb2.append(' ');
                    ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb2));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.upd.mul15", "rouguelinchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("routeGuestLinkChangeCall OwnerJoinChannel param json parse failed ==> ");
                sb3.append(e.getMessage());
                ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb3));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.GuestLinkControl, MultiLinkHybGuestLinkChangeAction.OwnerJoinChannel, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybGuestLinkChangeAction.OnlookerEnterChannel) {
            try {
                JsonObject jsonObjectLIZJ2 = changeActionCall.LIZJ();
                if (jsonObjectLIZJ2.has("to_channel_id")) {
                    if (c0c8g != null && (interfaceC299080Bh9DD2 = c0c8g.DD()) != null) {
                        Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom2 != null) {
                            id2 = currentRoom2.getId();
                        } else {
                            id2 = 0;
                        }
                        JsonElement jsonElement6 = jsonObjectLIZJ2.get("cur_channel_id");
                        if (jsonElement6 != null) {
                            asLong2 = jsonElement6.getAsLong();
                        } else {
                            asLong2 = 0;
                        }
                        long asLong5 = jsonObjectLIZJ2.get("to_channel_id").getAsLong();
                        JsonElement jsonElement7 = jsonObjectLIZJ2.get("enter_type");
                        if (jsonElement7 != null) {
                            asLong3 = jsonElement7.getAsLong();
                        } else {
                            asLong3 = 3;
                        }
                        interfaceC299080Bh9DD2.enterChannel(id2, asLong2, asLong5, asLong3);
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("routeGuestLinkChangeCall OnlookerEnterChannel param to_channel=");
                    sb4.append(jsonObjectLIZJ2.has("to_channel_id"));
                    sb4.append(' ');
                    ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb4));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.man.dy.upd.mul15", "rouguelinchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("routeGuestLinkChangeCall OnlookerEnterChannel param json parse failed ==> ");
                sb5.append(e2.getMessage());
                ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb5));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.GuestLinkControl, MultiLinkHybGuestLinkChangeAction.OnlookerEnterChannel, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybGuestLinkChangeAction.OwnerFinishChannel) {
            try {
                JsonObject jsonObjectLIZJ3 = changeActionCall.LIZJ();
                if (jsonObjectLIZJ3.has("room_id")) {
                    if (c0c8g != null && (interfaceC299080Bh9DD3 = c0c8g.DD()) != null) {
                        Room currentRoom3 = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom3 != null) {
                            id3 = currentRoom3.getId();
                        } else {
                            id3 = 0;
                        }
                        long asLong6 = jsonObjectLIZJ3.get("room_id").getAsLong();
                        JsonElement jsonElement8 = jsonObjectLIZJ3.get("source");
                        if (jsonElement8 == null || (asString = jsonElement8.getAsString()) == null) {
                            asString = "";
                        }
                        JsonElement jsonElement9 = jsonObjectLIZJ3.get("request_source");
                        if (jsonElement9 == null || (asString2 = jsonElement9.getAsString()) == null) {
                            asString2 = "";
                        }
                        JsonElement jsonElement10 = jsonObjectLIZJ3.get("need_send_finish_req");
                        if (jsonElement10 != null) {
                            asBoolean = jsonElement10.getAsBoolean();
                        }
                        interfaceC299080Bh9DD3.LJI(id3, asLong6, asString, asString2, asBoolean);
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("routeGuestLinkChangeCall OwnerFinishChannel param channel_id=");
                    sb6.append(jsonObjectLIZJ3.has("room_id"));
                    sb6.append(' ');
                    ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb6));
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.man.dy.upd.mul15", "rouguelinchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("routeGuestLinkChangeCall OwnerFinishChannel param json parse failed ==> ");
                sb7.append(e3.getMessage());
                ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb7));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.GuestLinkControl, MultiLinkHybGuestLinkChangeAction.OwnerFinishChannel, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybGuestLinkChangeAction.OnlookerLeaveChannel) {
            try {
                JsonObject jsonObjectLIZJ4 = changeActionCall.LIZJ();
                if (jsonObjectLIZJ4.has("room_id")) {
                    if (c0c8g != null && (interfaceC299080Bh9DD4 = c0c8g.DD()) != null) {
                        Room currentRoom4 = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom4 != null) {
                            id4 = currentRoom4.getId();
                        } else {
                            id4 = 0;
                        }
                        long asLong7 = jsonObjectLIZJ4.get("room_id").getAsLong();
                        JsonElement jsonElement11 = jsonObjectLIZJ4.get("source");
                        if (jsonElement11 == null || (asString3 = jsonElement11.getAsString()) == null) {
                            asString3 = "";
                        }
                        JsonElement jsonElement12 = jsonObjectLIZJ4.get("need_send_finish_req");
                        if (jsonElement12 != null) {
                            asBoolean = jsonElement12.getAsBoolean();
                        }
                        interfaceC299080Bh9DD4.LJIIJJI(id4, asLong7, asString3, asBoolean);
                    }
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("routeGuestLinkChangeCall OnlookerLeaveChannel param channel_id=");
                    sb8.append(jsonObjectLIZJ4.has("room_id"));
                    sb8.append(' ');
                    ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb8));
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.man.dy.upd.mul15", "rouguelinchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("routeGuestLinkChangeCall OnlookerLeaveChannel param json parse failed ==> ");
                sb9.append(e4.getMessage());
                ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb9));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.GuestLinkControl, MultiLinkHybGuestLinkChangeAction.OnlookerLeaveChannel, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybGuestLinkChangeAction.ReleaseRtcEngine) {
            try {
                JsonObject jsonObjectLIZJ5 = changeActionCall.LIZJ();
                if (c0c8g != null && (interfaceC299080Bh9DD5 = c0c8g.DD()) != null) {
                    JsonElement jsonElement13 = jsonObjectLIZJ5.get("source");
                    if (jsonElement13 == null || (asString4 = jsonElement13.getAsString()) == null) {
                        asString4 = "";
                    }
                    interfaceC299080Bh9DD5.LJIILIIL(asString4);
                }
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.man.dy.upd.mul15", "rouguelinchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("routeGuestLinkChangeCall ReleaseRtcEngine param json parse failed ==> ");
                sb10.append(e5.getMessage());
                ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb10));
            }
            return new C0PC9(true, MultiLinkHybLinkCallScene.GuestLinkControl, MultiLinkHybGuestLinkChangeAction.ReleaseRtcEngine, jsonObject);
        }
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("routeGuestLinkChangeCall unknown updateAction ");
        sb11.append(changeActionCall.LIZIZ());
        ALogger.i("HybLinkManager-GuestLinkChangeRoute", StringBuilderCache.release(sb11));
        return null;
    }
}
