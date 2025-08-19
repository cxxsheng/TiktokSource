package com.bytedance.android.btm.impl.virtualnode;

import X.C2303321Ez1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class VirtualNodeManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final LazySet LIZIZ;
    public static final VirtualNodeManager LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(VirtualNodeManager.class), "bcmParamsCallback", "getBcmParamsCallback()Lcom/bytedance/android/btm/impl/virtualnode/VirtualNodeBcmParamsCallback;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZJ = new VirtualNodeManager();
        LIZIZ = new LazySet(AFLambdaS348S0000000_50.get$arr$(202));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(final java.lang.String r29, final java.lang.String r30, com.bytedance.android.bcm.api.model.BcmParams r31) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.virtualnode.VirtualNodeManager.LIZ(java.lang.String, java.lang.String, com.bytedance.android.bcm.api.model.BcmParams):java.lang.String");
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("original_url", str);
            jSONObject.put("source", str2);
            jSONObject.put("source_btm_token", str3);
            jSONObject.put("create_token_success", z);
            jSONObject.put("message", str4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.virtualnode.VirtualNodeManager", "logBtmExternalEvoke", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("btm_external_evoke", jSONObject));
    }
}
