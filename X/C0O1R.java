package X;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* renamed from: X.0O1R, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1R<T> {
    public final String LIZ;
    public final Function1<Object, T> LIZIZ;
    public final C605410Ni4<T> LIZJ;
    public final KMutableProperty1<ConstraintLayout.LayoutParams, T> LIZLLL;

    public C0O1R(String name, Function1 inputTransformer, C605410Ni4 key, MutablePropertyReference1Impl prop) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inputTransformer, "inputTransformer");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(prop, "prop");
        this.LIZ = name;
        this.LIZIZ = inputTransformer;
        this.LIZJ = key;
        this.LIZLLL = prop;
    }
}
