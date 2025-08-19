package X;

import X.InterfaceC1780606rR;
import com.bytedance.kmp.live.datacontext.ConstantMemberConfig$1;
import io.reactivex.subjects.CompletableSubject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0bGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971000bGZ<T> extends C971010bGa<InterfaceC1780606rR<T>> {
    public final Function0<? extends T> LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C971000bGZ(CompletableSubject onCleared, Function0 fallback) {
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ConstantMemberConfig$1 valueGetter = new PropertyReference1Impl() { // from class: com.bytedance.kmp.live.datacontext.ConstantMemberConfig$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC1780606rR) obj).getValue();
            }
        };
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        super(onCleared, new ALambdaS907S0100000_23(valueGetter, (Function1<Object, ? extends Object>) 20));
        this.LIZLLL = fallback;
    }
}
