package X;

import Y.ACListenerS531S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareLiveSDKService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostVerify;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.strategy.StrategyCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ms7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417120ms7 {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public C1417260msL LIZLLL;
    public boolean LJ;

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" no valid activity.");
        ALogger.w("ServerPermissionHandler", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(int i) {
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL != null) {
            C07TI.LIZ(C1295704vQ.LIZ(activityLIZLLL), i, new InterfaceC1034210cuW() { // from class: X.0CJh
                @Override // X.InterfaceC1034210cuW
                public final void LIZ(boolean z) {
                    if (z) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b07);
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        C274780Aj3 c274780Aj3 = new C274780Aj3();
                        c274780Aj3.LJ = "guest_connection";
                        middlewareLiveLoggerInst.sendLog("livesdk_guest_connection_phone_bind_success", IRoom.class, c274780Aj3);
                        this.LIZ.LIZIZ.invoke();
                    }
                }
            });
        } else {
            LIZIZ("onBindPhoneError");
        }
    }

    public static String LIZ(String str) {
        String str2;
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 1) {
            if (currentScene != 5) {
                if (currentScene != 8) {
                    if (currentScene != 12) {
                        str2 = "guest_connection";
                    } else {
                        str2 = "video_friend_room";
                    }
                } else {
                    str2 = "video_chatroom";
                }
            } else {
                str2 = "audio_chat_room";
            }
        } else {
            str2 = "pk_room";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source=");
        sb.append(str);
        sb.append(", enterFrom=");
        sb.append(str2);
        ALogger.i("ServerPermissionHandler", StringBuilderCache.release(sb));
        return str2;
    }

    /* JADX WARN: Type inference failed for: r0v52, types: [X.0msL] */
    public final void LIZJ(Throwable th) {
        C1417100ms5 c1417100ms5;
        if (th != null && (th instanceof ApiServerException)) {
            ApiServerException apiServerException = (ApiServerException) th;
            switch (apiServerException.getErrorCode()) {
                case 20048:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL = ActivityUtil.LIZLLL();
                    if (activityLIZLLL != null) {
                        HashMap map = new HashMap();
                        map.put("verify_type", "underage");
                        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_show", map, IRoom.class, C274780Aj3.class);
                        LiveDialog.Builder builder = new LiveDialog.Builder(activityLIZLLL, 0);
                        builder.LIZ.LJIIJ = true;
                        builder.LJI(R.string.__res_0x7f119ce1);
                        builder.LIZIZ(0, R.string.__res_0x7f119d62, new ACListenerS554S0100000_30(this, 54));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
                        break;
                    } else {
                        LIZIZ("onUnderageError");
                        break;
                    }
                case 20089:
                    LIZLLL(20089);
                    break;
                case 30010:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL2 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL2 != null) {
                        HashMap map2 = new HashMap();
                        map2.put("verify_type", "realname");
                        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_show", map2, IRoom.class, C274780Aj3.class);
                        try {
                            c1417100ms5 = (C1417100ms5) GsonHelper.get().fromJson(apiServerException.getExtra(), C1417100ms5.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.per.ser39", "orea1naer", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("ServerPermissionHandler", e);
                            ALogger.d("ServerPermissionHandler", apiServerException.getExtra());
                            c1417100ms5 = null;
                        }
                        Activity activityLIZ = C1295704vQ.LIZ(activityLIZLLL2);
                        Bundle bundle = new Bundle();
                        bundle.putString("enter_from", LIZ("real_name"));
                        bundle.putBoolean("use_new_cert_api", true);
                        this.LIZLLL = new InterfaceC1417500msj() { // from class: X.0msL
                            @Override // X.InterfaceC1417500msj
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC1417500msj
                            public final void LIZJ(HashMap<String, String> map3) {
                            }

                            @Override // X.InterfaceC1417500msj
                            public final void onCancel() {
                                this.LIZ.LIZJ.invoke();
                            }

                            @Override // X.InterfaceC1417500msj
                            public final void LIZIZ(LiveRealStartEvent liveRealStartEvent) {
                                if (((Boolean) C0Q6W.LJIIJJI.getValue(null, C0Q6W.LIZ[10])).booleanValue()) {
                                    return;
                                }
                                ALogger.e("IStartLiveVerifyCallback", "onVerifySuccess in ServerPermissionHandler");
                                if (liveRealStartEvent != null && liveRealStartEvent.LIZIZ()) {
                                    this.LIZ.LIZIZ.invoke();
                                } else {
                                    this.LIZ.LIZJ.invoke();
                                }
                            }

                            @Override // X.InterfaceC1417500msj
                            public final void LIZLLL(C1417240msJ c1417240msJ) {
                                Integer numValueOf;
                                Integer numValueOf2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onVerifySuccess in ServerPermissionHandler, certstatus = ");
                                C1417220msH c1417220msH = c1417240msJ.LIZ;
                                Integer numValueOf3 = null;
                                if (c1417220msH != null) {
                                    numValueOf = Integer.valueOf(c1417220msH.LIZ);
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                sb.append(", manualStatus = ");
                                C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                                if (c1417220msH2 != null) {
                                    numValueOf2 = Integer.valueOf(c1417220msH2.LIZIZ);
                                } else {
                                    numValueOf2 = null;
                                }
                                sb.append(numValueOf2);
                                sb.append(", ageRange = ");
                                C1417220msH c1417220msH3 = c1417240msJ.LIZ;
                                if (c1417220msH3 != null) {
                                    numValueOf3 = Integer.valueOf(c1417220msH3.LIZJ);
                                }
                                sb.append(numValueOf3);
                                ALogger.e("IStartLiveVerifyCallback", StringBuilderCache.release(sb));
                                if (c1417240msJ.LIZ()) {
                                    this.LIZ.LIZIZ.invoke();
                                } else {
                                    this.LIZ.LIZJ.invoke();
                                }
                            }
                        };
                        IMiddlewareLiveSDKService iMiddlewareLiveSDKService = (IMiddlewareLiveSDKService) ServiceManager.LJIIJ(IMiddlewareLiveSDKService.class);
                        String prompt = apiServerException.getPrompt();
                        if (prompt == null) {
                            prompt = "";
                        }
                        iMiddlewareLiveSDKService.handleRealNameConflict(activityLIZ, 111, c1417100ms5, bundle, prompt, this.LIZLLL);
                        break;
                    } else {
                        LIZIZ("onRealNameError");
                        break;
                    }
                case 31002:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL3 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL3 != null) {
                        ExceptionUtils.handleException(activityLIZLLL3, th);
                        break;
                    } else {
                        LIZIZ("onCheckPermissionFailed");
                        break;
                    }
                case StrategyCenter.ALGO_CONFIG_STRING_SMART_RANGE_REQUEST /* 31009 */:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL4 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL4 != null) {
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class);
                        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(activityLIZLLL4);
                        Intrinsics.checkNotNull(fragmentActivityLIZIZ);
                        Single<Boolean> singleObserveOn = iMiddlewareUserService.ensureVcdAuthorized(fragmentActivityLIZIZ, VcdAuthorizationSource.LINK_IN_ROOM).observeOn(AndroidSchedulers.mainThread());
                        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(25);
                        if (((InterfaceC1419000mv9) singleObserveOn.filter(new Predicate(aFLambdaS365S0000000_12) { // from class: X.0mmw
                            public final /* synthetic */ Function1 a;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_12, "function");
                                this.a = aFLambdaS365S0000000_12;
                            }

                            @Override // io.reactivex.functions.Predicate
                            public final /* synthetic */ boolean test(Object obj) {
                                return ((Boolean) this.a.invoke(obj)).booleanValue();
                            }
                        }).LJFF(C1634230sWI.LJ(C1295704vQ.LIZIZ(activityLIZLLL4)))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 853), 374)) != null) {
                        }
                    }
                    LIZIZ("onVcdAuthorizationError");
                    break;
                case 31011:
                    this.LIZJ.invoke();
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL5 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL5 == null || ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(activityLIZLLL5)))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS479S0200000_6(activityLIZLLL5, this, 31), 374), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(85), 374)) == null) {
                        LIZIZ("handleBannedError");
                        break;
                    }
                    break;
                case 4002168:
                    LIZLLL(4002168);
                    break;
                case 4004091:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL6 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL6 != null) {
                        apiServerException.setBlockNotice(true);
                        ExceptionUtils.handleException(activityLIZLLL6, apiServerException);
                        break;
                    } else {
                        LIZIZ("onCheckPermissionFailed");
                        break;
                    }
                case 4004272:
                    ActivityUtil.LIZ.getClass();
                    final Activity activityLIZLLL7 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL7 != null) {
                        final HashMap map3 = new HashMap();
                        final String strLIZ = LIZ("face_verify");
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_face_recognition_show", map3, new Object[0]);
                        SpannableString spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11b1e1));
                        spannableString.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061e23)), 0, spannableString.length(), 33);
                        C1456850nuC c1456850nuC = new C1456850nuC(activityLIZLLL7, 2);
                        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a8b;
                        c1456860nuD.LJIJI = false;
                        c1456850nuC.LJI(R.string.__res_0x7f11b1e8);
                        c1456850nuC.LIZIZ(R.string.__res_0x7f11b1e4);
                        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new ACListenerS531S0100000_2(map3, 7));
                        c1456850nuC.LJFF(spannableString, new DialogInterface.OnClickListener() { // from class: X.0mms
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialog, int i) {
                                Intrinsics.checkNotNullParameter(dialog, "dialog");
                                C1413890mmu value = C1413880mmt.LIZ.getValue();
                                if (value != null && value.LIZ() && !this.a.LJ) {
                                    ToastUtil.centerToast(R.string.__res_0x7f118e5b);
                                    return;
                                }
                                dialog.dismiss();
                                new Bundle().putString("enter_from", strLIZ);
                                IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                                if (iMiddlewareUserService2 != null && iMiddlewareUserService2.user().isLogin()) {
                                    iMiddlewareUserService2.user().getSecUserId(iMiddlewareUserService2.user().getCurrentUserIdStr());
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showFaceVerifyDialog: verify service = ");
                                sb.append(ServiceManager.getService(IMiddlewareHostVerify.class));
                                ALogger.i("ServerPermissionHandler", StringBuilderCache.release(sb));
                                IMiddlewareHostVerify iMiddlewareHostVerify = (IMiddlewareHostVerify) ServiceManager.getService(IMiddlewareHostVerify.class);
                                if (iMiddlewareHostVerify != null) {
                                    Activity activity = activityLIZLLL7;
                                    C1417120ms7 c1417120ms7 = this.a;
                                    String str = strLIZ;
                                    c1417120ms7.getClass();
                                    HashMap<String, String> map4 = new HashMap<>();
                                    map4.put("flow", "auth_face_standalone");
                                    map4.put(Scene.SCENE_SERVICE, str);
                                    JSONObject jSONObject = new JSONObject();
                                    final C1417120ms7 c1417120ms72 = this.a;
                                    iMiddlewareHostVerify.doFaceLive(activity, null, map4, jSONObject, true, new InterfaceC1416530mrA() { // from class: X.0mpT
                                        @Override // X.InterfaceC1416530mrA
                                        public final void LIZ(C1417240msJ c1417240msJ) {
                                            Integer numValueOf;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Linkmic FaceVerify result, isFaceOnly: true, errorCode = ");
                                            sb2.append(Integer.valueOf(c1417240msJ.LIZIZ));
                                            sb2.append(", status = ");
                                            C1417220msH c1417220msH = c1417240msJ.LIZ;
                                            if (c1417220msH != null) {
                                                numValueOf = Integer.valueOf(c1417220msH.LIZ);
                                            } else {
                                                numValueOf = null;
                                            }
                                            sb2.append(numValueOf);
                                            ALogger.i("ServerPermissionHandler", StringBuilderCache.release(sb2));
                                            if (c1417240msJ.LIZIZ == 0) {
                                                ToastUtil.centerToast(R.string.__res_0x7f11967c);
                                                c1417120ms72.LIZIZ.invoke();
                                            } else {
                                                ToastUtil.centerToast(R.string.__res_0x7f11967b);
                                                c1417120ms72.LIZJ.invoke();
                                            }
                                        }
                                    });
                                }
                                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_face_recognition_confirm_click", map3, new Object[0]);
                            }
                        });
                        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
                        C1413890mmu value = C1413880mmt.LIZ.getValue();
                        if (value != null && value.LIZ()) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(roomCenterDialogLIZ.getRootView(), R.id.wfd);
                            CompoundButton compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(roomCenterDialogLIZ.getRootView(), R.id.wfc);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(roomCenterDialogLIZ.getRootView(), R.id.wfe);
                            SpannableString spannableString2 = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f118e59));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ClickableSpan() { // from class: X.0ms9
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    super.updateDrawState(ds);
                                    ds.setColor(-16776961);
                                    ds.setUnderlineText(true);
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    String strLIZIZ;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    C1413880mmt c1413880mmt = C1413880mmt.LIZ;
                                    C1413890mmu value2 = c1413880mmt.getValue();
                                    String strLIZIZ2 = null;
                                    if (value2 != null) {
                                        strLIZIZ = value2.LIZIZ();
                                    } else {
                                        strLIZIZ = null;
                                    }
                                    if (!TextUtils.isEmpty(strLIZIZ)) {
                                        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                                        Activity activity = activityLIZLLL7;
                                        C1413890mmu value3 = c1413880mmt.getValue();
                                        if (value3 != null) {
                                            strLIZIZ2 = value3.LIZIZ();
                                        }
                                        iBaseLiveActionHandler.handle(activity, strLIZIZ2);
                                    }
                                }
                            }, 3, 11, 33);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0ms8
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                                    this.a.LJ = z;
                                }
                            });
                            textView.setText(spannableString2);
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                            roomCenterDialogLIZ.updateTwoButtonText(C1621630sBy.LJJIII(R.string.__res_0x7f118e5c), C1621630sBy.LJJIII(R.string.__res_0x7f118e5a));
                            roomCenterDialogLIZ.updateTwoButtonTextSize(14.0f, 14.0f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ);
                        break;
                    } else {
                        LIZIZ("showFaceVerifyDialog");
                        break;
                    }
                case 4004277:
                    ActivityUtil.LIZ.getClass();
                    if (ActivityUtil.LIZLLL() != null) {
                        ToastUtil.centerToast(apiServerException.getPrompt());
                        break;
                    } else {
                        LIZIZ("handlePaidLiveLinkError");
                        break;
                    }
                default:
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL8 = ActivityUtil.LIZLLL();
                    if (activityLIZLLL8 != null) {
                        ExceptionUtils.handleException(activityLIZLLL8, th);
                        break;
                    } else {
                        LIZIZ("onCheckPermissionFailed");
                        break;
                    }
            }
        }
    }

    public C1417120ms7(int i, Function0 onCheckSuccess, Function0 onCheckFailed) {
        Intrinsics.checkNotNullParameter(onCheckSuccess, "onCheckSuccess");
        Intrinsics.checkNotNullParameter(onCheckFailed, "onCheckFailed");
        this.LIZ = i;
        this.LIZIZ = onCheckSuccess;
        this.LIZJ = onCheckFailed;
    }
}
