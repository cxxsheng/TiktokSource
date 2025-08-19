package com.bytedance.android.live.liveinteract.videotalk.utils.panel;

import O.O;
import X.C0B3X;
import X.C0BTK;
import X.C0C3E;
import X.C0C3F;
import X.C0C3I;
import X.C0C3W;
import X.C0E5W;
import X.C292570BSa;
import X.C297690Beu;
import X.C309430Bxq;
import X.C312210C5o;
import X.C313420CAf;
import X.C442650HHg;
import X.C466901l2;
import X.InterfaceC271200AdH;
import X.InterfaceC309910Byc;
import Y.ACallableS393S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkLynxSettingPanelActionHandler {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(155));

    public static JsonObject LIZ(JsonObject jsonObject) {
        if (jsonObject.has("local_data")) {
            try {
                JsonObject jsonObject2 = new JsonObject();
                Application applicationLIZ = C442650HHg.LIZ();
                ExecutorService executorService = C297690Beu.LIZ;
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationLIZ, "js_kv_methods_20191113", 0);
                JsonArray asJsonArray = jsonObject.get("local_data").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    String asString = it.next().getAsString();
                    jsonObject2.addProperty(asString, sharedPreferences.getString(asString, ""));
                }
                return jsonObject2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ut.pa.mul13", "glocsto2floc", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.w("LynxSettingPanelHandler", "handleLinkLynxPanelJsbGetAction call local_data not array");
                return null;
            }
        }
        return null;
    }

    public static JsonObject LIZIZ(JsonObject jsonObject) {
        if (jsonObject.has("setting_list")) {
            try {
                JsonObject jsonObject2 = new JsonObject();
                JsonArray asJsonArray = jsonObject.get("setting_list").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getAsString());
                }
                Iterator it2 = ((ArrayList) C466901l2.LIZIZ(arrayList)).iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    jsonObject2.add((String) pair.getFirst(), (JsonElement) pair.getSecond());
                }
                return jsonObject2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ut.pa.mul13", "gsetrecfloc", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.w("LynxSettingPanelHandler", O.C("getSettingRecordFromLocal call fail ", e.getMessage()));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(String panelType, String callType, JsonObject extraData, C0C3W updateCallback, DataCenter dataCenter) {
        String asString;
        JsonObject asJsonObject;
        InterfaceC271200AdH commonService;
        UpdateLinkmicStatusResultModel.Code code;
        UpdateLinkmicStatusResultModel.Code code2;
        String asString2;
        String asString3;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSettingLynxPanelAction call panelType=");
        sb.append(panelType);
        sb.append(" callType=");
        sb.append(callType);
        sb.append(" extraData=");
        sb.append(extraData);
        ALogger.i("LynxSettingPanelHandler", StringBuilderCache.release(sb));
        switch (callType.hashCode()) {
            case -870575074:
                if (callType.equals("setting_panel_click")) {
                    JsonElement jsonElement = extraData.get("action_type");
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    JsonElement jsonElement2 = extraData.get("data");
                    if (jsonElement2 != null) {
                        asJsonObject = jsonElement2.getAsJsonObject();
                    } else {
                        asJsonObject = null;
                    }
                    switch (asString.hashCode()) {
                        case -1367989380:
                            if (asString.equals("open_more_play_method_panel")) {
                                if (dataCenter == null) {
                                    return;
                                }
                                dataCenter.lambda$put$1("linkmic_panel_open_play_mode_panel", Boolean.TRUE);
                                return;
                            }
                            break;
                        case -1080915637:
                            if (asString.equals("close_linkmic_panel")) {
                                if (dataCenter == null) {
                                    return;
                                }
                                dataCenter.lambda$put$1("linkmic_panel_dismiss", Boolean.TRUE);
                                return;
                            }
                            break;
                        case -832779009:
                            if (asString.equals("change_mic_lock_status")) {
                                if (asJsonObject == null || !asJsonObject.has("position") || !asJsonObject.has("action")) {
                                    return;
                                }
                                try {
                                    int asInt = asJsonObject.get("position").getAsInt();
                                    int asInt2 = asJsonObject.get("action").getAsInt();
                                    if (asInt2 != 1) {
                                        if (asInt2 != 2) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("handleSettingLynxPanelAction action fail setting_panel_click#change_mic_lock_status action=");
                                            sb2.append(asInt2);
                                            ALogger.w("LynxSettingPanelHandler", StringBuilderCache.release(sb2));
                                            UpdateLinkmicStatusResultModel.Code code3 = UpdateLinkmicStatusResultModel.Code.Failed;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(callType);
                                            sb3.append(' ');
                                            sb3.append(asString);
                                            sb3.append(" not found");
                                            updateCallback.LIZ(code3, StringBuilderCache.release(sb3), null);
                                            return;
                                        }
                                        C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                                        if (linkPanelTransitService != null) {
                                            ((LinkPanelTransitService) linkPanelTransitService).LJI(asInt, false);
                                        }
                                        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                                        return;
                                    }
                                    C0B3X linkPanelTransitService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                                    if (linkPanelTransitService2 != null) {
                                        ((LinkPanelTransitService) linkPanelTransitService2).LJI(asInt, true);
                                    }
                                    updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ut.pa.mul13", "hlinlypanjsbchaact", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("handleSettingLynxPanelAction fail setting_panel_click#change_mic_lock_status ");
                                    sb4.append(e.getMessage());
                                    ALogger.w("LynxSettingPanelHandler", StringBuilderCache.release(sb4));
                                    UpdateLinkmicStatusResultModel.Code code4 = UpdateLinkmicStatusResultModel.Code.Failed;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("setting_panel_click#change_mic_lock_status ");
                                    sb5.append(e.getMessage());
                                    updateCallback.LIZ(code4, StringBuilderCache.release(sb5), null);
                                    return;
                                }
                            }
                            break;
                        case -394649460:
                            if (asString.equals("close_link_and_pre_apply")) {
                                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService != null) {
                                    commonService = iInteractService.getCommonService();
                                } else {
                                    commonService = null;
                                }
                                if (commonService instanceof C0C3F) {
                                    boolean zFinishVideoTalk = ((C0C3F) commonService).finishVideoTalk("pre_apply");
                                    if (zFinishVideoTalk) {
                                        code2 = UpdateLinkmicStatusResultModel.Code.Success;
                                    } else {
                                        code2 = UpdateLinkmicStatusResultModel.Code.Failed;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("setting_panel_click#action_type ");
                                    sb6.append(callType);
                                    sb6.append(" result=");
                                    sb6.append(zFinishVideoTalk);
                                    updateCallback.LIZ(code2, StringBuilderCache.release(sb6), null);
                                    return;
                                }
                                if (!(commonService instanceof C0C3I)) {
                                    return;
                                }
                                boolean zFinishAudioTalk = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).finishAudioTalk("pre_apply");
                                if (zFinishAudioTalk) {
                                    code = UpdateLinkmicStatusResultModel.Code.Success;
                                } else {
                                    code = UpdateLinkmicStatusResultModel.Code.Failed;
                                }
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("setting_panel_click#action_type ");
                                sb7.append(callType);
                                sb7.append(" result=");
                                sb7.append(zFinishAudioTalk);
                                updateCallback.LIZ(code, StringBuilderCache.release(sb7), null);
                                return;
                            }
                            break;
                        case 111185:
                            if (asString.equals("pop")) {
                                if (dataCenter != null) {
                                    dataCenter.lambda$put$1("linkmic_panel_sub_panel_pop", Boolean.TRUE);
                                }
                                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                                return;
                            }
                            break;
                        case 3452698:
                            if (asString.equals("push")) {
                                if (asJsonObject == null || !asJsonObject.has("url") || !asJsonObject.has(MiPushMessage.KEY_TITLE)) {
                                    return;
                                }
                                try {
                                    String asString4 = asJsonObject.get("url").getAsString();
                                    String asString5 = asJsonObject.get(MiPushMessage.KEY_TITLE).getAsString();
                                    if (dataCenter != null) {
                                        dataCenter.lambda$put$1("linkmic_panel_sub_panel_push", new Pair(asString4, asString5));
                                    }
                                    updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                                    return;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.vid5.ut.pa.mul13", "hlinlypanjsbchaact", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("handleSettingLynxPanelAction fail setting_panel_click#push ");
                                    sb8.append(e2.getMessage());
                                    ALogger.w("LynxSettingPanelHandler", StringBuilderCache.release(sb8));
                                    UpdateLinkmicStatusResultModel.Code code5 = UpdateLinkmicStatusResultModel.Code.Failed;
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("setting_panel_click#push ");
                                    sb9.append(e2.getMessage());
                                    updateCallback.LIZ(code5, StringBuilderCache.release(sb9), null);
                                    return;
                                }
                            }
                            break;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("settingPanelUpdateAction action_type=");
                    sb10.append(asString);
                    sb10.append(" not found");
                    ALogger.e("LynxSettingPanelHandler", StringBuilderCache.release(sb10));
                    UpdateLinkmicStatusResultModel.Code code6 = UpdateLinkmicStatusResultModel.Code.Failed;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("setting_panel_click#action_type ");
                    sb11.append(callType);
                    sb11.append(" not define");
                    updateCallback.LIZ(code6, StringBuilderCache.release(sb11), null);
                    return;
                }
                break;
            case 1690336917:
                if (callType.equals("switch_layout")) {
                    if (extraData.has("to_scene") && extraData.has("to_ui_layout") && extraData.has("android_dynamic_seat")) {
                        try {
                            int asInt3 = extraData.get("to_scene").getAsInt();
                            int asInt4 = extraData.get("to_ui_layout").getAsInt();
                            JsonElement jsonElement3 = extraData.get("source");
                            if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                                asString2 = "link_setting_panel";
                            }
                            JsonElement jsonElement4 = extraData.get(MiPushCommandMessage.KEY_REASON);
                            if (jsonElement4 == null || (asString3 = jsonElement4.getAsString()) == null) {
                                asString3 = "";
                            }
                            boolean asBoolean = extraData.get("android_dynamic_seat").getAsBoolean();
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("switchLayout currentUiLayout=");
                            sb12.append(C309430Bxq.LJI());
                            sb12.append(" currentScene:");
                            sb12.append(C309430Bxq.LJ());
                            sb12.append(" toUiLayout:");
                            sb12.append(asInt4);
                            sb12.append(" toScene:");
                            sb12.append(asInt3);
                            sb12.append(" isDynamicSeat:");
                            sb12.append(asBoolean);
                            ALogger.i("LynxSettingPanelHandler", StringBuilderCache.release(sb12));
                            ((TalkRoomLogUtils) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils()).getClass();
                            TalkRoomLogUtils.LLIILZL(asString2);
                            if (!LinkPanelUtilKt.LJIIJJI()) {
                                if (((C0BTK) LIZ.getValue()).LIZ()) {
                                    if (asBoolean) {
                                        InterfaceC309910Byc.n2.getClass();
                                        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                                        if (interfaceC309910BycLIZ != null) {
                                            interfaceC309910BycLIZ.Ge(asInt3, Integer.valueOf(asInt4), asString3, asBoolean, false);
                                        }
                                    } else {
                                        InterfaceC309910Byc.n2.getClass();
                                        InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                                        if (interfaceC309910BycLIZ2 != null) {
                                            interfaceC309910BycLIZ2.LLIIZ(asInt3, Integer.valueOf(asInt4), asString3);
                                        }
                                    }
                                    updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                                    return;
                                }
                                ToastUtil.centerToast(R.string.__res_0x7f119b0e);
                                return;
                            }
                            if (dataCenter != null) {
                                dataCenter.lambda$put$1("data_voice_chat_room_close_page", "interact_panel");
                            }
                            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
                                int iLJ = C309430Bxq.LJ();
                                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                                if (c0c3eLIZ != null) {
                                    c0c3eLIZ.nh(iLJ, asInt3, asInt4, "");
                                }
                            }
                            updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                            return;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.vid5.ut.pa.mul13", "hlinlypanjsbchaact", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("handleSettingLynxPanelAction fail switch_layout ");
                            sb13.append(e3.getMessage());
                            ALogger.w("LynxSettingPanelHandler", StringBuilderCache.release(sb13));
                            UpdateLinkmicStatusResultModel.Code code7 = UpdateLinkmicStatusResultModel.Code.Failed;
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append(' ');
                            sb14.append(e3.getMessage());
                            updateCallback.LIZ(code7, StringBuilderCache.release(sb14), null);
                            return;
                        }
                    }
                    ALogger.w("LynxSettingPanelHandler", "handleSettingLynxPanelAction fail switch_layout extra not ready");
                    updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "switch_layout to_scene or to_layout not found", null);
                    return;
                }
                break;
            case 1804231690:
                if (callType.equals("linkmic_setting_update")) {
                    if (extraData.has("setting_key_list")) {
                        JsonElement jsonElement5 = extraData.get("setting_key_list");
                        Intrinsics.checkNotNullExpressionValue(jsonElement5, "get(...)");
                        try {
                            JsonArray asJsonArray = jsonElement5.getAsJsonArray();
                            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                            Iterator<JsonElement> it = asJsonArray.iterator();
                            while (it.hasNext()) {
                                JsonObject asJsonObject2 = C0E5W.LIZLLL.parse(it.next().getAsString()).getAsJsonObject();
                                if (asJsonObject2 != null) {
                                    int asInt5 = asJsonObject2.get("key").getAsInt();
                                    int asInt6 = asJsonObject2.get("value").getAsInt();
                                    if (asInt6 != 0 && asInt6 != 1) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (asInt5 != 34) {
                                        if (asInt5 == 62 && !z && dataCenter != null) {
                                            dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
                                        }
                                    } else {
                                        if (z) {
                                            i = 2;
                                        } else {
                                            i = 3;
                                        }
                                        RxBus.LIZJ().LIZ(new C312210C5o(i));
                                    }
                                }
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.vid5.ut.pa.mul13", "hsetu", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("LynxSettingPanelHandler", "handleSettingUpdate err=" + e4.getMessage());
                        }
                        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                        return;
                    }
                    updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "linkmic_setting_update setting_key_List not found", null);
                    return;
                }
                break;
            case 2078836526:
                if (callType.equals("get_client_settings")) {
                    C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
                    if (c0c3eLIZ2 == null) {
                        return;
                    }
                    c0c3eLIZ2.ch(Observable.fromCallable(new ACallableS393S0100000_6(extraData, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(updateCallback, 416), 201), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(updateCallback, 417), 201)));
                    return;
                }
                break;
        }
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("settingPanelUpdateAction callType=");
        sb15.append(callType);
        sb15.append(" not found");
        ALogger.e("LynxSettingPanelHandler", StringBuilderCache.release(sb15));
        UpdateLinkmicStatusResultModel.Code code8 = UpdateLinkmicStatusResultModel.Code.Failed;
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("settingPanel ");
        sb16.append(callType);
        sb16.append(" not define");
        updateCallback.LIZ(code8, StringBuilderCache.release(sb16), null);
    }
}
