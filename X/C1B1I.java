package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B1I, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B1I {
    public final C1B1H a;

    public void LIZJ(C1690660tzJ c1690660tzJ) {
    }

    public void LIZLLL(C1690660tzJ c1690660tzJ) {
    }

    public void LJ(Bundle bundle) {
    }

    public void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public boolean LJI(boolean z) {
        return false;
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStop() {
    }

    public final LifecycleOwner LIZ() {
        return this.a.getLifecycleOwner();
    }

    public final C1B1A LIZIZ() {
        return this.a.getViewModel();
    }

    public C1B1I(C1B1H mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
    }
}
