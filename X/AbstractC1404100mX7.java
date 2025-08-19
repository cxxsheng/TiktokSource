package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1404100mX7<T> {
    public final View LIZ;

    public abstract void LIZ(T t2);

    public abstract void LIZJ();

    public View LIZIZ() {
        return this.LIZ;
    }

    public AbstractC1404100mX7(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
    }
}
