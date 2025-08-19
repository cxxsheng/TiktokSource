package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$uiLayoutServerIndex$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$uiLayoutServerIndex$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseUILayoutServerIndex", "parseUILayoutServerIndex()Ljava/lang/Integer;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        Integer numValueOf = null;
        try {
            if (revSeiFrame.LIZIZ() < 0 || revSeiFrame.LJII() < 0) {
                return null;
            }
            Long lLJIILJJIL = RevSeiFrame.LJIILJJIL(revSeiFrame.LJII(), revSeiFrame.LIZ);
            if (lLJIILJJIL == null) {
                return null;
            }
            numValueOf = Integer.valueOf((int) lLJIILJJIL.longValue());
            return numValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pauilayser1ind", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                numValueOf = objCreateFailure;
            }
            return numValueOf;
        }
    }
}
