package com.bytedance.android.live.openplatform.impl.minigameanchor.jsb;

import X.AbstractC1465370o7w;
import X.C07Y1;
import X.C1430680nDz;
import X.C1461850o2G;
import X.C1461860o2H;
import X.C1461910o2M;
import X.C1467430oBG;
import X.C1467610oBY;
import X.C1467750oBm;
import X.C1467830oBu;
import X.C1635900sYz;
import X.C17R1;
import X.C21071617Rf;
import X.C268930AZc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1476180oPN;
import X.InterfaceC1616790s4A;
import Y.ADListenerS714S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MiniGameCommonJsbContextService extends AbstractC1465370o7w {
    public HybridDialog a;
    public Activity b;

    public static boolean LJIIIIZZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162204ZtDl1 = c1461850o2GLIZ.dl1()) != null) {
            return interfaceC1162204ZtDl1.getValue().booleanValue();
        }
        return false;
    }

    public final void LJI() {
        Context context;
        HybridDialog hybridDialog = this.a;
        if (hybridDialog != null) {
            context = hybridDialog.getContext();
        } else {
            context = null;
        }
        if (C1467610oBY.LIZIZ(context)) {
            HybridDialog hybridDialog2 = this.a;
            if (hybridDialog2 != null) {
                hybridDialog2.dismiss();
            }
            this.a = null;
        }
    }

    public final void LJII() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Activity activity = this.b;
        if (activity != null) {
            activity.finish();
        }
        this.b = null;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162204ZtDl1 = c1461850o2GLIZ.dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameCommonJsbContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void LJIIJ(Context context, JSONObject jSONObject) {
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        C1467750oBm value;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(context, "context");
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            if (jSONObject == null) {
                jSONObject = null;
            } else {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openLynxPanel in game: ");
                    sb.append(LJIIIIZZ());
                    C268930AZc.LIZJ("MiniGameCommonJsbContextService", StringBuilderCache.release(sb));
                    if (LJIIIIZZ() && (context instanceof Activity)) {
                        this.b = (Activity) context;
                        jSONObject.optBoolean("is_landscape");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min61.js.MiniGameCommonJsbContextService", "openLynxPanel", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(jSONObject);
            String strLIZJ = C1467430oBG.LIZ.getValue().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "sslocal://webcast_lynxview/?url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fmicro_game%2Flynx%2Funiversal%2Fmicro_game_lynx_universal_webcast%2Fpages%2Fgame_joystick%2Ftemplate.js&use_xbridge3=1&use_bullet_container=1&disable_swipe=0&width_percent=100&mix_container_type=annie&containerKey=annie_x_live&engine_type=new&pad_adapter=width_percent&bdhm_bid=ies_game_hybrid&pad_use_phone_size=1&hide_status_bar=1&pid=game_joystick&type=popup&gravity=bottom&enable_prefetch=1&force_show_top=1&landscape_custom_gravity=0&margin_right=0&margin_bottom=0";
            }
            C07Y1 c07y1 = new C07Y1(strLIZJ);
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), value);
            if (json == null) {
                json = "";
            }
            c07y1.LIZIZ("micro_game_info", json);
            c07y1.LIZIZ("room_id", String.valueOf(getOpenPlatformContext().f));
            Room room = getOpenPlatformContext().g;
            if (room == null || (currentUserIdStr = room.getOwnerUserIdString()) == null) {
                currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            }
            c07y1.LIZIZ("anchor_id", currentUserIdStr);
            this.a = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialogWithListener(context, c07y1.LIZJ(), new CommonLifecycle() { // from class: X.0oBZ
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view, String str, String str2) {
                    super.onLoadFail(view, str, str2);
                    this.LIZ.LJI();
                    this.LIZ.LJII();
                }
            }, new ADListenerS714S0100000_30(this, 19));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIIZ(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        JsonElement jsonElement;
        String asString;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        String taskId;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        C1467750oBm value2;
        String asString2;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl12;
        JsonElement jsonElement2;
        String asString3;
        Object obj;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        InterfaceC1476180oPN value3;
        LotteryState state;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AGj0;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        String asString4 = null;
        Boolean boolValueOf = null;
        value = null;
        Boolean value4 = null;
        switch (method.hashCode()) {
            case 157843871:
                if (method.equals("openLottery") && (jsonElement2 = param.get(MiPushMessage.KEY_EXTRA)) != null && (asString3 = jsonElement2.getAsString()) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(asString3);
                        String strOptString = jSONObject.optString("lottery_gift_url");
                        Intrinsics.checkNotNull(strOptString);
                        StringsKt__StringsKt.isBlank(strOptString);
                        C17R1 c17r1LJFF = C1635900sYz.LJFF();
                        if (c17r1LJFF != null && (interfaceC1162704ZyVH0 = c17r1LJFF.VH0()) != null && (value3 = interfaceC1162704ZyVH0.getValue()) != null && (state = value3.getState()) != null && !C21071617Rf.LIZIZ(state)) {
                            C17R1 c17r1LJFF2 = C1635900sYz.LJFF();
                            if (c17r1LJFF2 != null && (interfaceC1616790s4AGj0 = c17r1LJFF2.gj0()) != null) {
                                interfaceC1616790s4AGj0.LIZ(Unit.INSTANCE);
                            }
                        } else {
                            ILiveService liveService = TTLiveService.getLiveService();
                            if (liveService != null) {
                                Context context = this.b;
                                if (context == null) {
                                    context = getOpenPlatformContext().b;
                                }
                                boolValueOf = Boolean.valueOf(liveService.handleSchema(context, Uri.parse(strOptString)));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open minigame lottery schema: ");
                            sb.append(boolValueOf);
                            C268930AZc.LIZJ("MiniGameCommonJsbContextService", StringBuilderCache.release(sb));
                        }
                        Result.m1866constructorimpl(jSONObject);
                        obj = jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min61.js.MiniGameCommonJsbContextService", "handleCommonJSBInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj = objCreateFailure;
                    }
                    Result.m1865boximpl(obj);
                    break;
                }
                break;
            case 595377332:
                if (method.equals("getPanelSettingStatus") && function1 != null) {
                    JsonObject jsonObject = new JsonObject();
                    C1461850o2G.o.getClass();
                    C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl12 = c1461850o2GLIZ.bl1()) != null) {
                        value4 = interfaceC1162204ZtBl12.getValue();
                    }
                    jsonObject.addProperty("camera_status", value4);
                    jsonObject.addProperty("explain_status", Boolean.valueOf(((AnchorExplainCardContextService) getOpenPlatformContext().LIZIZ(AnchorExplainCardContextService.class)).b));
                    C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ2 != null && (interfaceC1162204ZtFl1 = c1461850o2GLIZ2.fl1()) != null) {
                        zBooleanValue = interfaceC1162204ZtFl1.getValue().booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    jsonObject.addProperty("show_switch_button", Boolean.valueOf(zBooleanValue));
                    jsonObject.addProperty("show_camera_button", C1461860o2H.LIZ.getValue());
                    jsonObject.addProperty("is_casting", Boolean.valueOf(((LiveMgCastContextService) getOpenPlatformContext().LIZIZ(LiveMgCastContextService.class)).LJIIIIZZ()));
                    function1.invoke(jsonObject);
                    break;
                }
                break;
            case 1019240161:
                if (method.equals("openLynxDetailPage")) {
                    C1461850o2G.o.getClass();
                    C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ3 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ3.al1()) != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
                        try {
                            JsonElement jsonElement3 = param.get(MiPushMessage.KEY_EXTRA);
                            if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                                asString2 = "";
                            }
                            JSONObject jSONObject2 = new JSONObject(asString2);
                            LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) getOpenPlatformContext().LIZIZ(LiveMgMountContextService.class);
                            Context context2 = this.b;
                            if (context2 == null) {
                                context2 = getOpenPlatformContext().b;
                            }
                            LiveMgMountContextService.LJIIJJI(liveMgMountContextService, context2, value2, jSONObject2, null, 24);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min61.js.MiniGameCommonJsbContextService", "handleCommonJSBInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            return;
                        }
                    }
                }
                break;
            case 1111778759:
                if (method.equals("operateSettings") && (jsonElement = param.get("item")) != null && (asString = jsonElement.getAsString()) != null) {
                    JsonElement jsonElement4 = param.get("action");
                    if (jsonElement4 != null) {
                        asString4 = jsonElement4.getAsString();
                    }
                    boolean zAreEqual = Intrinsics.areEqual("open", asString4);
                    if (Intrinsics.areEqual(asString, "explain")) {
                        AnchorExplainCardContextService anchorExplainCardContextService = (AnchorExplainCardContextService) getOpenPlatformContext().LIZIZ(AnchorExplainCardContextService.class);
                        if (zAreEqual) {
                            C1461850o2G.o.getClass();
                            C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
                            if (c1461850o2GLIZ4 != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ4.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (taskId = value.getTaskId()) != null) {
                                anchorExplainCardContextService.LJII(taskId, new ALambdaS890S0100000_6(function1, (Function1<? super RoomCreateInfo, Unit>) 523));
                                break;
                            }
                        } else {
                            anchorExplainCardContextService.LJI(new ALambdaS890S0100000_6(function1, (Function1<? super RoomCreateInfo, Unit>) 524));
                            break;
                        }
                    } else if (Intrinsics.areEqual(asString, "camera")) {
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ5 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ5 != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ5.bl1()) != null) {
                            interfaceC1162204ZtBl1.setValue(Boolean.valueOf(zAreEqual));
                        }
                        if (function1 != null) {
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.addProperty("success", Boolean.TRUE);
                            jsonObject2.addProperty("current_status", Boolean.valueOf(zAreEqual));
                            function1.invoke(jsonObject2);
                        }
                        LJI();
                        break;
                    }
                }
                break;
            case 1967609240:
                if (method.equals("clickExitButton")) {
                    Context context3 = this.b;
                    if (context3 == null) {
                        context3 = getOpenPlatformContext().b;
                    }
                    C1467610oBY.LIZJ(context3, getOpenPlatformContext(), new ALambdaS555S0200000_30(this, (MiniGameCommonJsbContextService) function1, (Function1<? super JsonObject, Unit>) 90));
                    break;
                }
                break;
            case 1991156014:
                if (method.equals("clickSwitchButton")) {
                    if (LJIIIIZZ()) {
                        C1461850o2G.o.getClass();
                        C1461850o2G c1461850o2GLIZ6 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ6 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ6.l.LIZ(c1461850o2GLIZ6, C1461850o2G.p[9])) != null) {
                            interfaceC1162304Zu.setValue(Boolean.TRUE);
                        }
                        ((C1467830oBu) getOpenPlatformContext().LIZIZ(C1467830oBu.class)).LJII(null, "command_close_minigame");
                    } else {
                        RxBus.LIZJ().LIZ(new C1430680nDz(CollectionsKt__CollectionsKt.emptyList()));
                    }
                    LJI();
                    break;
                }
                break;
        }
    }
}
