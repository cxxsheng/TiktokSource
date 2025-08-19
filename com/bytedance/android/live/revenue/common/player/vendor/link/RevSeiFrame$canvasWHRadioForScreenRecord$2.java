package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.C0ZN8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$canvasWHRadioForScreenRecord$2 extends FunctionReferenceImpl implements Function0<Float> {
    public RevSeiFrame$canvasWHRadioForScreenRecord$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseCanvasWHRatioForScreenRecord", "parseCanvasWHRatioForScreenRecord()F", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float fFloatValue;
        Pair pair;
        String string;
        float f;
        float f2;
        String string2;
        Object obj;
        String string3;
        String string4;
        Object obj2;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        try {
            C0ZN8 c0zn8LJFF = revSeiFrame.LJFF();
            if (c0zn8LJFF == null) {
                pair = (Pair) revSeiFrame.LJIILLIIL.getValue();
                if (pair == null) {
                    pair = TuplesKt.to(1, 1);
                }
            } else {
                pair = TuplesKt.to(Integer.valueOf(c0zn8LJFF.LJFF()), Integer.valueOf(c0zn8LJFF.LJ()));
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            JSONObject jSONObjectLIZJ = revSeiFrame.LIZJ();
            String str = "";
            if (jSONObjectLIZJ == null || (obj2 = jSONObjectLIZJ.get("game_clip")) == null || (string = obj2.toString()) == null) {
                string = "";
            }
            Object obj3 = new JSONObject(string).get("w");
            if (obj3 != null && (string4 = obj3.toString()) != null) {
                f = Float.parseFloat(string4);
            } else {
                f = 1.0f;
            }
            JSONObject jSONObjectLIZJ2 = revSeiFrame.LIZJ();
            if (jSONObjectLIZJ2 != null && (obj = jSONObjectLIZJ2.get("game_clip")) != null && (string3 = obj.toString()) != null) {
                str = string3;
            }
            Object obj4 = new JSONObject(str).get("h");
            if (obj4 != null && (string2 = obj4.toString()) != null) {
                f2 = Float.parseFloat(string2);
            } else {
                f2 = 1.0f;
            }
            fFloatValue = ((iIntValue * f) * 1.0f) / (iIntValue2 * f2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pacan2whrat1foscrrec", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Float fValueOf = Float.valueOf(1.0f);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = fValueOf;
            }
            fFloatValue = ((Number) objCreateFailure).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }
}
