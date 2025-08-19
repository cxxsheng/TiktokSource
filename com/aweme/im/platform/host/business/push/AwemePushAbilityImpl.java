package com.aweme.im.platform.host.business.push;

import X.C0UTZ;
import X.C15EI;
import X.C15ER;
import X.C1848410y5k;
import X.C1865950yY2;
import X.C454070HkY;
import X.C559630LqQ;
import X.C773980UHp;
import X.InterfaceC1848420y5l;
import X.InterfaceC1866530yYy;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.settings.PushGuideTriggerModeExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AwemePushAbilityImpl implements InterfaceC1866530yYy {
    public static final AwemePushAbilityImpl LIZ = new AwemePushAbilityImpl();
    public static final String LIZIZ = PermissionScene.SCENE_AFTER_LIVE_RESERVATION.getScene();

    @Override // X.InterfaceC1866530yYy
    public final void LJI(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJII() {
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1866530yYy
    public final String LJIIL() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1866530yYy
    public final boolean LIZ() {
        DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        return false;
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJ() {
        C454070HkY.LIZ().setAutoDisappear(1);
    }

    static {
        PermissionScene.SCENE_CHAT_INPUT_BOX.getScene();
    }

    @Override // X.InterfaceC1866530yYy
    public final boolean LJIILJJIL() {
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin == null || !iPushApiCreateIPushApibyMonsterPlugin.openSystemNotificationSettingsByPushSdk("push_guide_manager")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJIIIIZZ(final Function4<? super String, ? super String, ? super String, ? super String, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Cy
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final Function4<String, String, String, String, Unit> function4 = callback;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.0vUO
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        IMLog2.LIZJ(IMModuleTag.AUTH_GUIDE, "V2 !canShow TextPushGuideMsg by psort");
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        String extraStr;
                        IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on get msg ");
                        sb.append(uiComponent);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        String strValueOf = String.valueOf(uiComponent.getGroupId());
                        String strValueOf2 = String.valueOf(uiComponent.LJFF());
                        String json = GsonProtectorUtils.toJson(new Gson(), uiComponent);
                        TextPushGuideContent textPushGuideContent = new TextPushGuideContent();
                        String title = C1ITA.LIZJ;
                        if (title == null) {
                            title = uiComponent.getTitle();
                        }
                        textPushGuideContent.setPushTitleV2(title);
                        String content = C1ITA.LIZLLL;
                        if (content == null) {
                            content = uiComponent.getContent();
                        }
                        textPushGuideContent.setPushContentV2(content);
                        textPushGuideContent.setNoticeUrlV2(uiComponent.getImageUrl());
                        String positiveBtnText = C1ITA.LJ;
                        if (positiveBtnText == null) {
                            positiveBtnText = uiComponent.getPositiveBtnText();
                        }
                        textPushGuideContent.setPushActionV2(positiveBtnText);
                        textPushGuideContent.setGroupId(Double.valueOf(uiComponent.getGroupId()));
                        textPushGuideContent.setRuleId(Long.valueOf(uiComponent.LJFF()).toString());
                        PushGuideMessage pushGuideMessageLIZIZ = uiComponent.LIZIZ();
                        if (pushGuideMessageLIZIZ == null || (extraStr = pushGuideMessageLIZIZ.getExtraStr()) == null) {
                            extraStr = "";
                        }
                        textPushGuideContent.setExtraStr(extraStr);
                        textPushGuideContent.setPushUiCompatContent(GsonProtectorUtils.toJson(new Gson(), uiComponent));
                        IMLog.i("TextPushGuideManagermockTextPushGuideMsgV2 is it");
                        Function4<String, String, String, String, Unit> function42 = function4;
                        String strLJIIJJI = GsonUtil.LJIIJJI(textPushGuideContent);
                        Intrinsics.checkNotNull(json);
                        function42.invoke(strLJIIJJI, strValueOf, strValueOf2, json);
                    }
                };
            }
        };
        if (PushGuideTriggerModeExperiment.LIZ()) {
            if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
                IMLog.LIZJ("pitaya is not ready!");
                return;
            }
            PermissionScene permissionScene = PermissionScene.SCENE_FIRST_SEND_MESSAGE;
            PermissionType permissionType = PermissionType.PERMISSION_TYPE_CUSTOMIZED;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from", "chat");
                jSONObject.put("event_type", "first_send_message");
                jSONObject.put("force_request", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.awe42", "regpiv2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            iPushApiCreateIPushApibyMonsterPlugin.tryLoadPushPermissionGuideData(permissionScene, permissionType, iBasePushPermissionLoadStrategy, jSONObject);
        }
    }

    @Override // X.InterfaceC1866530yYy
    public final void clearMiPushNotification(Context context, int i) {
        PushService.createIPushApibyMonsterPlugin(false).clearMiPushNotification(context, i);
    }

    @Override // X.InterfaceC1866530yYy
    public final DialogFragment LJFF(String pushPermissionGuideData, PushGuideMessage pushGuideMessage) {
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
        return PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(pushPermissionGuideData, (PushGuideMessage) null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15EH] */
    @Override // X.InterfaceC1866530yYy
    public final void LJIIIZ(String scene, final Function1<? super C15EI, Unit> callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ?? r0 = new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15EH
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
                callback.invoke(new C15EI(null, new Exception(""), 5));
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                Object obj;
                String str;
                String strLJIIIZ;
                IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                PushGuideMessage pushGuideMessageLIZIZ = uiComponent.LIZIZ();
                if (pushGuideMessageLIZIZ != null) {
                    Map<String, Object> extraData = uiComponent.getExtraData();
                    if (extraData != null) {
                        obj = extraData.get("event_type");
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                        str = "";
                    }
                    pushGuideMessageLIZIZ.setShowReason(str);
                    pushGuideMessageLIZIZ.setRuleId(String.valueOf(uiComponent.LJFF()));
                    try {
                        strLJIIIZ = GsonUtil.LJIIIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", uiComponent.getData())));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.AwemePushAbilityImpl$registerPitayaPushGuide$loadListener$1", "olosuc1", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(4, "GsonDeferredName", uiComponent.toString());
                        strLJIIIZ = null;
                    }
                    pushGuideMessageLIZIZ.setOriginDataStr(strLJIIIZ);
                }
                callback.invoke(new C15EI(pushGuideMessageLIZIZ, null, 6));
            }
        };
        C454070HkY.LIZ().registerPitayaPushPermissionGuideTriggerListener(C15ER.LIZ(scene), new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15D0
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                return r0;
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15EG] */
    @Override // X.InterfaceC1866530yYy
    public final void LIZLLL(JSONObject extra, final Function1 callback) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ?? r0 = new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15EG
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadFailed(FailedType failedType) {
                Intrinsics.checkNotNullParameter(failedType, "failedType");
                callback.invoke(new C15EI(null, new Exception(""), 5));
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
            public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                Object obj;
                String str;
                IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                PushGuideMessage pushGuideMessageLIZIZ = uiComponent.LIZIZ();
                if (pushGuideMessageLIZIZ != null) {
                    Map<String, Object> extraData = uiComponent.getExtraData();
                    if (extraData != null) {
                        obj = extraData.get("event_type");
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                        str = "";
                    }
                    pushGuideMessageLIZIZ.setShowReason(str);
                    pushGuideMessageLIZIZ.setRuleId(String.valueOf(uiComponent.LJFF()));
                }
                callback.invoke(new C15EI(pushGuideMessageLIZIZ, null, 6));
            }
        };
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15D1
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                return r0;
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }
        };
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
            IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "pitaya not ready", null);
            callback.invoke(new C15EI(null, new Exception(""), 5));
            return;
        }
        iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(C15ER.LIZ("enter_message_tab_banner"), iBasePushPermissionLoadStrategy);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extra));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_message_tab_banner", jSONObject, "com.aweme.im.platform.host.business.push.AwemePushAbilityImpl", "com.aweme.im.platform.host.business.push.AwemePushAbilityImpl", "registerPitayaPushGuideV2", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.awe42", "regpipusguv2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // X.InterfaceC1866530yYy
    public final void LIZIZ(C0UTZ param, final Function2<? super Boolean, ? super C1848410y5k, Unit> block) throws JSONException {
        PermissionScene permissionScene;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(block, "block");
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy = new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15D2
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                final Function2<Boolean, C1848410y5k, Unit> function2 = block;
                return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DC
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadFailed(FailedType failedType) {
                        Intrinsics.checkNotNullParameter(failedType, "failedType");
                        function2.invoke(Boolean.FALSE, null);
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
                        final IPushPermissionGuideData uiComponent = iPushPermissionGuideData;
                        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                        function2.invoke(Boolean.TRUE, new C1848410y5k(uiComponent.getContent(), uiComponent.getPositiveBtnText(), new InterfaceC1848420y5l(uiComponent) { // from class: X.15DD
                            public final IPushPermissionGuideData LIZ;

                            @Override // X.C15EJ
                            public final Object LIZ() {
                                return this.LIZ;
                            }

                            @Override // X.C15EJ
                            public final <T> T LJIJ() {
                                return (T) this.LIZ;
                            }

                            {
                                this.LIZ = uiComponent;
                            }
                        }));
                    }
                };
            }
        };
        if (PushGuideTriggerModeExperiment.LIZ()) {
            if (!iPushApiCreateIPushApibyMonsterPlugin.isPitayaReady()) {
                IMLog.LIZJ("pitaya is not ready!");
                return;
            }
            int i = C773980UHp.LIZ[param.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    permissionScene = PermissionScene.SCENE_VIDEO_REPLY_INPUT_BOX;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                permissionScene = PermissionScene.SCENE_CHAT_INPUT_BOX;
            }
            PermissionType permissionType = PermissionType.PERMISSION_TYPE_CUSTOMIZED;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from", param.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.awe42", "trlopi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryLoadPitaya JSONObject exception is ");
                sb.append(e);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                C559630LqQ.LJI(e, false, false, 14);
            }
            iPushApiCreateIPushApibyMonsterPlugin.tryLoadPushPermissionGuideData(permissionScene, permissionType, iBasePushPermissionLoadStrategy, jSONObject);
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS859S0100000_28(block, (Function2<? super Boolean, ? super C1848410y5k, Unit>) 4));
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJIIJ(Context context, C1865950yY2 owner, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZIZ(context, owner, "interaction_chat", enterFrom);
    }

    @Override // X.InterfaceC1866530yYy
    public final void LJIILL(Context context, Scene scene, InterfaceC1848420y5l interfaceC1848420y5l) {
        PermissionScene permissionScene;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (interfaceC1848420y5l == null) {
            PushGuideManager.LIZ.getClass();
            PushGuideManager.LJIIIZ(context, "");
            return;
        }
        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) interfaceC1848420y5l.LJIJ();
        int i = C773980UHp.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                permissionScene = PermissionScene.SCENE_VIDEO_REPLY_INPUT_BOX;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            permissionScene = PermissionScene.SCENE_CHAT_INPUT_BOX;
        }
        PushService.createIPushApibyMonsterPlugin(false).tryOpenNotificationPermission(iPushPermissionGuideData, "banner", "default", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", permissionScene.getScene()), TuplesKt.to("selection_type", "only_friend")), (IPushPermissionRequestCallback) null);
    }

    @Override // X.InterfaceC1866530yYy
    public final void LIZJ(String str, String showReason, String str2, String str3, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        try {
            if (str != null) {
                PushService.createIPushApibyMonsterPlugin(false).tryOpenNotificationPermission(str, str2, str3, map, (IPushPermissionRequestCallback) null);
            } else {
                PushService.createIPushApibyMonsterPlugin(false).tryOpenNotificationPermission(showReason, map, null);
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.awe42", "oppus", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
