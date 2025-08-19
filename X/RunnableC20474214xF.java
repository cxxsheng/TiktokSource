package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IHasActionCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkExceptionUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.CrossZoneUserManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20474214xF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ CrossZoneUserType b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Ref.BooleanRef d;
    public final /* synthetic */ Ref.ObjectRef e;
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ Ref.ObjectRef g;
    public final /* synthetic */ Ref.IntRef h;
    public final /* synthetic */ IHasActionCallback i;

    public RunnableC20474214xF(long j, CrossZoneUserType crossZoneUserType, boolean z, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef objectRef2, Ref.IntRef intRef, IHasActionCallback iHasActionCallback) {
        this.a = j;
        this.b = crossZoneUserType;
        this.c = z;
        this.d = booleanRef;
        this.e = objectRef;
        this.f = booleanRef2;
        this.g = objectRef2;
        this.h = intRef;
        this.i = iHasActionCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.Object, java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean zLIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            long j = this.a;
            if (j > 0) {
                jSONObject.put("action_after", j);
            }
            jSONObject.put("action_filter", this.b.getValue());
            jSONObject.put("with_records", this.c);
            String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/has_action/", jSONObject, true).body();
            if (!TextUtils.isEmpty(strBody)) {
                JSONObject jSONObject2 = new JSONObject(strBody);
                if (NetUtil.isApiSuccess(jSONObject2)) {
                    this.d.element = true;
                    Ref.ObjectRef objectRef = this.e;
                    Gson gson = new Gson();
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    objectRef.element = (ActionCheckModel) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ActionCheckModel.class);
                    Ref.BooleanRef booleanRef = this.f;
                    ActionCheckModel actionCheckModel = (ActionCheckModel) this.e.element;
                    if (actionCheckModel != null) {
                        zLIZ = actionCheckModel.LIZ();
                    } else {
                        zLIZ = false;
                    }
                    booleanRef.element = zLIZ;
                    ActionCheckModel actionCheckModel2 = (ActionCheckModel) this.e.element;
                    if (actionCheckModel2 != null) {
                        actionCheckModel2.LIZIZ(Long.valueOf(System.currentTimeMillis()));
                    }
                    CrossZoneUserManager crossZoneUserManager = CrossZoneUserManager.INSTANCE;
                    ActionCheckModel actionCheckModel3 = (ActionCheckModel) this.e.element;
                    crossZoneUserManager.getClass();
                    if (actionCheckModel3 != null) {
                        SharePrefHelper.getInstance("cross_zone_user_check_config").setPref("last_check_record", GsonProtectorUtils.toJson(new Gson(), actionCheckModel3, ActionCheckModel.class));
                    }
                    this.g.element = "success";
                } else {
                    this.h.element = jSONObject2.optInt("err_no");
                    Ref.ObjectRef objectRef2 = this.g;
                    ?? OptString = jSONObject2.optString("err_tips");
                    Intrinsics.checkExpressionValueIsNotNull(OptString, "res.optString(\"err_tips\")");
                    objectRef2.element = OptString;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.CrossZoneUserManager$checkIsCrossZoneUser$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            this.g.element = "exception caught: " + th.getLocalizedMessage();
            this.h.element = NetworkExceptionUtil.checkApiException(LuckyDogApiConfigManager.INSTANCE.getAppContext(), th);
        }
        LuckyDogEventHelper.onCheckActionEvent(this.d.element, this.h.element, (String) this.g.element);
        LuckyDogLogger.i("CrossZoneUserManager", "has_action接口请求结束, isSuccess:" + this.d.element + ", errNo:" + this.h.element + ", msg:" + ((String) this.g.element));
        CrossZoneUserManager.LIZ.post(new Runnable() { // from class: X.14xG
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC20474214xF runnableC20474214xF = this.a;
                if (runnableC20474214xF.d.element) {
                    IHasActionCallback iHasActionCallback = runnableC20474214xF.i;
                    if (iHasActionCallback != null) {
                        iHasActionCallback.onSuccess(runnableC20474214xF.f.element, (ActionCheckModel) runnableC20474214xF.e.element);
                        return;
                    }
                    return;
                }
                IHasActionCallback iHasActionCallback2 = runnableC20474214xF.i;
                if (iHasActionCallback2 == null) {
                    return;
                }
                iHasActionCallback2.onFailed(runnableC20474214xF.h.element, (String) runnableC20474214xF.g.element);
            }
        });
    }
}
