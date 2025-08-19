package X;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import retrofit2.Call;
import retrofit2.SkipCallbackExecutor;

/* renamed from: X.0sbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637470sbW extends AbstractC1637480sbX {
    public final Executor LIZ;

    public C1637470sbW(Executor executor) {
        this.LIZ = executor;
    }

    @Override // X.AbstractC1637480sbX
    public final InterfaceC1637510sba LIZ(Type type, Annotation[] annotationArr) {
        final Executor executor = null;
        if (C19882112jw.LJFF(type) != Call.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            final Type typeLJ = C19882112jw.LJ(0, (ParameterizedType) type);
            if (!C19882112jw.LJIIIIZZ(annotationArr, SkipCallbackExecutor.class)) {
                executor = this.LIZ;
            }
            return new InterfaceC1637510sba<Object, Call<?>>() { // from class: X.0sbT
                @Override // X.InterfaceC1637510sba
                public final Type responseType() {
                    return typeLJ;
                }

                @Override // X.InterfaceC1637510sba
                public final Object LIZ(C19881312jo c19881312jo) {
                    Executor executor2 = executor;
                    if (executor2 != null) {
                        return new C1637400sbP(executor2, c19881312jo);
                    }
                    return c19881312jo;
                }
            };
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
