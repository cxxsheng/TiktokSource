package X;

import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.lottery.MiniGameLotteryEvent;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1469580oEj extends AbstractC1465370o7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1469580oEj(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public Map<String, String> LJI(HashMap<String, String> map) {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1469660oEr.LJ(getOpenPlatformContext().g, linkedHashMap);
        C1469660oEr.LJFF(linkedHashMap);
        String strLIZJ = C1469660oEr.LIZJ();
        if (strLIZJ != null) {
            linkedHashMap.put("live_enter_from_merge", strLIZJ);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getOpenPlatformContext().c, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
            value = interfaceC1702306eoYl1.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("live_type", C0C7G.LIZ(value));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> LJII(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1469580oEj.LJII(java.lang.String):java.util.Map");
    }

    public final C1469600oEl LJIIIIZZ(MountedMiniGameSource source, String schema, HashMap<String, String> map) {
        String strValueOf;
        String str;
        String strLIZ;
        String strLIZLLL;
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo schemaInfoLIZJ = null;
        if (map != null && (str2 = map.get("schema")) != null) {
            schemaInfoLIZJ = new C1469690oEu(str2).LIZJ();
        }
        if (schemaInfoLIZJ != null) {
            strValueOf = schemaInfoLIZJ.LJ;
            if (strValueOf == "UNINITIALIZED_STRING" || strValueOf == null) {
                strValueOf = String.valueOf(schemaInfoLIZJ.LIZJ(Scene.SCENE_SERVICE));
                schemaInfoLIZJ.LJ = strValueOf;
            }
        } else if (getOpenPlatformContext().LIZLLL()) {
            strValueOf = LaunchParamConstant$Scene.LIZ;
        } else {
            String logExtra = LiveAdLog.inst().getLogExtra();
            Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
            if (logExtra.length() > 0) {
                strValueOf = LaunchParamConstant$Scene.LIZLLL;
            } else {
                strValueOf = LaunchParamConstant$Scene.LIZIZ;
            }
        }
        String logExtra2 = LiveAdLog.inst().getLogExtra();
        Intrinsics.checkNotNullExpressionValue(logExtra2, "getLogExtra(...)");
        if (logExtra2.length() > 0) {
            str = "ad";
        } else {
            str = "live";
        }
        String strLIZ2 = "anchor_game_live_btn";
        if (schemaInfoLIZJ == null || (strLIZ = schemaInfoLIZJ.LIZLLL()) == null) {
            int i = C1469510oEc.LIZ[source.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        strLIZ = "anchor_game_live_btn";
                    } else if (i == 4) {
                        strLIZ = "anchor";
                    } else {
                        strLIZ = C0B1Z.LIZ("mg_detail");
                    }
                } else {
                    strLIZ = C0B1Z.LIZ("mg_card");
                }
            } else {
                strLIZ = C0B1Z.LIZ("mg_link");
            }
        }
        String strLIZJ = C1469660oEr.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (schemaInfoLIZJ != null && (strLIZLLL = schemaInfoLIZJ.LIZLLL()) != null) {
            strLIZ2 = strLIZLLL;
        } else {
            int i2 = C1469510oEc.LIZ[source.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            strLIZ2 = "anchor";
                        } else if (i2 != 5) {
                            strLIZ2 = C0B1Z.LIZ("mg_detail");
                        } else if (schemaInfoLIZJ == null || (strLIZ2 = schemaInfoLIZJ.LIZLLL()) == null) {
                            strLIZ2 = "";
                        }
                    }
                } else {
                    strLIZ2 = C0B1Z.LIZ("mg_card");
                }
            } else {
                strLIZ2 = C0B1Z.LIZ("mg_link");
            }
        }
        return new C1469600oEl(strValueOf, str, strLIZ, "live", strLIZJ, strLIZ2, LJI(map), null, LJII(schema), false, false, null, 15168);
    }

    public final void LJIIIZ(String schema, C1469600oEl launchParams, final Function1<? super String, Unit> function1) {
        String strLJII;
        InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtGl1;
        Map<String, String> value;
        String str;
        InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtGl12;
        Map<String, String> value2;
        String str2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        C1469690oEu c1469690oEu = new C1469690oEu(schema);
        String scene = launchParams.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1469690oEu.LIZ.put(Scene.SCENE_SERVICE, scene);
        String launchFrom = launchParams.LIZIZ;
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        c1469690oEu.LIZIZ("launch_from", launchFrom);
        String location = launchParams.LIZJ;
        Intrinsics.checkNotNullParameter(location, "location");
        c1469690oEu.LIZIZ("location", location);
        c1469690oEu.LIZIZ("entrance_form", launchParams.LIZLLL);
        c1469690oEu.LIZIZ("enter_from_merge", launchParams.LJ);
        c1469690oEu.LIZIZ("enter_position", launchParams.LJFF);
        c1469690oEu.LIZIZ("room_id", String.valueOf(getOpenPlatformContext().f));
        c1469690oEu.LIZIZ("live_enter_method", C1469660oEr.LIZLLL("enter_method"));
        c1469690oEu.LIZIZ("live_action_type", C1469660oEr.LIZLLL("action_type"));
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtGl12 = roomContextLIZLLL.Gl1()) != null && (value2 = interfaceC1162204ZtGl12.getValue()) != null && (str2 = value2.get("enter_from_uid_by_shared")) != null) {
            c1469690oEu.LIZIZ("from_user_id", str2);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtGl1 = roomContextLIZLLL2.Gl1()) != null && (value = interfaceC1162204ZtGl1.getValue()) != null && (str = value.get("chat_type")) != null) {
            c1469690oEu.LIZIZ("chat_type", str);
        }
        for (Map.Entry<String, String> entry : launchParams.LJI.entrySet()) {
            c1469690oEu.LIZIZ(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : launchParams.LJIIIZ.entrySet()) {
            c1469690oEu.LJ(entry2.getKey(), entry2.getValue());
        }
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ == null || (strLJII = schemaInfoLIZJ.LJII()) == null) {
            strLJII = "";
        }
        iHostLiveOpenPlatformLJIJJ.openMiniGame(strLJII, new InterfaceC2350331Gse() { // from class: X.0oDu
            @Override // X.InterfaceC2350331Gse
            public final void onScreenStateChange(int i) {
            }

            @Override // X.InterfaceC2350331Gse
            public final void onAppExit() {
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("exit");
                }
                OpenPlatformContext openPlatformContext = this.LIZ.getOpenPlatformContext();
                Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
                ((MiniGameContext) openPlatformContext).LJIIJJI(MiniGameContext.StopType.ON_GAME_EXIT);
                MiniGameLotteryEvent.LIZ.LIZIZ(this.LIZ.getOpenPlatformContext().b);
            }

            @Override // X.InterfaceC2350331Gse
            public final void LIZIZ(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("fail");
                }
                MiniGameLotteryEvent.LIZ.LIZIZ(this.LIZ.getOpenPlatformContext().b);
            }

            @Override // X.InterfaceC2350331Gse
            public final void LIZ(InterfaceC1459970nzE miniAppInstance) {
                Intrinsics.checkNotNullParameter(miniAppInstance, "miniAppInstance");
                OpenPlatformContext openPlatformContext = this.LIZ.getOpenPlatformContext();
                Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
                ((MiniGameContext) openPlatformContext).LJIIJ(miniAppInstance);
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("success");
                }
                MiniGameLotteryEvent.LIZ(miniAppInstance);
            }
        });
    }
}
