package X;

import O.O;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS64S0400000_30;
import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420660mxp extends C497950JXy {
    public InterfaceC1417500msj a;

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final int getResultCode() {
        return 120;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void dismissCaptcha() {
        SecApiImpl.LIZ().dismissCaptcha();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final HashMap<String, String> getVerifyParams() {
        return LiveOuterService.LLLLLLIL().LJJJJZ().LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final String getReturnUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppLog.getAppId());
        sb.append("://zhimaVerify");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final Intent getVerifyActivityIntent(Context context) {
        return LiveHostOuterService.LJ().getVerifyActivityIntent(context);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void syncVerifyResult(LiveRealStartEvent liveRealStartEvent) {
        if (this.a != null && liveRealStartEvent != null) {
            if (TextUtils.equals(liveRealStartEvent.mEnterFrom, "live_take") || TextUtils.equals(liveRealStartEvent.mEnterFrom, "risk_live_take")) {
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                if (C1420670mxq.LJI.LJFF) {
                    ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "callback syncVerifyResult is hooked, because cert is use 3.0");
                    return;
                }
            }
            this.a.LIZIZ(liveRealStartEvent);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void safeRegisterOnCreate(Object obj, LifecycleOwner lifecycleOwner) {
        EventBusWrapper.safeRegisterOnCreate(obj, lifecycleOwner);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final Single<String> startTwiceVerify(Activity activity, String str) {
        return LiveHostOuterService.LJ().startTwiceVerify(activity, str);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final Single<String> startTwiceVerifyWithDialog(Activity activity, String str) {
        return LiveHostOuterService.LJ().LJJLIIIJ(activity, str);
    }

    public static void LIZJ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("event_type", str);
        if (!str2.isEmpty()) {
            map.put("action_type", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_page_anchor_agreement_popup", map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "logAnchorAgreementPopup", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void showCaptcha(Activity activity, int i, final InterfaceC1420710mxu interfaceC1420710mxu) {
        SecApiImpl.LIZ().popCaptcha(activity, i, new C825810WKy() { // from class: X.0mxs
            @Override // X.C825810WKy
            public final void onResult(boolean z, int i2) {
                InterfaceC1420710mxu interfaceC1420710mxu2 = interfaceC1420710mxu;
                if (interfaceC1420710mxu2 == null) {
                    return;
                }
                if (z) {
                    interfaceC1420710mxu2.onSuccess();
                } else {
                    interfaceC1420710mxu2.onFailure(i2);
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void showCaptchaV2(Activity activity, String str, final InterfaceC1420710mxu interfaceC1420710mxu) {
        SecApiImpl.LIZ().popCaptchaV2(activity, str, new C825810WKy() { // from class: X.0mxt
            @Override // X.C825810WKy
            public final void onResult(boolean z, int i) {
                InterfaceC1420710mxu interfaceC1420710mxu2 = interfaceC1420710mxu;
                if (interfaceC1420710mxu2 == null) {
                    return;
                }
                if (z) {
                    interfaceC1420710mxu2.onSuccess();
                } else {
                    interfaceC1420710mxu2.onFailure(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void verifyForStartLive(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj) throws ExecutionException, JSONException, InterruptedException {
        boolean z;
        if (bundle != null) {
            String string = bundle.getString("live_type");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            C1420670mxq c1420670mxq = C1420670mxq.LJI;
            c1420670mxq.LIZIZ = string;
            String string2 = bundle.getString("enter_from", "live_take");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZJ = string2;
            String string3 = bundle.getString("account_type", "");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZLLL = string3;
            z = bundle.getBoolean("is_half_screen", false);
            boolean z2 = bundle.getBoolean("use_new_cert_api", false);
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LJFF = z2;
        } else {
            z = false;
        }
        LJ(activity, str, interfaceC1417500msj, z, null);
    }

    public final void LIZIZ(final Activity activity, final InterfaceC1417500msj interfaceC1417500msj, LiveVerifyChecklist liveVerifyChecklist, final String str, final InterfaceC1415490mpU interfaceC1415490mpU) throws JSONException {
        String str2;
        if (activity == null) {
            return;
        }
        final HashMap<String, String> map = new HashMap<>();
        int i = liveVerifyChecklist.verify_risklevel;
        boolean z = true;
        if (i == 2 || i != 1) {
            str2 = "webcast_common";
        } else {
            str2 = "verify_three_element_mobile_with_face";
        }
        if (!TextUtils.equals("risk_live_take", str) && !TextUtils.equals("e_commerce_live", str)) {
            if (!TextUtils.equals("video_chatroom", str) && !TextUtils.equals("guest_connection", str) && !TextUtils.equals("video_friend_room", str) && !TextUtils.equals("voice_singroom", str) && !TextUtils.equals("audio_chat_room", str)) {
                z = false;
            }
            if (Boolean.valueOf(z).booleanValue() || Boolean.valueOf(TextUtils.equals("pk_room", str)).booleanValue()) {
                map.put("flow", "webcast_common");
                map.put(Scene.SCENE_SERVICE, str);
            } else {
                map.put("flow", str2);
                map.put(Scene.SCENE_SERVICE, "live_take");
            }
        } else {
            str2 = "webcast_risk_auth";
            map.put("flow", "webcast_risk_auth");
            map.put(Scene.SCENE_SERVICE, "risk_live_take");
        }
        map.put("enter_from", str);
        if (!TextUtils.isEmpty(liveVerifyChecklist.ticket)) {
            map.put("ticket", liveVerifyChecklist.ticket);
        }
        InterfaceC1420540mxd interfaceC1420540mxd = (InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerStartFaceLive, flow = ");
        sb.append(str2);
        sb.append("， enterFrom = ");
        sb.append(str);
        interfaceC1420540mxd.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", str);
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            jSONObject2.put("live_type", C1420670mxq.LJI.LIZIZ);
            jSONObject.put("event_params", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv116", "innstfacliv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_anchor_verify_page_show", map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "innerStartFaceLive", "(Landroid/app/Activity;Lcom/bytedance/android/livehostapi/business/depend/IStartLiveVerifyCallback;Lcom/ss/android/ugc/aweme/live/model/LiveVerifyChecklist;Ljava/lang/String;Lcom/bytedance/android/livehostapi/business/depend/ILiveTakePageVerifyCallback;)V", "0");
        doFaceLive(activity, null, map, jSONObject, false, new InterfaceC1416530mrA() { // from class: X.0msn
            @Override // X.InterfaceC1416530mrA
            public final void LIZ(C1417240msJ c1417240msJ) {
                HashMap map2 = new HashMap();
                C1417220msH c1417220msH = c1417240msJ.LIZ;
                if (c1417220msH != null) {
                    ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "innerStartFaceLive, certStatus = " + c1417220msH.LIZ + ", manulStatus = " + c1417220msH.LIZIZ + ", ageRange = " + c1417220msH.LIZJ);
                    if (c1417220msH.LIZ == 1) {
                        map2.put("status", "success");
                    } else {
                        map2.put("status", "fail");
                    }
                }
                ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "innerStartFaceLive, errorCode = " + c1417240msJ.LIZIZ + ", enterFrom = " + str + ", errorMsg = " + c1417240msJ.LIZJ);
                map2.put(MiPushCommandMessage.KEY_REASON, String.valueOf(c1417240msJ.LIZIZ));
                map2.put("error_msg", c1417240msJ.LIZJ);
                InterfaceC1415490mpU interfaceC1415490mpU2 = interfaceC1415490mpU;
                if (interfaceC1415490mpU2 != null) {
                    interfaceC1415490mpU2.LIZ(c1417240msJ);
                }
                if (interfaceC1417500msj != null) {
                    ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "callback is has set");
                    interfaceC1417500msj.LIZLLL(c1417240msJ);
                    if (c1417240msJ.LIZ() && !TextUtils.equals("from_small_game", str)) {
                        new C18B4();
                        C18B4.LJI(activity);
                    }
                } else if (c1417240msJ.LIZ()) {
                    C18B4 c18b4 = new C18B4();
                    Activity activity2 = activity;
                    String str3 = str;
                    C1420630mxm c1420630mxm = new C1420630mxm(0);
                    if (c18b4.LJ(str3)) {
                        c1420630mxm.LIZIZ = false;
                    }
                    EventBusWrapper.post(c1420630mxm);
                    C18B4.LJI(activity2);
                }
                map2.put("enter_from", str);
                map2.put("flow", map.get("flow"));
                map2.put(Scene.SCENE_SERVICE, map.get(Scene.SCENE_SERVICE));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_anchor_verify_result", map2, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify$1", "onVerifyResult", "(Lcom/bytedance/android/livehostapi/business/depend/LiveCertResult;)V", "0");
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void verifyForStartLive(Context context, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj) throws ExecutionException, JSONException, InterruptedException {
        Activity currentActivity;
        ExperimentManager.LJ();
        if (bundle != null) {
            String string = bundle.getString("live_type");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            C1420670mxq c1420670mxq = C1420670mxq.LJI;
            c1420670mxq.LIZIZ = string;
            String string2 = bundle.getString("enter_from", "live_take");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZJ = string2;
            String string3 = bundle.getString("account_type", "");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZLLL = string3;
            boolean z = bundle.getBoolean("use_new_cert_api", false);
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LJFF = z;
        }
        this.a = interfaceC1417500msj;
        C1420650mxo c1420650mxoLJJJJZ = LiveOuterService.LLLLLLIL().LJJJJZ();
        LiveVerifyChecklist liveVerifyChecklist = (LiveVerifyChecklist) GsonUtil.fromJson(str, LiveVerifyChecklist.class);
        c1420650mxoLJJJJZ.getClass();
        C1420670mxq c1420670mxq2 = C1420670mxq.LJI;
        c1420670mxq2.LIZ = liveVerifyChecklist;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        LiveVerifyChecklist liveVerifyChecklist2 = c1420670mxq2.LIZ;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        boolean z2 = c1420670mxq2.LJFF;
        if (liveVerifyChecklist2.realname_verify != 1 && liveVerifyChecklist2.is_phone_binded) {
            C1420650mxo c1420650mxoLJJJJZ2 = LiveOuterService.LLLLLLIL().LJJJJZ();
            int i2 = liveVerifyChecklist2.realname_verify;
            c1420650mxoLJJJJZ2.getClass();
            if (i2 == 2 || i2 == 1) {
                if (liveVerifyChecklist2.live_agreement) {
                    if (liveVerifyChecklist2.live_answer) {
                        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                        c1420670mxq2.LJ = 0;
                        EventBusWrapper.post(new C1420630mxm());
                        return;
                    } else if (liveVerifyChecklist2.live_answer) {
                        return;
                    }
                }
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                c1420670mxq2.LJ = 2;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d229a, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m2a), new ACListenerS79S0100000_42(context, 44));
                HashMap map = new HashMap(1);
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                map.put("live_type", c1420670mxq2.LIZIZ);
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setIcon(R.drawable.__res_0x7f0843d2);
                builder.setCustomView(viewInflate);
                builder.setPositiveButton(R.string.__res_0x7f1153a6, new ACListenerS64S0400000_30(this, liveVerifyChecklist2, map, interfaceC1417500msj, 4));
                builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS257S0200000_30(this, interfaceC1417500msj, 23));
                builder.create().showDmtDialog();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_agreement_show", map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "verifyForStartLive", "(Landroid/content/Context;ILjava/lang/String;Landroid/os/Bundle;Lcom/bytedance/android/livehostapi/business/depend/IStartLiveVerifyCallback;)V", "0");
                LIZJ("show", "");
                return;
            }
        }
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        c1420670mxq2.LJ = 1;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        String str2 = c1420670mxq2.LIZJ;
        if (z2) {
            if (context instanceof Activity) {
                currentActivity = (Activity) context;
            } else {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            LIZIZ(currentActivity, interfaceC1417500msj, liveVerifyChecklist2, str2, null);
        } else {
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/zhima/");
            sb.append(c1420670mxq2.LIZ());
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullExpressionValue(strRelease, "getUrlZhima(...)");
            c2249061Cth.LJIIIZ(strRelease);
        }
        if (interfaceC1417500msj == null) {
            return;
        }
        interfaceC1417500msj.LIZ();
    }

    public final void LJ(Activity activity, String str, InterfaceC1417500msj interfaceC1417500msj, boolean z, InterfaceC1415490mpU interfaceC1415490mpU) throws ExecutionException, JSONException, InterruptedException {
        ExperimentManager.LJ();
        this.a = interfaceC1417500msj;
        C1420650mxo c1420650mxoLJJJJZ = LiveOuterService.LLLLLLIL().LJJJJZ();
        LiveVerifyChecklist liveVerifyChecklist = (LiveVerifyChecklist) GsonUtil.fromJson(str, LiveVerifyChecklist.class);
        c1420650mxoLJJJJZ.getClass();
        C1420670mxq c1420670mxq = C1420670mxq.LJI;
        c1420670mxq.LIZ = liveVerifyChecklist;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        LiveVerifyChecklist liveVerifyChecklist2 = c1420670mxq.LIZ;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        boolean z2 = c1420670mxq.LJFF;
        if (liveVerifyChecklist2 == null) {
            return;
        }
        if (liveVerifyChecklist2.realname_verify != 1 && liveVerifyChecklist2.is_phone_binded) {
            C1420650mxo c1420650mxoLJJJJZ2 = LiveOuterService.LLLLLLIL().LJJJJZ();
            int i = liveVerifyChecklist2.realname_verify;
            c1420650mxoLJJJJZ2.getClass();
            if (i == 2 || i == 1) {
                if (liveVerifyChecklist2.live_agreement) {
                    if (liveVerifyChecklist2.live_answer) {
                        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                        c1420670mxq.LJ = 0;
                        EventBusWrapper.post(new C1420630mxm());
                        if (interfaceC1417500msj != null) {
                            interfaceC1417500msj.LIZJ(LiveOuterService.LLLLLLIL().LJJJJZ().LIZ());
                            return;
                        }
                        return;
                    }
                    if (liveVerifyChecklist2.live_answer) {
                        return;
                    }
                }
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                c1420670mxq.LJ = 2;
                View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d229a, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m2a), new ACListenerS79S0100000_42(activity, 43));
                HashMap map = new HashMap(1);
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                map.put("live_type", c1420670mxq.LIZIZ);
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                builder.setIcon(R.drawable.__res_0x7f0843d2);
                builder.setCustomView(viewInflate);
                builder.setPositiveButton(R.string.__res_0x7f1153a6, new ACListenerS64S0400000_30(this, liveVerifyChecklist2, map, interfaceC1417500msj, 3));
                builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS554S0100000_30(this, 82));
                builder.create().showDmtDialog();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_agreement_show", map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "verifyForStartLiveWithCallBack", "(Landroid/app/Activity;ILjava/lang/String;Lcom/bytedance/android/livehostapi/business/depend/IStartLiveVerifyCallback;ZLcom/bytedance/android/livehostapi/business/depend/ILiveTakePageVerifyCallback;)V", "0");
                LIZJ("show", "");
                return;
            }
        }
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        c1420670mxq.LJ = 1;
        LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
        String str2 = c1420670mxq.LIZJ;
        if (TextUtils.equals("risk_live_take", str2)) {
            if (z2) {
                LIZIZ(activity, interfaceC1417500msj, liveVerifyChecklist2, str2, interfaceC1415490mpU);
            } else {
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("flow", "webcast_risk_auth");
                map2.put(Scene.SCENE_SERVICE, "risk_live_take");
                CertServiceImpl.LJII().startBytedCertFlow(activity, map2, new IAwemeCert.ICertResultCallbackProxy() { // from class: X.0mxr
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final void onCertResult(int i2, String str3, BaseResult baseResult) {
                    }
                });
            }
        } else if (z) {
            if (z2) {
                LIZIZ(activity, interfaceC1417500msj, liveVerifyChecklist2, str2, interfaceC1415490mpU);
            } else {
                LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                boolean zLIZJ = C1279010jHM.LIZJ(activity, "live");
                Uri.Builder builderAppendQueryParameter = Uri.parse("https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?hide_nav_bar=1&__live_platform__=webcast").buildUpon().appendQueryParameter("intercept_back", ProfileManager.VERSION).appendQueryParameter("account_type", c1420670mxq.LIZLLL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(zLIZJ);
                sb.append("");
                String str3 = "sslocal://webcast_webview?url=" + Uri.encode(builderAppendQueryParameter.appendQueryParameter("isArtiCertification", StringBuilderCache.release(sb)).appendQueryParameter("type", c1420670mxq.LIZ()).build().toString()) + "?pull_down_close=1&show_back=1&width_percent=100&height_percent=50&pull_down_indicator_color=white&type=popup&gravity=bottom&radius=8&hide_more=0&hide_nav_bar=0&hide_status_bar=0";
                Intrinsics.checkNotNullExpressionValue(str3, "getHalfScreenVerifySchema(...)");
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    liveService.handleSchema(activity, Uri.parse(str3));
                }
            }
        } else if (z2) {
            LIZIZ(activity, interfaceC1417500msj, liveVerifyChecklist2, str2, interfaceC1415490mpU);
        } else {
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://aweme/zhima/");
            sb2.append(c1420670mxq.LIZ());
            String strRelease = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullExpressionValue(strRelease, "getUrlZhima(...)");
            c2249061Cth.LJIIIZ(strRelease);
        }
        if (interfaceC1417500msj == null) {
            return;
        }
        interfaceC1417500msj.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public final void verifyForStartLiveFromTakePage(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj, InterfaceC1415490mpU interfaceC1415490mpU) throws ExecutionException, JSONException, InterruptedException {
        boolean z;
        if (bundle != null) {
            String string = bundle.getString("live_type");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            C1420670mxq c1420670mxq = C1420670mxq.LJI;
            c1420670mxq.LIZIZ = string;
            String string2 = bundle.getString("enter_from", "live_take");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZJ = string2;
            String string3 = bundle.getString("account_type", "");
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LIZLLL = string3;
            z = bundle.getBoolean("is_half_screen", false);
            boolean z2 = bundle.getBoolean("use_new_cert_api", false);
            LiveOuterService.LLLLLLIL().LJJJJZ().getClass();
            c1420670mxq.LJFF = z2;
        } else {
            z = false;
        }
        LJ(activity, str, interfaceC1417500msj, z, interfaceC1415490mpU);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify, com.bytedance.android.livehostapi.business.IMiddlewareHostVerify
    public final void doFaceLive(Context context, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, boolean z, final InterfaceC1416530mrA interfaceC1416530mrA) throws JSONException {
        String str;
        JSONObject jSONObjectOptJSONObject;
        Context currentActivity = context;
        if (!(currentActivity instanceof Activity)) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity == null) {
            return;
        }
        if (!map2.containsKey("cert_app_id")) {
            map2.put("cert_app_id", String.valueOf(AppContextManager.INSTANCE.getAppId()));
        }
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params")) != null) {
            map2.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
        }
        map2.put("use_new_api", "true");
        final JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status_code", 0);
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject2.put("face_only", String.valueOf(z));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv116", "most", "org/json/JSONException", ProfileManager.VERSION);
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).e("[LiveVerifyFullTracer]", O.C("generateReportParams, ", e.toString()));
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.liveVerifyMonitor("ttlive_cert_new_monitor_start", jSONObject2);
        }
        if (z) {
            String str2 = "";
            if (map == null) {
                str = "";
            } else {
                if (map.get("identity_code") == null) {
                    str = "";
                } else {
                    str = map.get("identity_code");
                }
                if (map.get("identity_name") != null) {
                    str2 = map.get("identity_name");
                }
            }
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "doFaceLive only is called start");
            CertServiceImpl.LJII().LIZIZ(currentActivity, str2, str, map2, new IAwemeCert.ICertResultCallbackProxy<FaceLiveResult>() { // from class: X.0mxV
                /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCertResult(int r15, java.lang.String r16, com.ss.android.ugc.aweme.cert_api.model.BaseResult r17) throws org.json.JSONException {
                    /*
                        r14 = this;
                        r3 = r17
                        com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult r3 = (com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult) r3
                        java.lang.Class<X.0mxd> r0 = X.InterfaceC1420540mxd.class
                        com.bytedance.android.live.base.IService r2 = X.C937420aOP.LIZIZ(r0)
                        X.0mxd r2 = (X.InterfaceC1420540mxd) r2
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "errorCode = "
                        r1.append(r0)
                        r10 = r15
                        r1.append(r10)
                        java.lang.String r0 = ", errorMsg = "
                        r1.append(r0)
                        r11 = r16
                        r1.append(r11)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r4 = "[LiveVerifyFullTracer]"
                        r2.i(r4, r0)
                        org.json.JSONObject r8 = r2
                        java.lang.String r6 = "remained_times"
                        java.lang.String r5 = "1"
                        java.lang.String r2 = "org/json/JSONException"
                        if (r8 == 0) goto L96
                        X.0mxp r0 = r14.c
                        r0.getClass()
                        java.lang.String r0 = "status_code"
                        r8.put(r0, r10)     // Catch: org.json.JSONException -> L66
                        if (r11 == 0) goto L47
                        java.lang.String r0 = "errorMsg"
                        r8.put(r0, r11)     // Catch: org.json.JSONException -> L66
                    L47:
                        if (r3 == 0) goto L8b
                        java.lang.String r0 = r3.getTicket()     // Catch: org.json.JSONException -> L66
                        if (r0 == 0) goto L58
                        java.lang.String r1 = "ticket"
                        java.lang.String r0 = r3.getTicket()     // Catch: org.json.JSONException -> L66
                        r8.put(r1, r0)     // Catch: org.json.JSONException -> L66
                    L58:
                        java.lang.Integer r0 = r3.getRemainedTimes()     // Catch: org.json.JSONException -> L66
                        if (r0 == 0) goto L8b
                        java.lang.Integer r0 = r3.getRemainedTimes()     // Catch: org.json.JSONException -> L66
                        r8.put(r6, r0)     // Catch: org.json.JSONException -> L66
                        goto L8b
                    L66:
                        r9 = move-exception
                        java.lang.String r1 = "c.s.a.u.aw.l.liv3.liv116"
                        java.lang.String r0 = "mofac6fin2"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r2, r5)
                        java.lang.Class<X.0mxd> r0 = X.InterfaceC1420540mxd.class
                        com.bytedance.android.live.base.IService r7 = X.C937420aOP.LIZIZ(r0)
                        X.0mxd r7 = (X.InterfaceC1420540mxd) r7
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        java.lang.String r0 = "monitorFinished, "
                        r1.<init>(r0)
                        java.lang.String r0 = r9.toString()
                        r1.append(r0)
                        java.lang.String r0 = r1.toString()
                        r7.e(r4, r0)
                    L8b:
                        com.bytedance.android.livesdkapi.service.ILiveService r1 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
                        if (r1 == 0) goto L96
                        java.lang.String r0 = "ttlive_cert_new_monitor_result"
                        r1.liveVerifyMonitor(r0, r8)
                    L96:
                        X.0mrA r0 = r3
                        if (r0 == 0) goto Led
                        org.json.JSONObject r13 = new org.json.JSONObject
                        r13.<init>()
                        if (r3 == 0) goto Le0
                        java.lang.Integer r0 = r3.getRemainedTimes()     // Catch: org.json.JSONException -> Lb9
                        if (r0 == 0) goto Lae
                        java.lang.Integer r0 = r3.getRemainedTimes()     // Catch: org.json.JSONException -> Lb9
                        r13.put(r6, r0)     // Catch: org.json.JSONException -> Lb9
                    Lae:
                        java.lang.String r0 = r3.getTicket()     // Catch: org.json.JSONException -> Lb9
                        if (r0 == 0) goto Le0
                        java.lang.String r12 = r3.getTicket()     // Catch: org.json.JSONException -> Lb9
                        goto Le2
                    Lb9:
                        r3 = move-exception
                        java.lang.String r1 = "c.s.a.u.aw.l.liv3.LiveHostVerify$4"
                        java.lang.String r0 = "onCertResult"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
                        java.lang.Class<X.0mxd> r0 = X.InterfaceC1420540mxd.class
                        com.bytedance.android.live.base.IService r2 = X.C937420aOP.LIZIZ(r0)
                        X.0mxd r2 = (X.InterfaceC1420540mxd) r2
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "doFaceLive, "
                        r1.append(r0)
                        java.lang.String r0 = r3.toString()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.e(r4, r0)
                    Le0:
                        java.lang.String r12 = ""
                    Le2:
                        X.0mrA r0 = r3
                        X.0msJ r8 = new X.0msJ
                        r9 = 0
                        r8.<init>(r9, r10, r11, r12, r13)
                        r0.LIZ(r8)
                    Led:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1420460mxV.onCertResult(int, java.lang.String, com.ss.android.ugc.aweme.cert_api.model.BaseResult):void");
                }
            });
            return;
        }
        ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "doFaceLive full link is called start");
        CertServiceImpl.LJII().startBytedCertFlow(currentActivity, map2, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.0mxU
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
            public final void onCertResult(int i, String str3, BaseResult baseResult) throws JSONException {
                AwemeCertResult awemeCertResult = (AwemeCertResult) baseResult;
                InterfaceC1420540mxd interfaceC1420540mxd = (InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorCode = ");
                sb.append(i);
                sb.append(", errorMsg = ");
                sb.append(str3);
                interfaceC1420540mxd.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    this.c.getClass();
                    try {
                        jSONObject3.put("status_code", i);
                        if (str3 != null) {
                            jSONObject3.put("errorMsg", str3);
                        }
                        if (awemeCertResult != null) {
                            if (awemeCertResult.getTicket() != null) {
                                jSONObject3.put("ticket", awemeCertResult.getTicket());
                            }
                            jSONObject3.put("cert_status", awemeCertResult.getCertStatus());
                            jSONObject3.put("manual_status", awemeCertResult.getManualStatus());
                            jSONObject3.put("age_range", awemeCertResult.getAgeRange());
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv116", "mofaclivfin2", "org/json/JSONException", ProfileManager.VERSION);
                        ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).e("[LiveVerifyFullTracer]", "monitorFinished, " + e2.toString());
                    }
                    ILiveService liveService2 = TTLiveService.getLiveService();
                    if (liveService2 != null) {
                        liveService2.liveVerifyMonitor("ttlive_cert_new_monitor_result", jSONObject3);
                    }
                }
                if (interfaceC1416530mrA != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    if (awemeCertResult != null) {
                        InterfaceC1420540mxd interfaceC1420540mxd2 = (InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("certStatus = ");
                        sb2.append(awemeCertResult.getCertStatus());
                        sb2.append(", manualStatus = ");
                        sb2.append(awemeCertResult.getManualStatus());
                        sb2.append(", ageRang = ");
                        sb2.append(awemeCertResult.getAgeRange());
                        interfaceC1420540mxd2.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb2));
                        interfaceC1416530mrA.LIZ(new C1417240msJ(new C1417220msH(awemeCertResult.getCertStatus(), awemeCertResult.getManualStatus(), awemeCertResult.getAgeRange()), i, str3, "", jSONObject4));
                        return;
                    }
                    interfaceC1416530mrA.LIZ(new C1417240msJ(new C1417220msH(), i, str3, "", jSONObject4));
                }
            }
        });
    }
}
