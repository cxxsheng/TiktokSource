package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GA2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GA2 implements IFetchEffectChannelListener {
    public final Function1<EffectChannelResponse, Unit> LIZ;
    public final Function1<ExceptionResult, Unit> LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        this.LIZIZ.invoke(exceptionResult);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.invoke(response);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GA2(Function1<? super EffectChannelResponse, Unit> success, Function1<? super ExceptionResult, Unit> failed) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.LIZ = success;
        this.LIZIZ = failed;
    }
}
