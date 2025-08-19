package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772060UAf extends EffectFilterRegistry.FilterLogic {
    public final Function1<Effect, Boolean> LIZIZ;

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry.FilterLogic
    public final Function1<Effect, Boolean> LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C772060UAf(Function1<? super Effect, Boolean> filter) {
        super("generic_template", filter);
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZIZ = filter;
    }
}
