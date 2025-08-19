package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O01, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0O01<T> {
    public final String LIZ;

    public abstract void LIZ(View view, T t2);

    public abstract T LIZIZ(String str);

    public C0O01(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
    }
}
