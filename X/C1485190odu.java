package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS5S2300000_30;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS183S0200000_3;
import Y.AObjectS296S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0odu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485190odu extends BaseStatefulMethod<JSONObject, Object> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static void LJIIJ(C1485190odu c1485190odu, Throwable th) {
        c1485190odu.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            if (th instanceof ApiException) {
                jSONObject.put("error_code", ((ApiException) th).getErrorCode());
                if (th instanceof ApiServerException) {
                    jSONObject.put("message", ((ApiServerException) th).getErrorMsg());
                    jSONObject.put("prompts", ((ApiServerException) th).getPrompt());
                }
                if (LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX.INSTANCE.getValue().booleanValue()) {
                    c1485190odu.finishWithResult(jSONObject);
                    return;
                }
            }
            if (LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX.INSTANCE.getValue().booleanValue()) {
                c1485190odu.finishWithFailure();
            } else {
                c1485190odu.finishWithResult(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.use4", "oer", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0oe0] */
    public final void LJIIIZ(JSONObject jSONObject, Context context) {
        Activity activity;
        if (context instanceof FragmentActivity) {
            activity = (Activity) context;
        } else {
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext() instanceof FragmentActivity) {
                    activity = (Activity) contextWrapper.getBaseContext();
                }
            }
            throw new IllegalArgumentException("Argument \"context\" cannot be transformed to FragmentActivity in UserCenter.login() method. ");
        }
        ?? r2 = new Object() { // from class: X.0oe0
        };
        jSONObject.optString("user_id");
        jSONObject.optString("from_label");
        C1606010rmm.LIZIZ.user().hostUserFollow(activity, r2, new C1485230ody(this));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) throws NumberFormatException {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.use4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.i("JSB-userAction", "parse args error.");
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OpT
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject(jSONObject2.optString("args"));
            }
            JsonUtils.copyJson2(jSONObjectOptJSONObject, new JSONObject(jSONObject2.optString("dsl_extra_params")));
        } else if (jSONObjectOptJSONObject == null) {
            finishWithFailure();
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("through_aweme", true));
        long j = 0;
        if (TextUtils.equals("follow", strOptString)) {
            if (boolValueOf.booleanValue()) {
                Context context = callContext.getContext();
                String url = callContext.getUrl();
                String uidStrFromJSONObject = UserIdCompat.CC.readUidStrFromJSONObject("user_id", jSONObjectOptJSONObject);
                try {
                    j = Long.parseLong(JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "room_id"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.use4", "hfol", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace, 5);
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("enter_from", "search_result");
                String strOptString3 = jSONObjectOptJSONObject.optString("source", "recommend");
                String strOptString4 = jSONObjectOptJSONObject.optString("from_label");
                jSONObjectOptJSONObject.optString("url");
                String strOptString5 = jSONObjectOptJSONObject.optString("sec_user_id");
                HashMap<String, String> map = new HashMap<>();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null) {
                        map.put(next, jSONObjectOptJSONObject.optString(next));
                    }
                }
                if (url != null) {
                    map.put("web_page_source", url);
                }
                String strOptString6 = jSONObjectOptJSONObject.optString("follow_scene", "");
                if (!TextUtils.isEmpty(strOptString6)) {
                    try {
                        HashMap<String, String> followExtraParamsMap = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(Integer.parseInt(strOptString6));
                        if (followExtraParamsMap != null) {
                            map.putAll(followExtraParamsMap);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.use4", "hfol", "java/lang/Exception", ProfileManager.VERSION);
                        SafetyGuard.ensureNotReachHere(e2);
                    }
                }
                C1485210odw c1485210odw = new C1485210odw();
                c1485210odw.LIZIZ = uidStrFromJSONObject;
                c1485210odw.LIZ = UserIdCompat.CC.toAwemeUserId(uidStrFromJSONObject);
                c1485210odw.LJ = strOptString5;
                c1485210odw.LIZJ = j;
                c1485210odw.LIZLLL = strOptString4;
                c1485210odw.LJIIIIZZ = true;
                c1485210odw.LJII = map;
                LJIIIIZZ(c1485210odw, context, strOptString2, strOptString3);
                return;
            }
            LJIIIZ(jSONObjectOptJSONObject, callContext.getContext());
            return;
        }
        if (TextUtils.equals("unfollow", strOptString)) {
            if (boolValueOf.booleanValue()) {
                final Context context2 = callContext.getContext();
                String url2 = callContext.getUrl();
                final String strOptString7 = jSONObjectOptJSONObject.optString("enter_from", "search_result");
                final String strOptString8 = jSONObjectOptJSONObject.optString("enter_from", "recommend");
                final String uidStrFromJSONObject2 = UserIdCompat.CC.readUidStrFromJSONObject("user_id", jSONObjectOptJSONObject);
                try {
                    j = Long.parseLong(JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "room_id"));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.j.met1.use4", "hanunfol", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace2 = e3.getStackTrace();
                    liveTraceLoggerInst2.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace2, 5);
                }
                final String strOptString9 = jSONObjectOptJSONObject.optString("from_label", "");
                final String strOptString10 = jSONObjectOptJSONObject.optString("url", "");
                final String strOptString11 = jSONObjectOptJSONObject.optString("sec_user_id");
                final HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (next2 != null) {
                        map2.put(next2, jSONObjectOptJSONObject.optString(next2));
                    }
                }
                if (url2 != null) {
                    map2.put("web_page_source", url2);
                }
                String strOptString12 = jSONObjectOptJSONObject.optString("follow_scene", "");
                if (!TextUtils.isEmpty(strOptString12)) {
                    try {
                        HashMap<String, String> followExtraParamsMap2 = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(Integer.parseInt(strOptString12));
                        if (followExtraParamsMap2 != null) {
                            map2.putAll(followExtraParamsMap2);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.j.met1.use4", "hanunfol", "java/lang/Exception", ProfileManager.VERSION);
                        SafetyGuard.ensureNotReachHere(e4);
                    }
                }
                final JSONObject jSONObject3 = jSONObjectOptJSONObject;
                final long j2 = j;
                ((IUserService) ServiceManager.getService(IUserService.class)).user().showFollowDialog(C1621630sBy.LJJIII(R.string.__res_0x7f11955e), new DialogInterface.OnClickListener(jSONObject3, uidStrFromJSONObject2, j2, strOptString11, strOptString10, strOptString9, map2, context2, strOptString7, strOptString8) { // from class: X.0odv
                    public final /* synthetic */ JSONObject b;
                    public final /* synthetic */ String c;
                    public final /* synthetic */ long d;
                    public final /* synthetic */ String e;
                    public final /* synthetic */ String f;
                    public final /* synthetic */ HashMap g;
                    public final /* synthetic */ Context h;
                    public final /* synthetic */ String i;
                    public final /* synthetic */ String j;

                    {
                        this.f = strOptString9;
                        this.g = map2;
                        this.h = context2;
                        this.i = strOptString7;
                        this.j = strOptString8;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        int i2;
                        C1485190odu c1485190odu = this.a;
                        JSONObject jSONObject4 = this.b;
                        String str = this.c;
                        long j3 = this.d;
                        String str2 = this.e;
                        String str3 = this.f;
                        HashMap<String, String> map3 = this.g;
                        Context context3 = this.h;
                        String str4 = this.i;
                        String str5 = this.j;
                        c1485190odu.getClass();
                        try {
                            i2 = JSONObjectProtectorUtils.getInt(jSONObject4, "follow_status");
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.li.j.met1.use4", "lam78unfol10", "java/lang/Throwable", ProfileManager.VERSION);
                            i2 = 0;
                        }
                        C1485210odw c1485210odw2 = new C1485210odw();
                        c1485210odw2.LJFF = i2;
                        c1485210odw2.LIZIZ = str;
                        c1485210odw2.LIZ = UserIdCompat.CC.toAwemeUserId(str);
                        c1485210odw2.LIZJ = j3;
                        c1485210odw2.LJ = str2;
                        c1485210odw2.LIZLLL = str3;
                        c1485210odw2.LJII = map3;
                        c1485190odu.LJIIIIZZ(c1485210odw2, context3, str4, str5);
                    }
                }, context2, strOptString9, "", uidStrFromJSONObject2, false, new DialogInterface.OnCancelListener() { // from class: X.07cN
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) throws JSONException {
                        C1485190odu c1485190odu = this.a;
                        c1485190odu.getClass();
                        JSONObject jSONObject4 = new JSONObject();
                        try {
                            jSONObject4.put("code", 0);
                            jSONObject4.put("cancel", 1);
                            c1485190odu.finishWithResult(jSONObject4);
                        } catch (JSONException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.a.li.j.met1.use4", "lam78unfol9", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        }
                    }
                });
                return;
            }
            LJIIIZ(jSONObjectOptJSONObject, callContext.getContext());
            return;
        }
        finishWithFailure();
    }

    public final void LJIIIIZZ(C1485210odw c1485210odw, Context context, String str, String str2) {
        if (c1485210odw == null) {
            return;
        }
        if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
            if (context instanceof FragmentActivity) {
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.getService(IUserService.class)).user();
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a566));
                builder.setFromType(-1);
                builder.setEnterFrom(str);
                builder.setSource(str2);
                builder.setActionType("follow");
                this.a = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS5S2300000_30(this, c1485210odw, context, str, str2, 0), new AConsumerS117S0100000_30(this, 524));
                return;
            }
            return;
        }
        if (c1485210odw.LJIIIIZZ) {
            this.a = ((IInternalFollowTool) ServiceManager.getService(IInternalFollowTool.class)).makeFollowByRoom(context, ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom(), new AObjectS296S0100000_3(c1485210odw, 10)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 524), new AConsumerS117S0100000_30(this, 525));
        } else {
            if (!(context instanceof Activity)) {
                return;
            }
            this.a = ((IInternalFollowTool) ServiceManager.getService(IInternalFollowTool.class)).makeUnFollowByRoom(context, ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom(), new AObjectS183S0200000_3(c1485210odw, context, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 527), new AConsumerS117S0100000_30(this, 525));
        }
    }
}
