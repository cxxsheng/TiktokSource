package X;

import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0era, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109270era extends AbstractC19824012aZ<Dialog> {
    public static final C1109270era e = new C1109270era();
    public static C1109300erd f;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        C1109300erd c1109300erd = f;
        if (c1109300erd != null && (strLIZIZ = c1109300erd.LIZIZ()) != null && strLIZIZ.length() != 0 && fragmentActivityLIZJ != null) {
            C2269181Dl3.LIZ(fragmentActivityLIZJ).LIZIZ(strLIZIZ, null);
        }
        return null;
    }
}
