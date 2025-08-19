package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480380oW9 implements InterfaceC1610706Cg, C07VH {
    public final AssetsService a;
    public final InterfaceC1480300oW1 b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ() {
        this.b.YC();
    }

    public C1480380oW9(AssetsService assertService, InterfaceC1480300oW1 effectService) {
        Intrinsics.checkNotNullParameter(assertService, "assertService");
        Intrinsics.checkNotNullParameter(effectService, "effectService");
        this.a = assertService;
        this.b = effectService;
    }

    public final void LIZLLL(final long j, final long j2, final Function0<Unit> endCallback) {
        Intrinsics.checkNotNullParameter(endCallback, "endCallback");
        try {
            ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).initGiftResourceManager(C1621630sBy.LJI());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.pre2.int112", "inres2man5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        InterfaceC21212917t6 interfaceC21212917t6 = new InterfaceC21212917t6() { // from class: X.0oW5
            @Override // X.InterfaceC21212917t6
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC21212917t6
            public final void LIZ(long j3) {
                endCallback.invoke();
            }

            @Override // X.InterfaceC21212917t6
            public final void onFailed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                endCallback.invoke();
            }

            @Override // X.InterfaceC21212917t6
            public final void LIZLLL(long j3, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                endCallback.invoke();
                C1480380oW9 c1480380oW9 = this;
                long j4 = j;
                c1480380oW9.b.uv(c1480380oW9.b.u90(new C1480370oW8(j2, c1480380oW9, j4)), "_Interact_preview", null);
            }
        };
        if (this.a.Wa(j) == null) {
            endCallback.invoke();
            ALogger.e("InteractGiftPreviewService", "assertModel is null");
        } else {
            this.a.Kg0(j, interfaceC21212917t6, 1005);
        }
    }
}
