package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$version$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$version$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseVersionByString", "parseVersionByString()Ljava/lang/Integer;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int iIndexOf$default;
        Long lLJIILJJIL;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        Integer numValueOf = null;
        try {
            int iLIZIZ = revSeiFrame.LIZIZ();
            if (iLIZIZ < 0 || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) revSeiFrame.LIZ, MicroConstants.Key.VERSION, iLIZIZ, false, 4, (Object) null)) < 0 || (lLJIILJJIL = RevSeiFrame.LJIILJJIL(iIndexOf$default, revSeiFrame.LIZ)) == null) {
                return null;
            }
            numValueOf = Integer.valueOf((int) lLJIILJJIL.longValue());
            return numValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pavebstr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                numValueOf = objCreateFailure;
            }
            return numValueOf;
        }
    }
}
