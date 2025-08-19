package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC13457058i {
    public final Function1<Object, Unit> a;
    public final Function1<Object, Unit> b;

    public abstract int LIZ();

    public abstract View LIZIZ();

    public abstract int LIZJ();

    public abstract int LIZLLL();

    public AbstractC13457058i(Function1<Object, Unit> onCancel, Function1<Object, Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        this.a = onCancel;
        this.b = onConfirm;
    }
}
