package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701030RVa implements InterfaceC288860BDt {
    public static final C701030RVa LIZ = new C701030RVa();

    @Override // X.InterfaceC288860BDt
    public final Bundle LIZ() {
        return null;
    }

    @Override // X.InterfaceC288860BDt
    public final void LIZIZ(FragmentActivity context, String enterFrom, int i, Bundle bundle, Function0 onLoginSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onLoginSuccess, "onLoginSuccess");
    }

    @Override // X.InterfaceC288860BDt
    public final void LIZJ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // X.InterfaceC288860BDt
    public final boolean isLogin() {
        return true;
    }
}
