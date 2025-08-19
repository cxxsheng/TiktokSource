package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.C0ZN8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$cropSeiData$2 extends FunctionReferenceImpl implements Function0<C0ZN8> {
    public RevSeiFrame$cropSeiData$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseCropSeiData", "parseCropSeiData()Lcom/bytedance/android/livesdk/model/RevCropSeiData;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C0ZN8 invoke() {
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        Object obj = null;
        try {
            C0ZN8 c0zn8LJIILLIIL = revSeiFrame.LJIILLIIL();
            if (c0zn8LJIILLIIL != null) {
                return c0zn8LJIILLIIL;
            }
            C0ZN8 c0zn8LJIILL = revSeiFrame.LJIILL();
            if (c0zn8LJIILL == null) {
                return null;
            }
            return c0zn8LJIILL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pacroseid", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C0ZN8) obj;
        }
    }
}
