package X;

import Y.AConsumerS102S0100000_15;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.browser.jsbridge.base.AbsEndInteractItemMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsFinishGuestBattleMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsGetFansClubStatusMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsGetGiftMessageBoardPanelParamMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsGiftMessageBoardLinkmicMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsOpenChooseGuestPanelMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsOpenMvSelectPanelMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsOpenPlayModePanelMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsPaidLinkMicApplyMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsPauseGuestBattleMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsResumeGuestBattleMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsSendGiftPlayerEventMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsSendInteractEffectEventMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsSendQuickInteractMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsStartGuestBattleMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsStartInteractItemMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsTryApplyLinkMethod;
import com.bytedance.android.live.browser.jsbridge.base.AbsTryOpenInvitePanelMethod;
import com.bytedance.android.live.browser.jsbridge.base.EndInteractItemParamModel;
import com.bytedance.android.live.browser.jsbridge.base.EndInteractItemResultModel;
import com.bytedance.android.live.browser.jsbridge.base.FinishGuestBattleResultModel;
import com.bytedance.android.live.browser.jsbridge.base.GetFansClubStatusResultModel;
import com.bytedance.android.live.browser.jsbridge.base.GetGiftMessageBoardPanelParamResultModel;
import com.bytedance.android.live.browser.jsbridge.base.GiftMessageBoardLinkmicParamModel;
import com.bytedance.android.live.browser.jsbridge.base.GiftMessageBoardLinkmicResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveCloseLinkResultModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenChooseGuestPanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenChooseGuestPanelResultModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenMvSelectPanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenMvSelectPanelResultModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenPlayModePanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.OpenPlayModePanelResultModel;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyResultModel;
import com.bytedance.android.live.browser.jsbridge.base.PauseGuestBattleResultModel;
import com.bytedance.android.live.browser.jsbridge.base.ResumeGuestBattleResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SearchFriendResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SendGiftPlayerEventParamModel;
import com.bytedance.android.live.browser.jsbridge.base.SendGiftPlayerEventResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventParamModel;
import com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SendJoinMatrixInvitationResultModel;
import com.bytedance.android.live.browser.jsbridge.base.SendQuickInteractParamModel;
import com.bytedance.android.live.browser.jsbridge.base.SendQuickInteractResultModel;
import com.bytedance.android.live.browser.jsbridge.base.StartGuestBattleParamModel;
import com.bytedance.android.live.browser.jsbridge.base.StartGuestBattleResultModel;
import com.bytedance.android.live.browser.jsbridge.base.StartInteractItemParamModel;
import com.bytedance.android.live.browser.jsbridge.base.StartInteractItemResultModel;
import com.bytedance.android.live.browser.jsbridge.base.TryApplyLinkParamModel;
import com.bytedance.android.live.browser.jsbridge.base.TryApplyLinkResultModel;
import com.bytedance.android.live.browser.jsbridge.base.TryOpenInvitePanelParamModel;
import com.bytedance.android.live.browser.jsbridge.base.TryOpenInvitePanelResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.videotalk.utils.TalkRoomIntegrationPlayMethodUtils;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.OpenPlayModePanelActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.FinishReason;
import com.bytedance.android.livesdkapi.depend.model.live.linker.FinishType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Brp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C305700Brp extends AbstractC1419370mvk {
    public final /* synthetic */ C0C5J LIZ;

    public C305700Brp(C0C5J c0c5j) {
        this.LIZ = c0c5j;
    }

    @Override // X.AbstractC1419370mvk
    public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt interfaceC945780abt) {
        HashMap map = new HashMap();
        final DataCenter dataCenter = this.LIZ.dataCenter;
        map.put("interactInvite", new BaseStatelessMethod<JSONObject, Object>(dataCenter) { // from class: X.0Bj4
            public final DataCenter a;

            {
                this.a = dataCenter;
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                JSONObject jSONObject2 = jSONObject;
                String strOptString = jSONObject2.optString("sec_target_uid");
                String strOptString2 = jSONObject2.optString("target_uid");
                IBaseUserBase iBaseUserBase = (IBaseUserBase) C21248617yr.LIZLLL(IBaseUser.class);
                iBaseUserBase.setIdString(strOptString2);
                iBaseUserBase.setSecUid(strOptString);
                DataCenter dataCenter2 = this.a;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("cmd_video_talk_invite", iBaseUserBase);
                    return null;
                }
                return null;
            }
        });
        final DataCenter dataCenter2 = this.LIZ.dataCenter;
        map.put("interactAudienceInvite", new BaseStatelessMethod<JSONObject, Object>(dataCenter2) { // from class: X.0Bj3
            public final DataCenter a;

            {
                this.a = dataCenter2;
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                JSONObject jSONObject2 = jSONObject;
                String strOptString = jSONObject2.optString("sec_target_uid");
                String strOptString2 = jSONObject2.optString("target_uid");
                IBaseUserBase iBaseUserBase = (IBaseUserBase) C21248617yr.LIZLLL(IBaseUser.class);
                iBaseUserBase.setIdString(strOptString2);
                iBaseUserBase.setSecUid(strOptString);
                DataCenter dataCenter3 = this.a;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("cmd_interact_audience_invite", iBaseUserBase);
                    return null;
                }
                return null;
            }
        });
        final DataCenter dataCenter3 = this.LIZ.dataCenter;
        map.put("interactAudioInvite", new BaseStatelessMethod<JSONObject, Object>(dataCenter3) { // from class: X.0Bj9
            public final DataCenter a;

            {
                this.a = dataCenter3;
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                JSONObject jSONObject2 = jSONObject;
                String strOptString = jSONObject2.optString("sec_target_uid");
                String strOptString2 = jSONObject2.optString("target_uid");
                IBaseUserBase iBaseUserBase = (IBaseUserBase) C21248617yr.LIZLLL(IBaseUser.class);
                iBaseUserBase.setIdString(strOptString2);
                iBaseUserBase.setSecUid(strOptString);
                DataCenter dataCenter4 = this.a;
                if (dataCenter4 != null) {
                    dataCenter4.lambda$put$1("cmd_audio_talk_invite", iBaseUserBase);
                    return null;
                }
                return null;
            }
        });
        map.put("updateLinkmicSettingsSucceed", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0BaT
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                boolean z;
                InterfaceC1162304Zu interfaceC1162304Zu;
                InterfaceC1162204Zt<C294900BaP> interfaceC1162204ZtZk1;
                Object obj;
                Object obj2;
                Object obj3;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UpdateLinkMicSettingsMethod ");
                sb.append(params);
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
                boolean z2 = false;
                Object obj4 = 0;
                boolean z3 = true;
                if (params.has("41")) {
                    PluginProperty<Integer> pluginProperty = C0C07.LJLILLLLZI;
                    Integer numValueOf = Integer.valueOf(params.optInt("41"));
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, numValueOf);
                    z = true;
                } else {
                    z = false;
                }
                if (params.has("42")) {
                    PluginProperty<Integer> pluginProperty2 = C0C07.LLIIIL;
                    Integer numValueOf2 = Integer.valueOf(params.optInt("42"));
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, numValueOf2);
                    z = true;
                }
                if (params.has("51")) {
                    PluginProperty<Integer> pluginProperty3 = C0C07.LJIJJLI;
                    Integer numValueOf3 = Integer.valueOf(params.optInt("51"));
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, numValueOf3);
                    z = true;
                }
                if (params.has("application_reason_template")) {
                    PluginProperty<String> pluginProperty4 = C0C07.LJIL;
                    String strOptString = params.optString("application_reason_template");
                    pluginProperty4.getClass();
                    C289910BHu.LJ(pluginProperty4, strOptString);
                    z = true;
                }
                if (params.has("43")) {
                    PluginProperty<Integer> pluginProperty5 = C0C07.LJJII;
                    Integer numValueOf4 = Integer.valueOf(params.optInt("43"));
                    pluginProperty5.getClass();
                    C289910BHu.LJ(pluginProperty5, numValueOf4);
                    z2 = true;
                }
                if (params.has("44")) {
                    PluginProperty<Integer> pluginProperty6 = C0C07.LJJIIJ;
                    Integer numValueOf5 = Integer.valueOf(params.optInt("44"));
                    pluginProperty6.getClass();
                    C289910BHu.LJ(pluginProperty6, numValueOf5);
                    z2 = true;
                }
                if (params.has("66")) {
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("66");
                    if (C294890BaO.LJIIIIZZ()) {
                        C306940Btp c306940Btp = C306940Btp.LIZ;
                        int iLJ = C309430Bxq.LJ();
                        c306940Btp.getClass();
                        C306940Btp.LIZJ(iLJ, null);
                        C306950Btq c306950Btq = C306940Btp.LIZIZ;
                        c306950Btq.getClass();
                        c306950Btq.LJ = System.currentTimeMillis();
                    }
                    if (jSONObjectOptJSONObject != null) {
                        PluginProperty<Integer> pluginProperty7 = C0C07.LJJIJ;
                        if (jSONObjectOptJSONObject.get("paid_count") instanceof Integer) {
                            obj2 = jSONObjectOptJSONObject.get("paid_count");
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        } else {
                            obj2 = obj4;
                        }
                        pluginProperty7.getClass();
                        C289910BHu.LJ(pluginProperty7, obj2);
                        PluginProperty<Integer> pluginProperty8 = C0C07.LJJIJIIJI;
                        if (jSONObjectOptJSONObject.get("limited_time") instanceof Integer) {
                            obj3 = jSONObjectOptJSONObject.get("limited_time");
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        } else {
                            obj3 = obj4;
                        }
                        pluginProperty8.getClass();
                        C289910BHu.LJ(pluginProperty8, obj3);
                    }
                    z = true;
                }
                if (params.has("63")) {
                    JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("63");
                    if (C294920BaR.LIZ().LIZJ) {
                        C306940Btp c306940Btp2 = C306940Btp.LIZ;
                        int iLJ2 = C309430Bxq.LJ();
                        c306940Btp2.getClass();
                        C306940Btp.LIZJ(iLJ2, null);
                        C306950Btq c306950Btq2 = C306940Btp.LIZIZ;
                        c306950Btq2.getClass();
                        c306950Btq2.LJ = System.currentTimeMillis();
                    }
                    if (C294890BaO.LJIIJJI()) {
                        C306940Btp c306940Btp3 = C306940Btp.LIZ;
                        int iLJ3 = C309430Bxq.LJ();
                        c306940Btp3.getClass();
                        C306940Btp.LIZJ(iLJ3, null);
                        C306950Btq c306950Btq3 = C306940Btp.LIZIZ;
                        c306950Btq3.getClass();
                        c306950Btq3.LJ = System.currentTimeMillis();
                    }
                    if (jSONObjectOptJSONObject2 != null) {
                        PluginProperty<Integer> pluginProperty9 = C0C07.LJJI;
                        if (jSONObjectOptJSONObject2.get("paid_count") instanceof Integer) {
                            obj = jSONObjectOptJSONObject2.get("paid_count");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        } else {
                            obj = obj4;
                        }
                        pluginProperty9.getClass();
                        C289910BHu.LJ(pluginProperty9, obj);
                        PluginProperty<Integer> pluginProperty10 = C0C07.LJJIFFI;
                        if (jSONObjectOptJSONObject2.get("limited_time") instanceof Integer) {
                            obj4 = jSONObjectOptJSONObject2.get("limited_time");
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                        }
                        pluginProperty10.getClass();
                        C289910BHu.LJ(pluginProperty10, obj4);
                    }
                } else {
                    z3 = z2;
                }
                if (z) {
                    C0BV6.e.getClass();
                    C0BV6 c0bv6LIZ = C0BSZ.LIZ();
                    if (c0bv6LIZ != null && (interfaceC1162204ZtZk1 = c0bv6LIZ.Zk1()) != null) {
                        interfaceC1162204ZtZk1.setValue(C294920BaR.LJII());
                    }
                }
                if (z3) {
                    C0BV6.e.getClass();
                    C0BV6 c0bv6LIZ2 = C0BSZ.LIZ();
                    if (c0bv6LIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0bv6LIZ2.d.LIZ(c0bv6LIZ2, C0BV6.f[2])) != null) {
                        interfaceC1162304Zu.setValue(C294920BaR.LJIIJ());
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C0CB7.LJLJJL("update_paid_link_setting", linkedHashMap);
                return null;
            }
        });
        map.put("linkmicAudienceApply", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0Bpf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext context) {
                String strSubstring;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                int iOptInt = params.optInt("paid_count", C294920BaR.LIZLLL());
                int iOptInt2 = params.optInt("limit_time", C294920BaR.LIZJ());
                String strOptString = params.optString(MiPushCommandMessage.KEY_REASON, "");
                boolean zOptBoolean = params.optBoolean("isAnonymous", false);
                boolean zOptBoolean2 = params.optBoolean("use_member_benefits", false);
                int iOptInt3 = params.optInt("member_discount_amount", 0);
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                if (strOptString.length() > 25) {
                    Intrinsics.checkNotNull(strOptString);
                    strSubstring = strOptString.substring(0, 25);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = strOptString;
                }
                c0c58LJIIL.LJJIIZI = strSubstring;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InteractAudienceApplyMethod paidCount=");
                sb.append(iOptInt);
                sb.append(" limitTime=");
                sb.append(iOptInt2);
                sb.append(" reason=");
                sb.append(strOptString);
                sb.append(' ');
                sb.append(params);
                sb.append(", isAnonymous=");
                sb.append(zOptBoolean);
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService().getClass();
                InterfaceC307050Bu0.T3.getClass();
                if (C307650Buy.LIZ() != null) {
                    C307650Buy.LIZ().O(iOptInt, iOptInt2, zOptBoolean, zOptBoolean2, iOptInt3, null);
                }
                return null;
            }
        });
        map.put("bigPartyAudienceApply", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0Bpg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext context) {
                String strSubstring;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                String strOptString = params.optString(MiPushCommandMessage.KEY_REASON, "");
                int iOptInt = params.optInt("paid_count", C294920BaR.LJI());
                int iOptInt2 = params.optInt("limit_time", C294920BaR.LJFF());
                boolean zOptBoolean = params.optBoolean("isAnonymous", false);
                boolean zOptBoolean2 = params.optBoolean("use_member_benefits", false);
                int iOptInt3 = params.optInt("member_discount_amount", 0);
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                if (strOptString.length() > 25) {
                    Intrinsics.checkNotNull(strOptString);
                    strSubstring = strOptString.substring(0, 25);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = strOptString;
                }
                c0c58LJIIL.LJJIIZI = strSubstring;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoTalkApplyMethod paidCount=");
                sb.append(iOptInt);
                sb.append(" limitTime=");
                sb.append(iOptInt2);
                sb.append(" reason=");
                sb.append(strOptString);
                sb.append(' ');
                sb.append(params);
                sb.append(", isAnonymous=");
                sb.append(zOptBoolean);
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJI(iOptInt, iOptInt2, zOptBoolean, zOptBoolean2, iOptInt3, null);
                return null;
            }
        });
        return map;
    }

    @Override // X.AbstractC1419370mvk
    public final Map<String, BaseStatefulMethod.Provider> LJ(final InterfaceC945780abt interfaceC945780abt) {
        HashMap map = new HashMap();
        map.put("tryApplyLink", new BaseStatefulMethod.Provider() { // from class: X.0Brv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsTryApplyLinkMethod<TryApplyLinkParamModel, TryApplyLinkResultModel>() { // from class: X.0Bsi
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0158  */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x016e  */
                    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(java.lang.Object r17, com.bytedance.ies.web.jsbridge2.CallContext r18) {
                        /*
                            Method dump skipped, instructions count: 472
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C306250Bsi.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                    }
                };
            }
        });
        map.put("tryOpenInvitePanel", new BaseStatefulMethod.Provider() { // from class: X.0Bry
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsTryOpenInvitePanelMethod<TryOpenInvitePanelParamModel, TryOpenInvitePanelResultModel>() { // from class: X.0Bsj
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        String ownerUserIdString;
                        boolean z;
                        TryOpenInvitePanelParamModel params = (TryOpenInvitePanelParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom == null || (ownerUserIdString = currentRoom.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "";
                        }
                        boolean zAreEqual = Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), ownerUserIdString);
                        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
                        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                        IInteractService iInteractService = (IInteractService) iServiceLJIIJ;
                        int currentScene = iInteractService.getCurrentScene();
                        if (currentScene != 5 && currentScene != 12 && currentScene != 8 && currentScene != 9) {
                            z = false;
                        } else {
                            z = true;
                        }
                        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
                        TryOpenInvitePanelResultModel tryOpenInvitePanelResultModel = new TryOpenInvitePanelResultModel();
                        tryOpenInvitePanelResultModel.setScene(Integer.valueOf(iInteractService.getCurrentScene()));
                        if (!z) {
                            tryOpenInvitePanelResultModel.setError_code(20001);
                            tryOpenInvitePanelResultModel.setCode(TryOpenInvitePanelResultModel.Code.Failed);
                        } else if (zAreEqual || zLJIIL || (C310600Bzj.LIZ() && C309430Bxq.LJJJJLI())) {
                            tryOpenInvitePanelResultModel.setError_code(0);
                            tryOpenInvitePanelResultModel.setCode(TryOpenInvitePanelResultModel.Code.Success);
                            iInteractService.openInvitePanel(params.getActivity_name());
                        } else {
                            tryOpenInvitePanelResultModel.setError_code(20002);
                            tryOpenInvitePanelResultModel.setCode(TryOpenInvitePanelResultModel.Code.Failed);
                        }
                        finishWithResult(tryOpenInvitePanelResultModel);
                    }
                };
            }
        });
        map.put("startGuestBattle", new BaseStatefulMethod.Provider() { // from class: X.0Bs6
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsStartGuestBattleMethod<StartGuestBattleParamModel, StartGuestBattleResultModel>() { // from class: X.0BsN
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C306480Bt5.h.getClass();
                        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                        if (interfaceC306190BscLIZ != null) {
                            interfaceC306190BscLIZ.LJLLL(C306050BsO.LIZIZ, params);
                        }
                    }
                };
            }
        });
        map.put("finishGuestBattle", new BaseStatefulMethod.Provider() { // from class: X.0Bs7
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsFinishGuestBattleMethod<JsonObject, FinishGuestBattleResultModel>() { // from class: X.0BsH
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C306480Bt5.h.getClass();
                        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                        if (interfaceC306190BscLIZ != null) {
                            interfaceC306190BscLIZ.LJLLL(C305990BsI.LIZIZ, params);
                        }
                    }
                };
            }
        });
        map.put("pauseGuestBattle", new BaseStatefulMethod.Provider() { // from class: X.0Bs8
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsPauseGuestBattleMethod<JsonObject, PauseGuestBattleResultModel>() { // from class: X.0BsJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C306480Bt5.h.getClass();
                        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                        if (interfaceC306190BscLIZ != null) {
                            interfaceC306190BscLIZ.LJLLL(C306010BsK.LIZIZ, params);
                        }
                    }
                };
            }
        });
        map.put("resumeGuestBattle", new BaseStatefulMethod.Provider() { // from class: X.0Bs9
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsResumeGuestBattleMethod<JsonObject, ResumeGuestBattleResultModel>() { // from class: X.0BsL
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C306480Bt5.h.getClass();
                        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                        if (interfaceC306190BscLIZ != null) {
                            interfaceC306190BscLIZ.LJLLL(C306030BsM.LIZIZ, params);
                        }
                    }
                };
            }
        });
        map.put("getFansClubStatus", new BaseStatefulMethod.Provider() { // from class: X.0BmR
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsGetFansClubStatusMethod<JsonObject, GetFansClubStatusResultModel>() { // from class: X.0BmQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        int iLIZIZ;
                        String string;
                        InterfaceC1162204Zt<? extends C17X2> profile;
                        C17X2 value;
                        InterfaceC1162204Zt<? extends C17X2> profile2;
                        C17X2 value2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        GetFansClubStatusResultModel getFansClubStatusResultModel = new GetFansClubStatusResultModel();
                        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
                        if (interfaceC1614080rznLIZJ != null && (profile2 = interfaceC1614080rznLIZJ.getProfile()) != null && (value2 = profile2.getValue()) != null) {
                            iLIZIZ = value2.LIZIZ();
                        } else {
                            iLIZIZ = 0;
                        }
                        getFansClubStatusResultModel.setStatus(Integer.valueOf(iLIZIZ));
                        getFansClubStatusResultModel.setCode(GetFansClubStatusResultModel.Code.Success);
                        finishWithResult(getFansClubStatusResultModel);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("status: ");
                        InterfaceC1614080rzn interfaceC1614080rznLIZJ2 = C1635900sYz.LIZJ();
                        if (interfaceC1614080rznLIZJ2 != null && (profile = interfaceC1614080rznLIZJ2.getProfile()) != null && (value = profile.getValue()) != null) {
                            string = Integer.valueOf(value.LIZIZ()).toString();
                        } else {
                            string = null;
                        }
                        sb.append(string);
                        ALogger.d("GetFansClubStatusMethod", StringBuilderCache.release(sb));
                    }
                };
            }
        });
        map.put("paidLinkMicApply", new BaseStatefulMethod.Provider() { // from class: X.0Bpm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsPaidLinkMicApplyMethod<PaidLinkMicApplyParamModel, PaidLinkMicApplyResultModel>() { // from class: X.0Bpl
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iIntValue;
                        int iLJI;
                        int iLJFF;
                        boolean zBooleanValue;
                        boolean zBooleanValue2;
                        int iIntValue2;
                        String strSubstring;
                        PaidLinkMicApplyParamModel params = (PaidLinkMicApplyParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Integer current_mode = params.getCurrent_mode();
                        if (current_mode != null) {
                            iIntValue = current_mode.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer paid_count = params.getPaid_count();
                        if (paid_count != null) {
                            iLJI = paid_count.intValue();
                        } else {
                            iLJI = C294920BaR.LJI();
                        }
                        Integer limit_time = params.getLimit_time();
                        if (limit_time != null) {
                            iLJFF = limit_time.intValue();
                        } else {
                            iLJFF = C294920BaR.LJFF();
                        }
                        String reason = params.getReason();
                        if (reason == null) {
                            reason = "";
                        }
                        Boolean anonymous = params.getAnonymous();
                        if (anonymous != null) {
                            zBooleanValue = anonymous.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Boolean use_member_benefits = params.getUse_member_benefits();
                        if (use_member_benefits != null) {
                            zBooleanValue2 = use_member_benefits.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        Integer member_discount_amount = params.getMember_discount_amount();
                        if (member_discount_amount != null) {
                            iIntValue2 = member_discount_amount.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paid_linkmic_discount_info = params.getPaid_linkmic_discount_info();
                        if (paid_linkmic_discount_info == null) {
                            paid_linkmic_discount_info = new PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo();
                        }
                        C0C58 c0c58LJIIL = C0C58.LJIIL();
                        if (reason.length() > 25) {
                            strSubstring = reason.substring(0, 25);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = reason;
                        }
                        c0c58LJIIL.LJJIIZI = strSubstring;
                        if (iIntValue != 2) {
                            if (iIntValue != 8) {
                                if (iIntValue != 32) {
                                    ToastUtil.centerToast("付费申请失败，请重试!");
                                } else {
                                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJI(iLJI, iLJFF, zBooleanValue, zBooleanValue2, iIntValue2, paid_linkmic_discount_info);
                                }
                            } else {
                                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().O(iLJI, iLJFF, zBooleanValue, zBooleanValue2, iIntValue2, paid_linkmic_discount_info);
                            }
                        } else {
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService().getClass();
                            InterfaceC307050Bu0.T3.getClass();
                            if (C307650Buy.LIZ() != null) {
                                C307650Buy.LIZ().O(iLJI, iLJFF, zBooleanValue, zBooleanValue2, iIntValue2, paid_linkmic_discount_info);
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PaidLinkMicApplyMethod paidCount=");
                        sb.append(iLJI);
                        sb.append(" limitTime=");
                        sb.append(iLJFF);
                        sb.append(" reason=");
                        sb.append(reason);
                        sb.append(" isAnonymous=");
                        sb.append(zBooleanValue);
                        ALogger.d("ttlive_link_paid", StringBuilderCache.release(sb));
                    }
                };
            }
        });
        map.put("openPlayModePanel", new BaseStatefulMethod.Provider() { // from class: X.0Brs
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                this.a.getClass();
                return new AbsOpenPlayModePanelMethod<OpenPlayModePanelParamModel, OpenPlayModePanelResultModel>() { // from class: X.0Bsb
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iIntValue;
                        OpenPlayModePanelParamModel params = (OpenPlayModePanelParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String type = params.getType();
                        if (type != null) {
                            String str = "activity";
                            switch (type.hashCode()) {
                                case -1435945641:
                                    if (type.equals(OpenPlayModePanelActionHandler.TEAM_FIGHT_PANEL)) {
                                        String source = params.getSource();
                                        if (source != null) {
                                            str = source;
                                        }
                                        C306480Bt5.h.getClass();
                                        InterfaceC306640BtL interfaceC306640BtLLJI = C306470Bt4.LJI();
                                        if (interfaceC306640BtLLJI == null) {
                                            return;
                                        }
                                        interfaceC306640BtLLJI.J(str);
                                        return;
                                    }
                                    break;
                                case -1331214983:
                                    if (type.equals(OpenPlayModePanelActionHandler.INTERACT_GUEST_BATTLE_SETTING)) {
                                        String source2 = params.getSource();
                                        if (source2 != null) {
                                            str = source2;
                                        }
                                        C306480Bt5.h.getClass();
                                        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                                        if (interfaceC306190BscLIZ == null) {
                                            return;
                                        }
                                        interfaceC306190BscLIZ.LIZLLL(str);
                                        return;
                                    }
                                    break;
                                case -253527960:
                                    if (type.equals(OpenPlayModePanelActionHandler.GUEST_BATTLE_PANEL)) {
                                        String source3 = params.getSource();
                                        if (source3 != null) {
                                            str = source3;
                                        }
                                        C306480Bt5.h.getClass();
                                        InterfaceC306190Bsc interfaceC306190BscLIZ2 = C306470Bt4.LIZ();
                                        if (interfaceC306190BscLIZ2 == null) {
                                            return;
                                        }
                                        interfaceC306190BscLIZ2.LIZJ(str);
                                        return;
                                    }
                                    break;
                                case 408060947:
                                    if (type.equals(OpenPlayModePanelActionHandler.LINK_ROOM_FIGHT_PANEL)) {
                                        String source4 = params.getSource();
                                        if (source4 != null) {
                                            str = source4;
                                        }
                                        Integer matchType = params.getMatchType();
                                        if (matchType != null) {
                                            iIntValue = matchType.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsKt.mapOf(TuplesKt.to("request_page", str), TuplesKt.to("match_type", String.valueOf(iIntValue))));
                                        return;
                                    }
                                    break;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unsupported type ");
                        sb.append(params.getType());
                        ALogger.e("open_play_mode_panel_method", StringBuilderCache.release(sb));
                    }
                };
            }
        });
        map.put("sendQuickInteract", new BaseStatefulMethod.Provider() { // from class: X.0BsA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsSendQuickInteractMethod<SendQuickInteractParamModel, SendQuickInteractResultModel>() { // from class: X.0C0N
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
                        long j;
                        SendQuickInteractParamModel params = (SendQuickInteractParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        SendQuickInteractResultModel sendQuickInteractResultModel = new SendQuickInteractResultModel();
                        InterfaceC311380C2j.LJJJJJL.getClass();
                        InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                        if (interfaceC311380C2jLIZ != null) {
                            String toUserID = params.getToUserID();
                            if (toUserID == null) {
                                toUserID = "";
                            }
                            String emojiID = params.getEmojiID();
                            if (emojiID != null) {
                                j = Long.parseLong(emojiID);
                            } else {
                                j = 0;
                            }
                            String requestPage = params.getRequestPage();
                            if (requestPage == null) {
                                requestPage = "";
                            }
                            interfaceC311380C2jLIZ.l3(j, toUserID, requestPage, new ALambdaS479S0200000_6(this, sendQuickInteractResultModel, 22));
                        }
                    }
                };
            }
        });
        map.put("multiAudioAudienceApply", new BaseStatefulMethod.Provider() { // from class: X.0Bpk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC304400Bpj<C304390Bpi, Object>() { // from class: X.0Bph
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iLJI;
                        int iLJFF;
                        boolean zBooleanValue;
                        int iIntValue;
                        String strSubstring;
                        C304390Bpi params = (C304390Bpi) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Integer numLIZJ = params.LIZJ();
                        if (numLIZJ != null) {
                            iLJI = numLIZJ.intValue();
                        } else {
                            iLJI = C294920BaR.LJI();
                        }
                        Integer numLIZ = params.LIZ();
                        if (numLIZ != null) {
                            iLJFF = numLIZ.intValue();
                        } else {
                            iLJFF = C294920BaR.LJFF();
                        }
                        String strLIZLLL = params.LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        Boolean boolLJ = params.LJ();
                        if (boolLJ != null) {
                            zBooleanValue = boolLJ.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Integer numLIZIZ = params.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C0C58 c0c58LJIIL = C0C58.LJIIL();
                        if (strLIZLLL.length() > 25) {
                            strSubstring = strLIZLLL.substring(0, 25);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = strLIZLLL;
                        }
                        c0c58LJIIL.LJJIIZI = strSubstring;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InteractAudienceApplyMethod paidCount=");
                        sb.append(iLJI);
                        sb.append(" limitTime=");
                        sb.append(iLJFF);
                        sb.append(" reason=");
                        sb.append(strLIZLLL);
                        sb.append(' ');
                        sb.append(params);
                        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
                        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().O(iLJI, iLJFF, false, zBooleanValue, iIntValue, null);
                    }
                };
            }
        });
        map.put("endInteractItem", new BaseStatefulMethod.Provider() { // from class: X.0Blm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsEndInteractItemMethod<EndInteractItemParamModel, EndInteractItemResultModel>() { // from class: X.0Bll
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        int iIntValue;
                        EndInteractItemParamModel params = (EndInteractItemParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Integer playmode = params.getPlaymode();
                        int iIntValue2 = 0;
                        if (playmode != null) {
                            iIntValue = playmode.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer dataType = params.getDataType();
                        if (dataType != null) {
                            iIntValue2 = dataType.intValue();
                        }
                        String source = params.getSource();
                        if (source == null) {
                            source = "";
                        }
                        if (C309430Bxq.LJJIIJ(Integer.valueOf(iIntValue2)) && iIntValue == 0) {
                            IMiddlewareInteractGameService iMiddlewareInteractGameService = (IMiddlewareInteractGameService) ServiceManager.getService(IMiddlewareInteractGameService.class);
                            if (iMiddlewareInteractGameService != null) {
                                iMiddlewareInteractGameService.stopRunningPlugin("user switch");
                            }
                        } else {
                            HashMap<String, Object> map2 = new HashMap<>();
                            if (iIntValue != 5) {
                                if (iIntValue != 6) {
                                    if (iIntValue != 7) {
                                        if (iIntValue != 11 && iIntValue != 19) {
                                            if (iIntValue != 29 && iIntValue != 34) {
                                                if (iIntValue != 16) {
                                                    if (iIntValue != 17) {
                                                        ALogger.w("TalkRoomIntegrationPlayMethodUtils", "Unknown PlayMode");
                                                    } else {
                                                        map2.put("status", 2);
                                                    }
                                                } else {
                                                    map2.put("finishType", FinishType.FINISH_WITH_SWITCH_SCENE);
                                                    map2.put("finishReason", FinishReason.CUT_SHORT);
                                                }
                                            } else {
                                                C297330BeK.LIZ = "link_playmode_panel";
                                            }
                                        } else {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Lynx PlayMode Closed ;; playModeKey == ");
                                            sb.append(iIntValue);
                                            ALogger.w("TalkRoomIntegrationPlayMethodUtils", StringBuilderCache.release(sb));
                                        }
                                    } else {
                                        map2.put(MiPushCommandMessage.KEY_REASON, 2);
                                    }
                                } else {
                                    map2.put("source", source);
                                }
                            } else {
                                map2.put(MiPushCommandMessage.KEY_REASON, 2);
                            }
                            C306480Bt5.h.getClass();
                            C0C5O c0c5oLJ = C306470Bt4.LJ();
                            if (c0c5oLJ != null) {
                                c0c5oLJ.LJIILIIL(iIntValue, map2);
                            }
                        }
                        EndInteractItemResultModel endInteractItemResultModel = new EndInteractItemResultModel();
                        endInteractItemResultModel.setCode(EndInteractItemResultModel.Code.Success);
                        endInteractItemResultModel.setMsg("请求成功");
                        finishWithResult(endInteractItemResultModel);
                    }
                };
            }
        });
        map.put("startInteractItem", new BaseStatefulMethod.Provider() { // from class: X.0Blu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C305700Brp c305700Brp = this.a;
                c305700Brp.getClass();
                return new AbsStartInteractItemMethod<StartInteractItemParamModel, StartInteractItemResultModel>(c305700Brp.LIZ.dataCenter) { // from class: X.0Bed
                    public final DataCenter b;

                    {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.b = dataCenter;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        long jIntValue;
                        String appID;
                        int iIntValue;
                        boolean zBooleanValue;
                        int iIntValue2;
                        Boolean interactiveScreenCast;
                        Integer interactType;
                        StartInteractItemParamModel params = (StartInteractItemParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isMultiLinkScene()) {
                            ToastUtil.centerToast("主播已经关闭聊天室");
                            return;
                        }
                        String source = params.getSource();
                        if (source == null) {
                            source = "";
                        }
                        Integer playmode = params.getPlaymode();
                        if (playmode != null) {
                            jIntValue = playmode.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        StartInteractItemParamModel.StartInteractItemOpenPlatformInteractInfo openPlatformInteractInfo = params.getOpenPlatformInteractInfo();
                        if (openPlatformInteractInfo != null) {
                            appID = openPlatformInteractInfo.getAppID();
                        } else {
                            appID = null;
                        }
                        StartInteractItemParamModel.StartInteractItemOpenPlatformInteractInfo openPlatformInteractInfo2 = params.getOpenPlatformInteractInfo();
                        int iIntValue3 = 0;
                        if (openPlatformInteractInfo2 != null && (interactType = openPlatformInteractInfo2.getInteractType()) != null) {
                            iIntValue = interactType.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        StartInteractItemParamModel.StartInteractItemOpenPlatformInteractInfo openPlatformInteractInfo3 = params.getOpenPlatformInteractInfo();
                        if (openPlatformInteractInfo3 != null && (interactiveScreenCast = openPlatformInteractInfo3.getInteractiveScreenCast()) != null) {
                            zBooleanValue = interactiveScreenCast.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Integer type = params.getType();
                        if (type != null) {
                            iIntValue2 = type.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        Integer dataType = params.getDataType();
                        if (dataType != null) {
                            iIntValue3 = dataType.intValue();
                        }
                        IOpenPlatformInteractInfo iOpenPlatformInteractInfo = (IOpenPlatformInteractInfo) C21248617yr.LIZLLL(IOpenPlatformInteractInfo.class);
                        iOpenPlatformInteractInfo.setInteractType(iIntValue);
                        iOpenPlatformInteractInfo.setAppId(appID);
                        iOpenPlatformInteractInfo.setInteractiveScreenCast(zBooleanValue);
                        ILinkmicInteractItem iLinkmicInteractItem = (ILinkmicInteractItem) C21248617yr.LIZLLL(ILinkmicInteractItem.class);
                        iLinkmicInteractItem.setType(iIntValue2);
                        iLinkmicInteractItem.setInteractInfo(iOpenPlatformInteractInfo);
                        iLinkmicInteractItem.setGameDataType(iIntValue3);
                        iLinkmicInteractItem.setPlayModeId(jIntValue);
                        Context context2 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        DataCenter dataCenter = this.b;
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null) {
                            iInteractService.updateSwitchSceneSource(source);
                        }
                        TalkRoomIntegrationPlayMethodUtils.LIZIZ(context2, dataCenter, iIntValue2, source, source, iLinkmicInteractItem);
                        StartInteractItemResultModel startInteractItemResultModel = new StartInteractItemResultModel();
                        startInteractItemResultModel.setCode(StartInteractItemResultModel.Code.Success);
                        startInteractItemResultModel.setMsg("请求成功");
                        finishWithResult(startInteractItemResultModel);
                    }
                };
            }
        });
        map.put("giftMessageBoardLinkmic", new BaseStatefulMethod.Provider() { // from class: X.0Brt
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsGiftMessageBoardLinkmicMethod<GiftMessageBoardLinkmicParamModel, GiftMessageBoardLinkmicResultModel>() { // from class: X.0QHh
                    public Disposable b;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onDestroy() {
                        Disposable disposable;
                        super.onDestroy();
                        Disposable disposable2 = this.b;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                            disposable.dispose();
                        }
                    }

                    @Override // com.bytedance.android.live.browser.jsbridge.base.AbsGiftMessageBoardLinkmicMethod, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                        Disposable disposable;
                        super.onTerminate();
                        Disposable disposable2 = this.b;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                            disposable.dispose();
                        }
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
                        long j;
                        int iIntValue;
                        boolean zBooleanValue;
                        boolean zBooleanValue2;
                        boolean zBooleanValue3;
                        GiftMessageBoardLinkmicParamModel params = (GiftMessageBoardLinkmicParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive params: uid=");
                        sb.append(params.getUserId());
                        sb.append(", secUid=");
                        sb.append(params.getSecUserId());
                        sb.append(", isActive=");
                        sb.append(params.isActive());
                        sb.append(", isSubscriber=");
                        sb.append(params.isSubscriber());
                        sb.append(", inRoom=");
                        sb.append(params.getInRoom());
                        sb.append(", messageBoardId=");
                        sb.append(params.getMessageBoardId());
                        sb.append(", content=");
                        sb.append(params.getContent());
                        sb.append(", giftId=");
                        sb.append(params.getGiftId());
                        sb.append(", giftMoney=");
                        sb.append(params.getGiftMoney());
                        ALogger.d("GiftMessageBoardLinkmicMethod", StringBuilderCache.release(sb));
                        Disposable disposable = this.b;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        this.b = RxBus.LIZJ().LIZIZ(C270050AbQ.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 194), 86));
                        IMessageBoardInfo iMessageBoardInfo = (IMessageBoardInfo) C21248617yr.LIZLLL(IMessageBoardInfo.class);
                        String messageBoardId = params.getMessageBoardId();
                        long j2 = 0;
                        if (messageBoardId != null) {
                            j = Long.parseLong(messageBoardId);
                        } else {
                            j = 0;
                        }
                        iMessageBoardInfo.setId(j);
                        String content = params.getContent();
                        String str = "";
                        if (content == null) {
                            content = "";
                        }
                        iMessageBoardInfo.setMsgBoardContent(content);
                        String giftId = params.getGiftId();
                        if (giftId != null) {
                            j2 = Long.parseLong(giftId);
                        }
                        iMessageBoardInfo.setGiftId(j2);
                        Integer giftMoney = params.getGiftMoney();
                        if (giftMoney != null) {
                            iIntValue = giftMoney.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        iMessageBoardInfo.setGiftMoney(iIntValue);
                        RxBus rxBusLIZJ = RxBus.LIZJ();
                        String userId = params.getUserId();
                        if (userId == null) {
                            userId = "";
                        }
                        String secUserId = params.getSecUserId();
                        if (secUserId != null) {
                            str = secUserId;
                        }
                        Boolean boolIsActive = params.isActive();
                        if (boolIsActive != null) {
                            zBooleanValue = boolIsActive.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Boolean boolIsSubscriber = params.isSubscriber();
                        if (boolIsSubscriber != null) {
                            zBooleanValue2 = boolIsSubscriber.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        Boolean inRoom = params.getInRoom();
                        if (inRoom != null) {
                            zBooleanValue3 = inRoom.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        rxBusLIZJ.LIZ(new C300230Bj0(userId, str, zBooleanValue, zBooleanValue2, zBooleanValue3, iMessageBoardInfo));
                    }
                };
            }
        });
        map.put("getGiftMessageBoardPanelParam", new BaseStatefulMethod.Provider() { // from class: X.0Bro
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C305700Brp c305700Brp = this.a;
                c305700Brp.getClass();
                C0C5J c0c5j = c305700Brp.LIZ;
                return new AbsGetGiftMessageBoardPanelParamMethod<JsonObject, GetGiftMessageBoardPanelParamResultModel>(c0c5j.n, c0c5j.j, c0c5j.l) { // from class: X.0Brn
                    public final int b;
                    public final boolean c;
                    public final IRoom d;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        String str;
                        boolean z;
                        String liveTypeForLog;
                        IRoom iRoom;
                        IRoomAuthStatus roomAuthStatus;
                        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
                        C0CCE value;
                        C0C5M c0c5mLJJIII;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        IUserAttr userAttr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getUserAttr();
                        String functionTypeForLog = null;
                        if (C270180Abd.LIZ(this.b, 32) && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ)) {
                                str = "on";
                            } else {
                                str = "off";
                            }
                        } else {
                            str = null;
                        }
                        if (!this.c && !userAttr.isAdmin() && (iRoom = this.d) != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && !roomAuthStatus.isEnableUserCard()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        GetGiftMessageBoardPanelParamResultModel getGiftMessageBoardPanelParamResultModel = new GetGiftMessageBoardPanelParamResultModel();
                        getGiftMessageBoardPanelParamResultModel.setCode(GetGiftMessageBoardPanelParamResultModel.Code.Success);
                        if (iInteractService != null) {
                            liveTypeForLog = iInteractService.getLiveTypeForLog();
                        } else {
                            liveTypeForLog = null;
                        }
                        getGiftMessageBoardPanelParamResultModel.setLiveType(liveTypeForLog);
                        if (iInteractService != null) {
                            functionTypeForLog = iInteractService.getFunctionTypeForLog();
                        }
                        getGiftMessageBoardPanelParamResultModel.setFunctionType(functionTypeForLog);
                        getGiftMessageBoardPanelParamResultModel.setSeatFitStatus(str);
                        getGiftMessageBoardPanelParamResultModel.setPrivate(Boolean.valueOf(z));
                        finishWithResult(getGiftMessageBoardPanelParamResultModel);
                    }

                    {
                        this.b = i;
                        this.c = z;
                        this.d = iRoom;
                    }
                };
            }
        });
        map.put("searchFriend", new BaseStatefulMethod.Provider() { // from class: X.0Bru
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1412220mkD<C1624600sGl, SearchFriendResultModel>() { // from class: X.1IE9
                    /* JADX WARN: Type inference failed for: r0v0, types: [X.1IEB] */
                    /* JADX WARN: Type inference failed for: r1v1, types: [X.1IEB] */
                    public static C1IEB LJIIIIZZ(String str, String str2) {
                        if (str != null && !StringsKt__StringsKt.isBlank(str) && !StringsKt__StringsKt.isBlank(str2) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
                            int length = str2.length() + iIndexOf$default;
                            if (length >= str.length()) {
                                length = str.length();
                            }
                            ?? r1 = new Object() { // from class: X.1IEB

                                @SerializedName("location")
                                public Number LIZ;

                                @SerializedName("length")
                                public Number LIZIZ;

                                public final void LIZ(Number number) {
                                    this.LIZIZ = number;
                                }

                                public final void LIZIZ(Number number) {
                                    this.LIZ = number;
                                }
                            };
                            r1.LIZIZ(Integer.valueOf(iIndexOf$default));
                            r1.LIZ(Integer.valueOf(length));
                            return r1;
                        }
                        return new Object() { // from class: X.1IEB

                            @SerializedName("location")
                            public Number LIZ;

                            @SerializedName("length")
                            public Number LIZIZ;

                            public final void LIZ(Number number) {
                                this.LIZIZ = number;
                            }

                            public final void LIZIZ(Number number) {
                                this.LIZ = number;
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v7, types: [X.1IEC] */
                    /* JADX WARN: Type inference failed for: r4v0, types: [X.1IEA, java.lang.Object] */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C1624600sGl params = (C1624600sGl) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strLIZ = params.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        ArrayList arrayList = new ArrayList();
                        ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).searchIMFriend(strLIZ, arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            IBaseUser iBaseUser = (IBaseUser) it.next();
                            ?? r4 = new Object() { // from class: X.1IEA

                                @SerializedName("nickname")
                                public String LIZ;

                                @SerializedName("userId")
                                public Number LIZIZ;

                                @SerializedName("secUid")
                                public String LIZJ;

                                @SerializedName("avatarUrl")
                                public String LIZLLL;

                                @SerializedName("account")
                                public String LJ;

                                @SerializedName("highlightRange")
                                public C1IEB LJFF;

                                @SerializedName("hitType")
                                public Number LJI;

                                public final void LIZ(String str) {
                                    this.LJ = str;
                                }

                                public final void LIZIZ(String str) {
                                    this.LIZLLL = str;
                                }

                                public final void LIZJ(C1IEB c1ieb) {
                                    this.LJFF = c1ieb;
                                }

                                public final void LIZLLL(Number number) {
                                    this.LJI = number;
                                }

                                public final void LJ(String str) {
                                    this.LIZ = str;
                                }

                                public final void LJFF(String str) {
                                    this.LIZJ = str;
                                }

                                public final void LJI(Number number) {
                                    this.LIZIZ = number;
                                }
                            };
                            r4.LJI(Long.valueOf(C918490Zts.LJFF(iBaseUser.getIdString())));
                            String displayId = iBaseUser.getDisplayId();
                            if (displayId == null) {
                                displayId = "";
                            }
                            r4.LIZ(displayId);
                            String nickName = iBaseUser.getNickName();
                            if (nickName == null) {
                                nickName = "";
                            }
                            r4.LJ(nickName);
                            String avatarUrl = iBaseUser.getAvatarUrl();
                            if (avatarUrl == null) {
                                avatarUrl = "";
                            }
                            r4.LIZIZ(avatarUrl);
                            String secUid = iBaseUser.getSecUid();
                            if (secUid == null) {
                                secUid = "";
                            }
                            r4.LJFF(secUid);
                            r4.LIZLLL(Integer.valueOf(iBaseUser.getSearchType()));
                            if (iBaseUser.getSearchType() == 1) {
                                r4.LIZLLL(2);
                                r4.LIZJ(LJIIIIZZ(iBaseUser.getDisplayId(), strLIZ));
                            } else if (iBaseUser.getSearchType() == 3) {
                                r4.LIZLLL(1);
                                r4.LIZJ(LJIIIIZZ(iBaseUser.getNickName(), strLIZ));
                            }
                            arrayList2.add(r4);
                        }
                        SearchFriendResultModel searchFriendResultModel = new SearchFriendResultModel();
                        searchFriendResultModel.LIZ(SearchFriendResultModel.Code.Success);
                        ?? r0 = new Object() { // from class: X.1IEC

                            @SerializedName("users")
                            public List<C1IEA> LIZ;

                            public final void LIZ(List<C1IEA> list) {
                                this.LIZ = list;
                            }
                        };
                        r0.LIZ(arrayList2);
                        searchFriendResultModel.LIZIZ(r0);
                        finishWithResult(searchFriendResultModel);
                    }
                };
            }
        });
        map.put("sendJoinMatrixInvitation", new BaseStatefulMethod.Provider() { // from class: X.0Brw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC1411660mjJ<C1411680mjL, SendJoinMatrixInvitationResultModel>() { // from class: X.0mjK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C1411680mjL params = (C1411680mjL) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strLIZJ = params.LIZJ();
                        String str = "";
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        String strLIZ = params.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        String strLIZIZ = params.LIZIZ();
                        if (strLIZIZ != null) {
                            str = strLIZIZ;
                        }
                        ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).sendLiveMatrixInvitation(strLIZJ, str, strLIZ, new IMiddlewareHostAction.LiveMatrixInviteCallback() { // from class: X.0mjM
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v0, types: [X.0mjN] */
                            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.LiveMatrixInviteCallback
                            public final void onResult(boolean z) {
                                SendJoinMatrixInvitationResultModel sendJoinMatrixInvitationResultModel = new SendJoinMatrixInvitationResultModel();
                                if (z) {
                                    sendJoinMatrixInvitationResultModel.LIZ(SendJoinMatrixInvitationResultModel.Code.Success);
                                    ?? r1 = new Object() { // from class: X.0mjN

                                        @SerializedName("isSucceed")
                                        public Boolean LIZ;

                                        public final void LIZ(Boolean bool) {
                                            this.LIZ = bool;
                                        }
                                    };
                                    r1.LIZ(Boolean.valueOf(z));
                                    sendJoinMatrixInvitationResultModel.LIZIZ(r1);
                                    finishWithResult(sendJoinMatrixInvitationResultModel);
                                }
                            }
                        });
                    }
                };
            }
        });
        map.put("oneButtonOpenSceneAndPlayMode", new BaseStatefulMethod.Provider() { // from class: X.0Brx
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0C6W();
            }
        });
        map.put("linkminkToolsCommon", new BaseStatefulMethod.Provider() { // from class: X.0Brz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbstractC306090BsS<C306100BsT, Object>() { // from class: X.0BsR
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C306100BsT params = (C306100BsT) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C306110BsU c306110BsULIZ = params.LIZ();
                        if (c306110BsULIZ != null && Intrinsics.areEqual(c306110BsULIZ.LIZ(), Boolean.TRUE)) {
                            Application applicationLIZ = C442650HHg.LIZ();
                            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                            C02OS.LIZ(applicationLIZ, "init");
                            ActivityUtil.LIZ.getClass();
                            Context context2 = ActivityUtil.LIZLLL();
                            if (context2 == null) {
                                context2 = context.getContext();
                            }
                            Intrinsics.checkNotNull(context2);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            C02OS.LIZ(context2, "show");
                            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.INTERACT_HELPER_ENABLE;
                            Boolean bool = Boolean.TRUE;
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, bool);
                            return;
                        }
                        Context context3 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C02OS.LIZ(context3, "hide");
                        PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.INTERACT_HELPER_ENABLE;
                        Boolean bool2 = Boolean.FALSE;
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, bool2);
                    }
                };
            }
        });
        map.put("updateLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0BsW
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0Q34(false, (C0C3R) null, interfaceC945780abt);
            }
        });
        map.put("getLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0BsX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0C3J(null);
            }
        });
        map.put("reportLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0BmA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0B7C();
            }
        });
        map.put("openMvSelectPanel", new BaseStatefulMethod.Provider() { // from class: X.0Bs0
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsOpenMvSelectPanelMethod<OpenMvSelectPanelParamModel, OpenMvSelectPanelResultModel>() { // from class: X.0Bsa
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        OpenMvSelectPanelParamModel params = (OpenMvSelectPanelParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String itemId = params.getItemId();
                        if (itemId == null) {
                            itemId = "";
                        }
                        MvSelectDialog mvSelectDialog = new MvSelectDialog();
                        mvSelectDialog.injectPanelParams(itemId);
                        mvSelectDialog.show(context.getContext());
                    }
                };
            }
        });
        map.put("openChooseGuestPanel", new BaseStatefulMethod.Provider() { // from class: X.0Bs1
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsOpenChooseGuestPanelMethod<OpenChooseGuestPanelParamModel, OpenChooseGuestPanelResultModel>() { // from class: X.0BsQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        OpenChooseGuestPanelParamModel params = (OpenChooseGuestPanelParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).tryOpenChooseGuestPanelWithUsage(context.getContext(), params.getUsage(), params.getExtraParam());
                    }
                };
            }
        });
        map.put("sendGiftPlayerEvent", new BaseStatefulMethod.Provider() { // from class: X.0Brr
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsSendGiftPlayerEventMethod<SendGiftPlayerEventParamModel, SendGiftPlayerEventResultModel>() { // from class: X.0Bsg
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        SendGiftPlayerEventParamModel params = (SendGiftPlayerEventParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String type = params.getType();
                        if (type == null) {
                            type = "";
                        }
                        JsonObject extra = params.getExtra();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendGiftPlayerEvent: ");
                        sb.append(type);
                        sb.append(", ");
                        sb.append(extra);
                        ALogger.i("MultiLinkSendGiftPlayerEventMethod", StringBuilderCache.release(sb));
                        C0QGB.LJJJI.getClass();
                        C0QGB c0qgbLIZ = C0QGC.LIZ();
                        if (extra != null && c0qgbLIZ != null) {
                            c0qgbLIZ.me(type, extra, new C0QGL() { // from class: X.0Bp9
                                @Override // X.C0QGL
                                public final void LIZ(SendInteractEffectEventResultModel.Code errCode, String errMsg, JsonObject jsonObject) {
                                    SendGiftPlayerEventResultModel.Code code;
                                    Intrinsics.checkNotNullParameter(errCode, "errCode");
                                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                    SendGiftPlayerEventResultModel sendGiftPlayerEventResultModel = new SendGiftPlayerEventResultModel();
                                    if (errCode.getCode() == 1) {
                                        code = SendGiftPlayerEventResultModel.Code.Success;
                                    } else {
                                        code = SendGiftPlayerEventResultModel.Code.Failed;
                                    }
                                    sendGiftPlayerEventResultModel.setCode(code);
                                    sendGiftPlayerEventResultModel.setMsg(errMsg);
                                    sendGiftPlayerEventResultModel.setData(jsonObject);
                                    finishWithResult(sendGiftPlayerEventResultModel);
                                }
                            });
                        } else {
                            finishWithFailure();
                        }
                    }
                };
            }
        });
        map.put("sendInteractEffectEvent", new BaseStatefulMethod.Provider() { // from class: X.0Bs2
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AbsSendInteractEffectEventMethod<SendInteractEffectEventParamModel, SendInteractEffectEventResultModel>() { // from class: X.0Bsh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        SendInteractEffectEventParamModel params = (SendInteractEffectEventParamModel) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String type = params.getType();
                        if (type == null) {
                            type = "";
                        }
                        JsonObject extra = params.getExtra();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendInteractEffectEvent: ");
                        sb.append(type);
                        sb.append(", ");
                        sb.append(extra);
                        ALogger.i("MultiLinkSendInteractEffectMethod", StringBuilderCache.release(sb));
                        C0QGB.LJJJI.getClass();
                        C0QGB c0qgbLIZ = C0QGC.LIZ();
                        if (extra != null && c0qgbLIZ != null) {
                            c0qgbLIZ.me(type, extra, new C0QGL() { // from class: X.0BsP
                                @Override // X.C0QGL
                                public final void LIZ(SendInteractEffectEventResultModel.Code errCode, String errMsg, JsonObject jsonObject) {
                                    SendInteractEffectEventResultModel.Code code;
                                    Intrinsics.checkNotNullParameter(errCode, "errCode");
                                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                    SendInteractEffectEventResultModel sendInteractEffectEventResultModel = new SendInteractEffectEventResultModel();
                                    if (errCode.getCode() == 1) {
                                        code = SendInteractEffectEventResultModel.Code.Success;
                                    } else {
                                        code = SendInteractEffectEventResultModel.Code.Failed;
                                    }
                                    sendInteractEffectEventResultModel.setCode(code);
                                    sendInteractEffectEventResultModel.setMsg(errMsg);
                                    sendInteractEffectEventResultModel.setData(jsonObject);
                                    finishWithResult(sendInteractEffectEventResultModel);
                                }
                            });
                        } else {
                            finishWithFailure();
                        }
                    }
                };
            }
        });
        map.put("live.updateViewInLiveBg", new BaseStatefulMethod.Provider() { // from class: X.0Bs3
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PHT();
            }
        });
        map.put("live.closeLink", new BaseStatefulMethod.Provider() { // from class: X.0Bs4
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0Q05<C0PDR, LiveCloseLinkResultModel>() { // from class: X.0PDK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        C0C8G multiLinkComponentService;
                        boolean zBooleanValue;
                        C0PDR params = (C0PDR) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        final LiveCloseLinkResultModel liveCloseLinkResultModel = new LiveCloseLinkResultModel();
                        C0CLA c0cla = new C0CLA() { // from class: X.0PDJ
                            @Override // X.C0CA4
                            public final /* synthetic */ void A2() {
                            }

                            @Override // X.C0CLA
                            public final void A3(ILinkerMessageBridge msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.C0CLA
                            public final /* synthetic */ void B() {
                            }

                            @Override // X.InterfaceC313320C9v
                            public final void Fb(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.C0CLA
                            public final void K9(ILinkMicMessage msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.InterfaceC316280CLf
                            public final void L2(Client client, int i, long j, Object... params2) {
                                Intrinsics.checkNotNullParameter(params2, "params");
                            }

                            @Override // X.C0CLA
                            public final /* synthetic */ void LJJJJ() {
                            }

                            @Override // X.InterfaceC316050CKi
                            public final void LLFII(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.C0CLA
                            public final void LLIIII(ILinkMicMessageBridge msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.InterfaceC299950BiY
                            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                                C299920BiV.LIZ(operateType, baseCheckException);
                            }

                            @Override // X.InterfaceC299950BiY
                            public final void LLLLLLLLL(long j, OperateType operationType) {
                                Intrinsics.checkNotNullParameter(operationType, "operationType");
                            }

                            @Override // X.C0CLA
                            public final /* synthetic */ void LLLLLLLZIL() {
                            }

                            @Override // X.C0CLA
                            public final void LLLZIL(ILinkMicMessageBridge msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.C0CLA
                            public final void LLZLL(C0CLR error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                            }

                            @Override // X.InterfaceC316050CKi
                            public final void LLZZ(long j, C12M5 response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // X.InterfaceC316350CLm
                            public final void T8(int i, int i2, Exception exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                            }

                            @Override // X.C0CLA
                            public final void W2(ILinkMicMessageBridge msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.C0CA3
                            public final /* synthetic */ void W4() {
                            }

                            @Override // X.InterfaceC313320C9v
                            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                                return null;
                            }

                            @Override // X.InterfaceC316070CKk
                            public final void Z1(long j, C12M5 response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // X.InterfaceC316070CKk
                            public final void Z6(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.InterfaceC316080CKl
                            public final void ab(long j, C12M5 response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // X.InterfaceC313320C9v
                            public final void cb(long j, InterfaceC316240CLb client) {
                                Intrinsics.checkNotNullParameter(client, "client");
                            }

                            @Override // X.InterfaceC316260CLd
                            public final /* synthetic */ void g1(Client client, String str) {
                                C0C93.LIZIZ(client, str);
                            }

                            @Override // X.InterfaceC316350CLm
                            public final /* synthetic */ void ha(int i, int i2, int i3) {
                            }

                            @Override // X.InterfaceC316040CKh
                            public final void ja(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.InterfaceC316260CLd
                            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                                C0C93.LIZ(interfaceC316240CLb, str);
                            }

                            @Override // X.InterfaceC316040CKh
                            public final void n7(long j, C12M5 response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // X.InterfaceC316260CLd
                            public final /* synthetic */ void o0() {
                            }

                            @Override // X.InterfaceC316080CKl
                            public final void oe(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.InterfaceC316290CLg
                            public final void p3(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }

                            @Override // X.InterfaceC316260CLd
                            public final /* synthetic */ void q0() {
                            }

                            @Override // X.InterfaceC316290CLg
                            public final void q1(long j, Client client) {
                                Intrinsics.checkNotNullParameter(client, "client");
                            }

                            @Override // X.C0CLA
                            public final /* synthetic */ void q9() {
                            }

                            @Override // X.C0CLA
                            public final void u(ILinkMicMessageBridge msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.InterfaceC316280CLf
                            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                            }

                            @Override // X.InterfaceC316060CKj
                            public final void C2(long j, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("duration", Long.valueOf(j));
                                jsonObject.add("throwable", GsonProtectorUtils.toJsonTree(new Gson(), throwable).getAsJsonObject());
                                liveCloseLinkResultModel.LIZ(LiveCloseLinkResultModel.Code.Failed);
                                liveCloseLinkResultModel.LIZJ("failed");
                                finishWithResult(liveCloseLinkResultModel);
                            }

                            @Override // X.InterfaceC316060CKj
                            public final void e5(long j, C12M5<? extends ILeaveChannelResponse> response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("duration", Long.valueOf(j));
                                jsonObject.add("response", GsonProtectorUtils.toJsonTree(new Gson(), response).getAsJsonObject());
                                liveCloseLinkResultModel.LIZ(LiveCloseLinkResultModel.Code.Success);
                                liveCloseLinkResultModel.LIZJ("success");
                                liveCloseLinkResultModel.LIZIZ(jsonObject);
                                finishWithResult(liveCloseLinkResultModel);
                            }
                        };
                        IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
                        if (iMultiLinkInternalService != null && (multiLinkComponentService = iMultiLinkInternalService.getMultiLinkComponentService()) != null) {
                            InterfaceC313400CAd interfaceC313400CAdMw = multiLinkComponentService.mw();
                            if (interfaceC313400CAdMw != null) {
                                interfaceC313400CAdMw.LJIJJ(c0cla, false);
                            }
                            InterfaceC313180C9h interfaceC313180C9hGh = multiLinkComponentService.Gh();
                            if (interfaceC313180C9hGh != null) {
                                String strLIZ = params.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "leave_normally";
                                }
                                Boolean boolLIZIZ = params.LIZIZ();
                                if (boolLIZIZ != null) {
                                    zBooleanValue = boolLIZIZ.booleanValue();
                                } else {
                                    zBooleanValue = true;
                                }
                                interfaceC313180C9hGh.LIZLLL(strLIZ, zBooleanValue);
                            }
                        }
                    }
                };
            }
        });
        map.put("reportAggregateALog", new BaseStatefulMethod.Provider() { // from class: X.0Bs5
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C306300Bsn();
            }
        });
        return map;
    }
}
