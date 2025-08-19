package X;

import X.InterfaceC969610bEK;
import com.bytedance.kmp.live.datacontext.MutableMemberConfig$1;
import io.reactivex.subjects.CompletableSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* renamed from: X.0bGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970990bGY<T> extends C971010bGa<InterfaceC969610bEK<T>> {
    public final T LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C970990bGY(CompletableSubject onCleared, Object obj) {
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        MutableMemberConfig$1 valueGetter = new MutablePropertyReference1Impl() { // from class: com.bytedance.kmp.live.datacontext.MutableMemberConfig$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((InterfaceC969610bEK) obj2).LIZJ();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj2, Object obj3) {
                ((InterfaceC969610bEK) obj2).LIZIZ(obj3);
            }
        };
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        super(onCleared, new ALambdaS907S0100000_23(valueGetter, (Function1<Object, ? extends Object>) 20));
        this.LIZLLL = obj;
    }
}
