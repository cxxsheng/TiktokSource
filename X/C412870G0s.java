package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412870G0s implements IFetchEffectListener {
    public final /* synthetic */ Function1<String, Unit> LIZ;
    public final /* synthetic */ Function1<Effect, Unit> LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectPrefetchComponent fetchEffect onSuccess response: ");
        sb.append(effect);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (effect != null) {
            this.LIZIZ.invoke(effect);
        } else {
            this.LIZ.invoke("effect is null");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C412870G0s(Function1<? super String, Unit> function1, Function1<? super Effect, Unit> function12) {
        this.LIZ = function1;
        this.LIZIZ = function12;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectPrefetchComponent fetchEffect onFail e: ");
        sb.append(e.getMsg());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        this.LIZ.invoke(e.getMsg());
    }
}
