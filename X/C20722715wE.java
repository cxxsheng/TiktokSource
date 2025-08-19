package X;

import X.C20690415r1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20722715wE<T extends C20690415r1> {
    public final String LIZ;
    public final AbstractC20722515wC<T> LIZIZ;
    public final Function1<T, Boolean> LIZJ;

    public /* synthetic */ C20722715wE(String str, Function1 function1) {
        this(str, new AbstractC20722515wC<T>() { // from class: X.15wD
        }, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20722715wE(String description, AbstractC20722515wC<T> checkedStatus, Function1<? super T, Boolean> checkMethod) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(checkedStatus, "checkedStatus");
        Intrinsics.checkNotNullParameter(checkMethod, "checkMethod");
        this.LIZ = description;
        this.LIZIZ = checkedStatus;
        this.LIZJ = checkMethod;
    }
}
