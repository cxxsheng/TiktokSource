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

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$canvasWHRatio$2 extends FunctionReferenceImpl implements Function0<Float> {
    public RevSeiFrame$canvasWHRatio$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseCanvasWHRatio", "parseCanvasWHRatio()F", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float fFloatValue;
        Pair pair;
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
            fFloatValue = (((Number) pair.getFirst()).intValue() * 1.0f) / ((Number) pair.getSecond()).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pacan2whrat1", "java/lang/Throwable", ProfileManager.VERSION);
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
