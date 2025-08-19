package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.C283990Axu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$seiJsonObject$2 extends FunctionReferenceImpl implements Function0<JSONObject> {
    public RevSeiFrame$seiJsonObject$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "convertSeiToJson", "convertSeiToJson()Lorg/json/JSONObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final JSONObject invoke() {
        Object obj;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        try {
            Lazy lazy = C283990Axu.LIZ;
            JSONObject jSONObjectLIZ = C283990Axu.LIZ(revSeiFrame.LIZ);
            boolean zHas = jSONObjectLIZ.has("info");
            JSONObject jSONObject = jSONObjectLIZ;
            if (zHas) {
                boolean zHas2 = jSONObjectLIZ.has("source");
                jSONObject = jSONObjectLIZ;
                if (zHas2) {
                    boolean zAreEqual = Intrinsics.areEqual(jSONObjectLIZ.optString("source"), "zego");
                    jSONObject = jSONObjectLIZ;
                    if (zAreEqual) {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZ, "info");
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                        jSONObject = jSONObject2;
                    }
                }
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "con1seitj", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (JSONObject) obj2;
    }
}
