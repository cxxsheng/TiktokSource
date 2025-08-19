package com.bytedance.android.live.ai.impl.algomanage.core;

import X.AbstractC911030Zhq;
import X.C2359291HGy;
import X.C911390ZiQ;
import X.C911460ZiX;
import X.C911510Zic;
import X.C912190Zji;
import X.C912200Zjj;
import X.InterfaceC911090Zhw;
import X.InterfaceC911610Zim;
import X.InterfaceC912490ZkC;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS1S0420000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public abstract class CoreStrategy<T extends AbstractC911030Zhq, R extends InferResponse> implements InterfaceC911090Zhw {
    public String LIZ;
    public AlgorithmPackageInfo LIZIZ;
    public final C911460ZiX LIZJ;
    public AbstractC911030Zhq LIZLLL;

    public abstract boolean LJ(JSONObject jSONObject);

    public void LJFF(C911460ZiX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public boolean LJII() {
        return false;
    }

    public CoreStrategy() {
        new ConcurrentHashMap();
        this.LIZJ = new C911460ZiX(this);
    }

    public final void LIZIZ(InferResponse response) {
        InterfaceC911610Zim interfaceC911610Zim;
        Intrinsics.checkNotNullParameter(response, "response");
        AbstractC911030Zhq abstractC911030Zhq = this.LIZLLL;
        if (abstractC911030Zhq != null && (interfaceC911610Zim = abstractC911030Zhq.LIZIZ) != null) {
            interfaceC911610Zim.LIZ(response);
        }
    }

    public void LIZLLL(String str, JSONObject jSONObject, boolean z) {
        LJI(null, str, jSONObject);
    }

    public void LIZJ(C912200Zjj c912200Zjj, String str, JSONObject jSONObject) {
        int iIntValue;
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task failed, @businessName: ");
        sb.append(name());
        sb.append(", error= ");
        sb.append(c912200Zjj);
        C911390ZiQ.LIZIZ("LAI-CoreStrategy", StringBuilderCache.release(sb));
        Integer num = c912200Zjj.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -9999;
        }
        LIZIZ(new InferResponse(iIntValue, c912200Zjj.LIZJ, false, false));
        LJI(c912200Zjj, str, jSONObject);
    }

    public final void LJI(C912200Zjj c912200Zjj, String str, JSONObject jSONObject) {
        Integer num;
        if (LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskName: ");
            sb.append(str);
            sb.append("\ncode: ");
            String str2 = null;
            if (c912200Zjj != null) {
                num = c912200Zjj.LIZ;
            } else {
                num = null;
            }
            sb.append(num);
            sb.append("\nresult: ");
            sb.append(jSONObject);
            sb.append("\nerrorMsg: ");
            if (c912200Zjj != null) {
                str2 = c912200Zjj.LIZJ;
            }
            sb.append(str2);
            ToastUtil.centerToast(StringBuilderCache.release(sb), 1);
        }
    }

    public final void LIZ(int i, AlgorithmPackageInfo algorithmPackageInfo, boolean z) {
        String str;
        long jLongValue;
        String str2;
        Long longOrNull;
        String str3;
        List<String> disableMonitorInferBusinessList = C911510Zic.LIZ.getValue().getDisableMonitorInferBusinessList();
        String str4 = null;
        if (disableMonitorInferBusinessList != null) {
            if (algorithmPackageInfo != null) {
                str3 = algorithmPackageInfo.LIZ;
            } else {
                str3 = null;
            }
            if (disableMonitorInferBusinessList.contains(String.valueOf(str3))) {
                return;
            }
        }
        HashMap map = new HashMap();
        map.put("code", String.valueOf(i));
        if (algorithmPackageInfo != null) {
            str = algorithmPackageInfo.LIZ;
        } else {
            str = null;
        }
        map.put("business_name", String.valueOf(str));
        if (algorithmPackageInfo != null) {
            str4 = algorithmPackageInfo.LIZIZ;
        }
        map.put("business_version", String.valueOf(str4));
        map.put("report_position", "infer_end");
        map.put("report_channel", "0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC911030Zhq abstractC911030Zhq = this.LIZLLL;
        if (abstractC911030Zhq != null && (str2 = abstractC911030Zhq.LIZ) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        map.put("duration", String.valueOf(jCurrentTimeMillis - jLongValue));
        map.put("run_by_event", String.valueOf(z));
        C2359291HGy.LIZLLL().sendLog("liveai_inference", map, new Object[0]);
    }

    public static abstract class MainThreadTaskResultCallback implements InterfaceC912490ZkC {
        @Override // X.InterfaceC912490ZkC
        public final void LIZ(boolean z, C912200Zjj error, C912190Zji outputData, AlgorithmPackageInfo packageInfo, boolean z2) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(outputData, "outputData");
            Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS1S0420000_22(this, z, error, outputData, packageInfo, z2, 0));
        }
    }
}
