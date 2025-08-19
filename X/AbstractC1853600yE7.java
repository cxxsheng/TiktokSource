package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1853600yE7 {
    public final String LIZ;
    public final Function1<View, Unit> LIZIZ;

    public Function1<View, Unit> LIZ() {
        return this.LIZIZ;
    }

    public String LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1853600yE7(String text, Function1<? super View, Unit> clickAction) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.LIZ = text;
        this.LIZIZ = clickAction;
    }
}
