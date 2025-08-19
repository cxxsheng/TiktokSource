package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.183P, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183P {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C183P();
    }

    @JvmStatic
    @CheckReturnValue
    public static final <T extends C1627510sLS> Pair<T, Disposable> LIZ(Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        T tInvoke = factory.invoke();
        return TuplesKt.to(tInvoke, Disposables.INSTANCE.fromAction(new ALambdaS846S0100000_15((C1627510sLS) tInvoke, (C1627510sLS) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
    }

    @JvmStatic
    public static final C1627510sLS LJFF(Object obj) {
        C183R c183r = C183Q.LIZ.LIZ.get(obj);
        if (c183r != null) {
            return c183r.LIZ;
        }
        return null;
    }

    @JvmStatic
    public static final C1781406rZ LIZIZ(Fragment owner, Function1 function1) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new C1781406rZ(owner, (Function1<? super Class<?>, ? extends Object>) function1);
    }

    @JvmStatic
    public static final C1781406rZ LIZJ(FragmentActivity owner, Function1 function1) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new C1781406rZ(owner, (Function1<? super Class<?>, ? extends Object>) function1);
    }

    @JvmStatic
    public static final void LIZLLL(Object obj, C1627510sLS self) {
        Intrinsics.checkNotNullParameter(self, "self");
        C183Q.LIZ(obj, self);
    }

    @JvmStatic
    public static final C1627510sLS LJ(Class cls, Object obj) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        C1627510sLS c1627510sLSLJFF = LJFF(obj);
        if (c1627510sLSLJFF == null || !cls.isAssignableFrom(c1627510sLSLJFF.getClass())) {
            c1627510sLSLJFF = null;
        }
        if (!(c1627510sLSLJFF instanceof C1627510sLS)) {
            return null;
        }
        return c1627510sLSLJFF;
    }
}
