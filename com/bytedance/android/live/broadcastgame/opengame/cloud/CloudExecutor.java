package com.bytedance.android.live.broadcastgame.opengame.cloud;

import X.C1476000oP5;
import X.C1476020oP7;
import X.C1476050oPA;
import X.InterfaceC1475940oOz;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CloudExecutor {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final ConcurrentLinkedQueue<InterfaceC1475940oOz> LIZIZ;
    public final Lazy LIZJ;

    static {
        new CloudExecutor("");
    }

    public final CloudNetworkExecutor LIZLLL() {
        return (CloudNetworkExecutor) this.LIZJ.getValue();
    }

    public CloudExecutor(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
        this.LIZIZ = new ConcurrentLinkedQueue<>();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(202));
    }

    public final void LIZIZ(InterfaceC1475940oOz interfaceC1475940oOz) {
        if (interfaceC1475940oOz != null) {
            interfaceC1475940oOz.onSuccess();
            return;
        }
        Iterator<InterfaceC1475940oOz> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onSuccess();
        }
        this.LIZIZ.clear();
    }

    public final void LJ(InterfaceC1475940oOz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALogger.i("CloudExecutor_refreshSid", "refreshSid start");
        if (this.LIZIZ.isEmpty()) {
            this.LIZIZ.add(listener);
            Intrinsics.checkNotNull(Single.just(this.LIZ).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 525), 10)).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(103), 235), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 526), 235)));
        } else {
            ALogger.i("CloudExecutor_refreshSid", "refresh task already exist");
            this.LIZIZ.add(listener);
        }
    }

    public final void LIZ(InterfaceC1475940oOz interfaceC1475940oOz, CloudResultType$ClientResultType cloudResultType$ClientResultType, String str) {
        String errMsg;
        if (interfaceC1475940oOz != null) {
            if (str == null) {
                str = cloudResultType$ClientResultType.getErrMsg();
            }
            interfaceC1475940oOz.LIZ(cloudResultType$ClientResultType, str);
            return;
        }
        Iterator<InterfaceC1475940oOz> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1475940oOz next = it.next();
            if (str == null) {
                errMsg = cloudResultType$ClientResultType.getErrMsg();
            } else {
                errMsg = str;
            }
            next.LIZ(cloudResultType$ClientResultType, errMsg);
        }
        this.LIZIZ.clear();
    }

    public final void LIZJ(int i, String str, String str2, InterfaceC1475940oOz interfaceC1475940oOz, boolean z) throws JSONException {
        boolean z2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode:");
        sb.append(i);
        sb.append(", reason:");
        sb.append(str);
        ALogger.i("CloudExecutor_dealWithSidResponse", StringBuilderCache.release(sb));
        if (i == 200) {
            JSONObject jSONObject = new JSONObject(str2);
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "status_code");
            Long lValueOf = null;
            String strOptString = jSONObject.optString("status_message", null);
            Intrinsics.checkNotNull(strOptString);
            C1476020oP7 c1476020oP7 = new C1476020oP7(i2, strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                C1476050oPA c1476050oPA = new C1476050oPA();
                String strOptString2 = jSONObjectOptJSONObject.optString("sid");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                c1476050oPA.LIZ = strOptString2;
                c1476050oPA.LIZIZ = jSONObjectOptJSONObject.optLong("expire_in");
                c1476020oP7.LIZJ = c1476050oPA;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("response: ");
            sb2.append(c1476020oP7);
            ALogger.i("CloudExecutor_dealWithSidResponse", StringBuilderCache.release(sb2));
            if (c1476020oP7.LIZ == CloudResultType$OpenPlatformServerResultType.Success.getErrNo()) {
                Lazy lazy = CloudSPHelper.LIZ;
                String appId = this.LIZ;
                C1476050oPA c1476050oPA2 = c1476020oP7.LIZJ;
                if (c1476050oPA2 != null) {
                    str3 = c1476050oPA2.LIZ;
                    lValueOf = Long.valueOf(c1476050oPA2.LIZIZ);
                } else {
                    str3 = null;
                }
                Intrinsics.checkNotNullParameter(appId, "appId");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("sid", str3);
                    jSONObject2.put("expiredTime", lValueOf);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.clo3.clo44", "sasid1", "org/json/JSONException", ProfileManager.VERSION);
                    ALogger.e("CloudSPHelper_saveSid", e);
                }
                CloudSPHelper.LIZJ().LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), appId);
                ALogger.d("CloudSPHelper_saveSId", "appId:" + appId + ", sid:" + str3 + ", expiredTime:" + lValueOf);
                LIZIZ(interfaceC1475940oOz);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("server error: errNo = ");
            sb3.append(c1476020oP7.LIZ);
            sb3.append(", errMsg = ");
            sb3.append(c1476020oP7.LIZIZ);
            ALogger.i("CloudExecutor_dealWithSidResponse", StringBuilderCache.release(sb3));
            if (c1476020oP7.LIZ == CloudResultType$OpenPlatformServerResultType.NotFaasFunction.getErrNo()) {
                z2 = true;
                ALogger.i("CloudExecutor_dealWithSidResponse", "not available faas function");
            } else {
                z2 = false;
            }
            if (z && !z2) {
                C1476000oP5.LIZ(new ALambdaS503S0200000_30(this, interfaceC1475940oOz, 60), this, new ALambdaS606S0200000_30(this, interfaceC1475940oOz, 4));
                return;
            }
            CloudResultType$ClientResultType cloudResultType$ClientResultType = CloudResultType$ClientResultType.ServerError;
            String str4 = String.format(cloudResultType$ClientResultType.getErrMsg(), Arrays.copyOf(new Object[]{c1476020oP7.LIZIZ, Integer.valueOf(c1476020oP7.LIZ)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            LIZ(interfaceC1475940oOz, cloudResultType$ClientResultType, str4);
            return;
        }
        CloudResultType$ClientResultType cloudResultType$ClientResultType2 = CloudResultType$ClientResultType.NetworkUnavailable;
        String str5 = String.format(cloudResultType$ClientResultType2.getErrMsg(), Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        LIZ(interfaceC1475940oOz, cloudResultType$ClientResultType2, str5);
    }
}
