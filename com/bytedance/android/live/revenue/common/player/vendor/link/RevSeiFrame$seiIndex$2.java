package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$seiIndex$2 extends FunctionReferenceImpl implements Function0<Long> {
    public RevSeiFrame$seiIndex$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseSeiIndex", "parseSeiIndex()Ljava/lang/Long;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) revSeiFrame.LIZ, "sei_index", 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                return -1L;
            }
            return RevSeiFrame.LJIILJJIL(iIndexOf$default, revSeiFrame.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "paseiind", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Long) objCreateFailure;
        }
    }
}
