package X;

import com.ss.android.ugc.aweme.social.tools.ComposerEffectChecker;
import com.ss.android.ugc.aweme.social.tools.ComposerToolsService;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC413680G3v<V> implements Callable {
    public final /* synthetic */ ComposerToolsService a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function1<Effect, Unit> c;

    /* JADX WARN: Multi-variable type inference failed */
    public CallableC413680G3v(ComposerToolsService composerToolsService, String str, Function1<? super Effect, Unit> function1) {
        this.a = composerToolsService;
        this.b = str;
        this.c = function1;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ComposerEffectChecker composerEffectChecker = (ComposerEffectChecker) this.a.LIZ.getValue();
        String str = this.b;
        final Function1<Effect, Unit> function1 = this.c;
        composerEffectChecker.LIZ(str, new IFetchEffectListener() { // from class: X.0G0n
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Function1<Effect, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(effect);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Effect, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }
        });
        return Unit.INSTANCE;
    }
}
