package Y;

import X.C0W5K;
import X.C0W5L;
import X.C0W5X;
import X.C1091440eOp;
import X.C1BH9;
import X.C796530V6i;
import X.C801500VPl;
import X.C801770VQm;
import X.InterfaceC796550V6k;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService$showForceUpdateDialog$1$tag$1;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog;
import com.ss.android.ugc.aweme.account.web.jsbridge.LocalPhoneNoMethod;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationViewModel;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACallableS114S0200000_19 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            default:
                return null;
        }
    }

    public static final Object call$8(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        ((C0W5X) aCallableS114S0200000_19.l0).onSuccess((PushSettings) aCallableS114S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        return Boolean.valueOf(((IAppUpdateService) aCallableS114S0200000_19.l0).checkForUpdate((IBDNetworkTagContextProvider) aCallableS114S0200000_19.l1));
    }

    public static final Object call$11(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        C1BH9 c1bh9 = (C1BH9) aCallableS114S0200000_19.l0;
        List list = (List) aCallableS114S0200000_19.l1;
        c1bh9.getClass();
        C1BH9.LIZ(list);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        C801770VQm c801770VQm = (C801770VQm) aCallableS114S0200000_19.l0;
        User user = (User) aCallableS114S0200000_19.l1;
        c801770VQm.getClass();
        C801770VQm.LIZIZ(null, user);
        AccountWriter.LIZLLL(null);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        return Boolean.valueOf(((IAppUpdateService) aCallableS114S0200000_19.l0).checkForUpdate((IAccountFlavorService$showForceUpdateDialog$1$tag$1) aCallableS114S0200000_19.l1));
    }

    public static final Object call$3(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        return Boolean.valueOf(((ForceUpdateDialog) aCallableS114S0200000_19.l0).LIZ().checkForUpdate((IBDNetworkTagContextProvider) aCallableS114S0200000_19.l1));
    }

    public static final Object call$0(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        if (aCallableS114S0200000_19.l0 == null) {
            ((Keva) aCallableS114S0200000_19.l1).erase("live_room_duration_retrieve_logger_key");
        } else {
            ((Keva) aCallableS114S0200000_19.l1).storeString("live_room_duration_retrieve_logger_key", GsonProtectorUtils.toJson(GsonHelper.get(), aCallableS114S0200000_19.l0));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS114S0200000_19 aCallableS114S0200000_19) throws InterruptedException {
        CountDownLatch countDownLatch = ((LocalPhoneNoMethod) aCallableS114S0200000_19.l0).d;
        if (countDownLatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
            countDownLatch = null;
        }
        countDownLatch.await();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LocalPhoneNoMethod$call$3_call");
        final LocalPhoneNoMethod localPhoneNoMethod = (LocalPhoneNoMethod) aCallableS114S0200000_19.l0;
        final JsMsg jsMsg = (JsMsg) aCallableS114S0200000_19.l1;
        return Boolean.valueOf(transmitHandler.post(new Runnable() { // from class: X.1HEl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZIZ;
                LocalPhoneNoMethod localPhoneNoMethod2 = localPhoneNoMethod;
                String callback_id = jsMsg.callback_id;
                Intrinsics.checkNotNullExpressionValue(callback_id, "callback_id");
                LocalPhoneNoMethod.JsResponseBody jsResponseBody = localPhoneNoMethod.e;
                if (jsResponseBody == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsResponseBody");
                    jsResponseBody = null;
                }
                if (jsResponseBody.LIZLLL == 0) {
                    jSONObjectLIZIZ = new JSONObject();
                    jSONObjectLIZIZ.put("code", jsResponseBody.LIZLLL);
                    jSONObjectLIZIZ.put("from", jsResponseBody.LIZ());
                    jSONObjectLIZIZ.put("tokenErrorCode", jsResponseBody.LJ);
                    jSONObjectLIZIZ.put("maskErrorCode", jsResponseBody.LJFF);
                    jSONObjectLIZIZ.put("networkType", jsResponseBody.LJI);
                } else {
                    jsResponseBody.LIZIZ().put("code", jsResponseBody.LIZLLL);
                    jsResponseBody.LIZIZ().put("from", jsResponseBody.LIZ());
                    jsResponseBody.LIZIZ().put("providerAppId", jsResponseBody.LIZJ);
                    jSONObjectLIZIZ = jsResponseBody.LIZIZ();
                }
                localPhoneNoMethod2.a.invokeJsCallback(callback_id, jSONObjectLIZIZ);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$6(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        ArrayList arrayList = new ArrayList();
        List list = (List) aCallableS114S0200000_19.l0;
        WorkBenchConversationViewModel workBenchConversationViewModel = (WorkBenchConversationViewModel) aCallableS114S0200000_19.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(workBenchConversationViewModel.i.invoke(it.next()));
        }
        return arrayList;
    }

    public static final Object call$5(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        Object objCreateFailure;
        try {
            objCreateFailure = ((C1091440eOp) aCallableS114S0200000_19.l0).LIZIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.BackgroundBlurDrawableCompat$setBlurBackground$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        final Drawable drawable = (Drawable) objCreateFailure;
        if (drawable != null) {
            final C1091440eOp c1091440eOp = (C1091440eOp) aCallableS114S0200000_19.l0;
            final View view = (View) aCallableS114S0200000_19.l1;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eOt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    drawable.setBounds(c1091440eOp.LIZJ.LJ);
                    view.setBackground(drawable);
                    C1091440eOp c1091440eOp2 = c1091440eOp;
                    c1091440eOp2.LJ = drawable;
                    c1091440eOp2.LIZLLL = true;
                }
            });
        }
        final C1091440eOp c1091440eOp2 = (C1091440eOp) aCallableS114S0200000_19.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0UoL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1091440eOp2.LJFF = null;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        Object[] objArr = (Object[]) aCallableS114S0200000_19.l0;
        String string = "";
        IBDNetworkTagContextProvider iBDNetworkTagContextProvider = null;
        boolean zEquals = false;
        if (objArr != null) {
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof IBDNetworkTagContextProvider) {
                    iBDNetworkTagContextProvider = (IBDNetworkTagContextProvider) obj;
                } else if (obj instanceof String) {
                    string = obj.toString();
                }
            }
            Object[] objArr2 = (Object[]) aCallableS114S0200000_19.l0;
            if (objArr2.length > 1) {
                zEquals = TextUtils.equals("after_account_login", (String) objArr2[1]);
                string = ((Object[]) aCallableS114S0200000_19.l0)[1].toString();
            }
        }
        C0W5K c0w5k = ((C0W5L) aCallableS114S0200000_19.l1).a;
        if (c0w5k.a) {
            if (c0w5k.b) {
                return PushSettingsApiManager.LIZLLL(string, zEquals, iBDNetworkTagContextProvider);
            }
            return PushSettingsApiManager.LIZJ(string, zEquals, iBDNetworkTagContextProvider);
        }
        return PushSettingsApiManager.LIZIZ(string, zEquals, iBDNetworkTagContextProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
    public static final Object call$10(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        boolean zPost;
        String str;
        try {
            if (!LocalTest.get().enableBoe()) {
                str = "https://aweme.snssdk.com";
            } else {
                str = "https://api.amemv.com";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/ucenter_auth/query_auth");
            String string = Uri.parse(StringBuilderCache.release(sb)).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, "aweme_hotsoon").appendQueryParameter("biz_id", "safety").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            JSONObject jSONObjectOptJSONObject = new JSONObject(NetworkProxyAccount.LIZ.LJ(string)).optJSONObject("data");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int iOptInt = -1;
            boolean zOptBoolean = false;
            if (jSONObjectOptJSONObject != null) {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_verified", false);
                iOptInt = jSONObjectOptJSONObject.optInt("review_status", -1);
                objectRef.element = jSONObjectOptJSONObject.optString("result_page_uniform_url");
            }
            final int iLIZJ = C796530V6i.LIZJ(Boolean.valueOf(zOptBoolean), Integer.valueOf(iOptInt), (String) objectRef.element);
            Handler handler = (Handler) aCallableS114S0200000_19.l0;
            final InterfaceC796550V6k interfaceC796550V6k = (InterfaceC796550V6k) aCallableS114S0200000_19.l1;
            zPost = handler.post(new Runnable() { // from class: X.0V6l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC796550V6k interfaceC796550V6k2 = interfaceC796550V6k;
                    if (interfaceC796550V6k2 != null) {
                        interfaceC796550V6k2.LLJ(iLIZJ, objectRef.element);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.ver.IdVerificationManager$queryVerifyStatus$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            Handler handler2 = (Handler) aCallableS114S0200000_19.l0;
            final InterfaceC796550V6k interfaceC796550V6k2 = (InterfaceC796550V6k) aCallableS114S0200000_19.l1;
            zPost = handler2.post(new Runnable() { // from class: X.0VM4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC796550V6k interfaceC796550V6k3 = interfaceC796550V6k2;
                    if (interfaceC796550V6k3 != null) {
                        interfaceC796550V6k3.LLJ(-1, null);
                    }
                }
            });
        }
        return Boolean.valueOf(zPost);
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    public static final Object call$7(ACallableS114S0200000_19 aCallableS114S0200000_19) {
        String uid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("account_cnt", ((EasySwitchAccountDialog) aCallableS114S0200000_19.l0).accountCount);
        User user = ((EasySwitchAccountDialog) aCallableS114S0200000_19.l0).curUser;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("from_account", uid);
        eventMapBuilder.appendParam("to_account", ((C801500VPl) aCallableS114S0200000_19.l1).LJIIIZ());
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        User user2 = ((EasySwitchAccountDialog) aCallableS114S0200000_19.l0).curUser;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        eventMapBuilder.appendParam("from_account_platform", iLoginServiceLoginService.LJJJJ(uid2));
        eventMapBuilder.appendParam("to_account_platform", AccountProxyService.loginService().LJJJJ(((C801500VPl) aCallableS114S0200000_19.l1).LJIIIZ()));
        eventMapBuilder.appendParam("enter_method", "halfscreen");
        eventMapBuilder.appendParam("enter_from", ((EasySwitchAccountDialog) aCallableS114S0200000_19.l0).enterFrom);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_switch", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog", "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog$realSwitchAccount$3", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS114S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
