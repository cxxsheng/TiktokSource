package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.model.SchemaAckType;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1504, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1504 {
    public static final AnonymousClass1504 LJIIL = new AnonymousClass1504();
    public WeakReference<AnonymousClass1508> LIZ;
    public final SharePrefHelper LIZIZ;
    public final ArrayDeque<String> LIZJ;
    public C8159030o LIZLLL;
    public int LJ;
    public AnonymousClass1505 LJFF;
    public final AtomicBoolean LJI;
    public final AtomicBoolean LJII;
    public JSONObject LJIIIIZZ;
    public LuckyDogSchemaBean LJIIIZ;
    public final AtomicBoolean LJIIJ;
    public int LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1504() {
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_cross_over_guide");
        this.LIZIZ = sharePrefHelper;
        String actListStr = sharePrefHelper.getPref("act_show_list", "");
        ArrayDeque<String> arrayDeque = new ArrayDeque<>(20);
        Intrinsics.checkExpressionValueIsNotNull(actListStr, "actListStr");
        if (actListStr.length() > 0 && actListStr.length() > 1) {
            String strSubstring = actListStr.substring(1, actListStr.length() - 1);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                arrayDeque.offer(it.next());
            }
        }
        this.LIZJ = arrayDeque;
        this.LJ = 1;
        this.LJFF = new AnonymousClass1505(null, null);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new AtomicBoolean(false);
        new AtomicBoolean(false);
        this.LJIIJ = new AtomicBoolean(this.LIZIZ.getPref("has_settings_update", Boolean.FALSE));
        this.LJIIJJI = this.LIZIZ.getPref("show_crossover_guide", 0);
    }

    public static JSONObject LIZLLL(AnonymousClass1505 anonymousClass1505) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        LuckyDogSchemaBean luckyDogSchemaBean = anonymousClass1505.LIZIZ;
        if (luckyDogSchemaBean != null) {
            jSONObject.put("luckydog_activity_id", luckyDogSchemaBean.getActivityId());
            SchemaAckType schemaAckType = anonymousClass1505.LIZIZ.LJ;
            SchemaAckType schemaAckType2 = SchemaAckType.ACK_TIME;
            String str = ProfileManager.VERSION;
            if (schemaAckType != schemaAckType2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("luckydog_cross_ack_time", obj);
            if (!anonymousClass1505.LIZIZ.isCrossReackInstall()) {
                str = "0";
            }
            jSONObject.put("luckydog_cross_reack_install", str);
            jSONObject.put("luckydog_from_aid", String.valueOf(anonymousClass1505.LIZIZ.LIZJ));
            jSONObject.put("luckydog_to_aid", String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId()));
            jSONObject.put("luckydog_task_id", String.valueOf(anonymousClass1505.LIZIZ.LJIIJJI));
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.030o] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.030o] */
    public final void LIZIZ(JSONObject jSONObject, LuckyDogSchemaBean luckyDogSchemaBean) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "handleCrossOverGuide onCalled, ack_time请求结束后判断是否要通知端上展示挂件");
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("activation_guide_component")) != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable_show_guide", false);
            int iOptInt = jSONObjectOptJSONObject.optInt("frequency_control_type", 1);
            final JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("guide_config");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            String domainId = jSONObjectOptJSONObject.optString("domain_id", "");
            AnonymousClass1505 anonymousClass1505 = new AnonymousClass1505(luckyDogSchemaBean, domainId);
            JSONObject jSONObjectLIZLLL = LIZLLL(anonymousClass1505);
            if (!zOptBoolean) {
                LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "导量引导开关关闭，不通知");
                jSONObjectLIZLLL.put("action_name", "fail");
                jSONObjectLIZLLL.put("fail_reason", "activity disable");
                LuckyDogAppLog.onAppLogEvent("luckydog_crossover_guide", jSONObjectLIZLLL);
                return;
            }
            if (!this.LJIIJ.get()) {
                LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "端上还没有调updateSettings 不能判断是否命中实验 先pending通知");
                this.LJII.compareAndSet(false, true);
                this.LJIIIIZZ = jSONObject;
                this.LJIIIZ = luckyDogSchemaBean;
                return;
            }
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            if (!luckyDogSDKApiManager.LJIJJ) {
                LuckyDogApiConfigManager.INSTANCE.getClass();
            }
            if (this.LJIIJJI == 0) {
                LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "导量引导未命中实验 不通知");
                jSONObjectLIZLLL.put("action_name", "fail");
                jSONObjectLIZLLL.put("fail_reason", "ABTest");
                LuckyDogAppLog.onAppLogEvent("luckydog_crossover_guide", jSONObjectLIZLLL);
                return;
            }
            if (this.LJI.get()) {
                LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "导量引导的前一个通知端上还未处理完成 新的引导不通知");
                jSONObjectLIZLLL.put("action_name", "fail");
                jSONObjectLIZLLL.put("fail_reason", "not returned");
                LuckyDogAppLog.onAppLogEvent("luckydog_crossover_guide", jSONObjectLIZLLL);
                return;
            }
            if (iOptInt == 1) {
                TimeManager timeManagerInst = TimeManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
                if (currentTimeStamp == 0) {
                    currentTimeStamp = System.currentTimeMillis();
                }
                if (!Intrinsics.areEqual(this.LIZIZ.getPref("last_show_date", ""), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(currentTimeStamp)))) {
                    LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "天级别频控且今天未展示过, 通知端上展示导量拉活引导");
                    this.LJI.compareAndSet(false, true);
                    LIZJ(new Object(jSONObjectOptJSONObject2) { // from class: X.030o
                        public final JSONObject LIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CrossOverGuideInfo:%s", this.LIZ);
                        }

                        {
                            this.LIZ = jSONObjectOptJSONObject2;
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C8159030o)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C8159030o) obj).LIZ}, new Object[]{this.LIZ});
                        }
                    }, 1, anonymousClass1505);
                    return;
                }
            } else if (iOptInt == 2) {
                Intrinsics.checkExpressionValueIsNotNull(domainId, "domainId");
                if (domainId.length() > 0 && !this.LIZJ.contains(domainId)) {
                    LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "活动级别频控且该活动未展示过, 通知端上展示导量拉活引导");
                    this.LJI.compareAndSet(false, true);
                    LIZJ(new Object(jSONObjectOptJSONObject2) { // from class: X.030o
                        public final JSONObject LIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CrossOverGuideInfo:%s", this.LIZ);
                        }

                        {
                            this.LIZ = jSONObjectOptJSONObject2;
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C8159030o)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C8159030o) obj).LIZ}, new Object[]{this.LIZ});
                        }
                    }, 2, anonymousClass1505);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("通知被频控了 不发送通知.frequencyControlType: ");
            sb.append(iOptInt);
            LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", StringBuilderCache.release(sb));
            jSONObjectLIZLLL.put("action_name", "fail");
            jSONObjectLIZLLL.put("fail_reason", "frequency control");
            LuckyDogAppLog.onAppLogEvent("luckydog_crossover_guide", jSONObjectLIZLLL);
            return;
        }
        LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "服务端未下发导量引导相关内容");
    }

    public final void LIZJ(C8159030o c8159030o, int i, AnonymousClass1505 anonymousClass1505) {
        AnonymousClass1508 anonymousClass1508;
        LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "notifyCrossOverGuide onCall");
        WeakReference<AnonymousClass1508> weakReference = this.LIZ;
        if (weakReference != null && (anonymousClass1508 = weakReference.get()) != null) {
            LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "监听已注册 发送通知");
            LIZ(anonymousClass1508, c8159030o, i, anonymousClass1505);
        } else {
            LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", "监听还没有注册 先pending通知");
            this.LIZLLL = c8159030o;
            this.LJ = i;
            this.LJFF = anonymousClass1505;
        }
    }

    public final void LIZ(final AnonymousClass1508 anonymousClass1508, final C8159030o c8159030o, int i, final AnonymousClass1505 anonymousClass1505) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogCrossOverGuideMgr_doNotifyCrossOverGuide");
        transmitHandler.post(new Runnable(anonymousClass1505, anonymousClass1508, c8159030o) { // from class: X.1506
            public CallbackRunnable _d_p;
            public final /* synthetic */ AnonymousClass1505 b;
            public final /* synthetic */ AnonymousClass1508 c;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AnonymousClass1504 anonymousClass1504 = this.a;
                AnonymousClass1505 anonymousClass15052 = this.b;
                anonymousClass1504.getClass();
                AnonymousClass1504.LIZLLL(anonymousClass15052);
                AnonymousClass1508 anonymousClass15082 = this.c;
                if (anonymousClass15082 != null) {
                    anonymousClass15082.LIZ();
                }
            }
        });
    }
}
