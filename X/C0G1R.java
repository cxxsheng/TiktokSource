package X;

import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0G1R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G1R implements IFetchEffectListListener {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ Function2<String, Integer, Unit> LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(List<Effect> list) {
        Function0<Unit> function0 = this.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[PHI: r1
      0x0019: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:8:0x000e, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r4) {
        /*
            r3 = this;
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, kotlin.Unit> r2 = r3.LIZIZ
            if (r2 == 0) goto L18
            if (r4 == 0) goto Lc
            java.lang.String r1 = r4.getMsg()
            if (r1 != 0) goto L19
        Lc:
            java.lang.String r1 = ""
            if (r4 != 0) goto L19
            r0 = 1
        L11:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.invoke(r1, r0)
        L18:
            return
        L19:
            int r0 = r4.getErrorCode()
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0G1R.onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G1R(Function0<Unit> function0, Function2<? super String, ? super Integer, Unit> function2) {
        this.LIZ = function0;
        this.LIZIZ = function2;
    }
}
