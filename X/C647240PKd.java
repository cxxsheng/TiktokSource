package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647240PKd {
    public static final <T> T LIZ(InterfaceC647230PKc interfaceC647230PKc, InterfaceC647250PKe<T> remoteObj) {
        Intrinsics.checkNotNullParameter(interfaceC647230PKc, "<this>");
        Intrinsics.checkNotNullParameter(remoteObj, "remoteObj");
        Map<String, String> objToken = remoteObj.getObjToken();
        String str = null;
        if (objToken != null) {
            str = objToken.get("_obj_id");
        }
        if ((str instanceof String) && str != null) {
            return (T) interfaceC647230PKc.LJJJ(new C647220PKb<>(str));
        }
        throw new IllegalArgumentException("not a valid RemoteObject");
    }

    public static final <T, R extends InterfaceC647250PKe<T>> R LIZIZ(InterfaceC647230PKc interfaceC647230PKc, T obj, Function0<? extends R> ctor) {
        Intrinsics.checkNotNullParameter(interfaceC647230PKc, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(ctor, "ctor");
        C647220PKb<T> c647220PKbLJIL = interfaceC647230PKc.LJIL(obj);
        Intrinsics.checkNotNullParameter(c647220PKbLJIL, "<this>");
        R rInvoke = ctor.invoke();
        rInvoke.setObjToken(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("_obj_id", c647220PKbLJIL.LIZ)));
        return rInvoke;
    }
}
