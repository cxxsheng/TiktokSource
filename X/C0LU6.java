package X;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: X.0LU6, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0LU6<DataType> {
    Object LIZ(int i, String str, long j, Continuation continuation);

    Unit LIZIZ();

    Unit LIZJ();

    Object LIZLLL(List list, Continuation continuation);

    Object LJ(String str, List<? extends DataType> list, Continuation<? super C0LUF<DataType>> continuation);

    Object LJFF(int i, long j, Continuation continuation);

    void onInit();

    void onRelease();
}
