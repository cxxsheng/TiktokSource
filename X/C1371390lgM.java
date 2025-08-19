package X;

import Y.AObjectS152S0300000_6;
import Y.AObjectS826S0100000_29;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0lgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1371390lgM implements IFetchEffectListListener {
    public final /* synthetic */ Function1 LIZ;
    public final /* synthetic */ C0T36 LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
    public final void onFail(ExceptionResult exceptionResult) {
        Function1 function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(List<Effect> list) {
        List<Effect> list2 = list;
        C1371370lgK.LIZJ(list2, C0T3F.LIZIZ, C0T3F.LIZ, new AObjectS826S0100000_29(this, 2), new AObjectS152S0300000_6(new AtomicInteger(), this.LIZ, list2, 1));
    }

    public C1371390lgM(C0T36 c0t36, Function1 function1) {
        this.LIZIZ = c0t36;
        this.LIZ = function1;
    }
}
