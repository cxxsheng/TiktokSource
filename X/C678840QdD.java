package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678840QdD {
    public final Function1<Boolean, Unit> LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C678840QdD(Function1<? super Boolean, Unit> quickPublishPromptVisibleChanged, Function1<? super Boolean, Unit> slidesPromptVisibleChanged, Function1<? super Boolean, Unit> slideEffectVisibleChanged) {
        Intrinsics.checkNotNullParameter(quickPublishPromptVisibleChanged, "quickPublishPromptVisibleChanged");
        Intrinsics.checkNotNullParameter(slidesPromptVisibleChanged, "slidesPromptVisibleChanged");
        Intrinsics.checkNotNullParameter(slideEffectVisibleChanged, "slideEffectVisibleChanged");
        this.LIZ = quickPublishPromptVisibleChanged;
        this.LIZIZ = slidesPromptVisibleChanged;
        this.LIZJ = slideEffectVisibleChanged;
    }
}
