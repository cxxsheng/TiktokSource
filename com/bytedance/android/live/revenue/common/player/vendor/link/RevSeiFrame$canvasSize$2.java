package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public /* synthetic */ class RevSeiFrame$canvasSize$2 extends FunctionReferenceImpl implements Function0<Pair<? extends Integer, ? extends Integer>> {
    public RevSeiFrame$canvasSize$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseCanvasSize", "parseCanvasSize()Lkotlin/Pair;", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Pair<? extends Integer, ? extends Integer> invoke() {
        String strOptString;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        Pair<? extends Integer, ? extends Integer> pair = null;
        try {
            JSONObject jSONObjectLIZJ = revSeiFrame.LIZJ();
            if (jSONObjectLIZJ == null || (strOptString = jSONObjectLIZJ.optString("canvas")) == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strOptString);
            pair = TuplesKt.to(Integer.valueOf(jSONObject.optInt("width")), Integer.valueOf(jSONObject.optInt("height")));
            return pair;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pacan2si", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                pair = objCreateFailure;
            }
            return pair;
        }
    }
}
