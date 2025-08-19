package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$appDataTs$2 extends FunctionReferenceImpl implements Function0<Long> {
    public RevSeiFrame$appDataTs$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseAppdataTimestamp", "parseAppdataTimestamp()Ljava/lang/Long;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        try {
            int iLIZIZ = revSeiFrame.LIZIZ();
            if (iLIZIZ < 0) {
                return -1L;
            }
            return RevSeiFrame.LJIILJJIL(StringsKt__StringsKt.indexOf$default((CharSequence) revSeiFrame.LIZ, "timestamp", iLIZIZ, false, 4, (Object) null), revSeiFrame.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "paapp14tim3", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Long) objCreateFailure;
        }
    }
}
