package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7I implements InterfaceC1357870lKY {
    public static final C0G7I LIZ = new C0G7I();

    @Override // X.InterfaceC1357870lKY
    public final void LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // X.InterfaceC1357870lKY
    public final void LIZIZ(String musicId, Function0 onError, Function1 onProgress, Function2 onSuccess, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        onError.invoke();
    }
}
