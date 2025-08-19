package X;

import Y.AObjectS121S0000000_28;
import bolts.Continuation;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;

/* renamed from: X.0kyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1344060kyH {
    public final /* synthetic */ C1343360kx9 LIZ;

    public C1344060kyH(C1343360kx9 c1343360kx9) {
        this.LIZ = c1343360kx9;
    }

    public final void LIZ(final Continuation<C0GU1, Void> continuation) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0GU1 c0gu1 = this.LIZ.LIZ;
        if (c0gu1 == null) {
            IExternalService.Companion.getOrDefault().abilityService().effectService().buildEffectPlatform(this.LIZ.LJII, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0kyI
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(C0GU1 c0gu12) {
                    C0GU1 c0gu13 = c0gu12;
                    if (c0gu13 != null) {
                        this.LIZJ.LIZ.LIZ = c0gu13;
                        taskCompletionSource.trySetResult(c0gu13);
                        taskCompletionSource.getTask().continueWith(continuation);
                    }
                }
            }, new AObjectS121S0000000_28(5));
        } else {
            taskCompletionSource.trySetResult(c0gu1);
            taskCompletionSource.getTask().continueWith(continuation);
        }
    }
}
