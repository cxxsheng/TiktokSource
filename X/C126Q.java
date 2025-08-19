package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.126Q, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126Q extends C127H {
    public static final /* synthetic */ KProperty<Object>[] d;
    public long b;
    public final C127F c;

    @Override // X.C127H
    public final void LIZLLL() {
        LJFF("");
    }

    @Override // X.C127H
    public final void LJ() {
        LJFF("");
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C126Q.class, "rtcSDKError", "getRtcSDKError()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        d = new KProperty[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126Q(C197407125i cgCoreMonitor) {
        super(cgCoreMonitor);
        Intrinsics.checkNotNullParameter(cgCoreMonitor, "cgCoreMonitor");
        C127F c127f = new C127F();
        this.c = c127f;
        KProperty<Object> property = d[0];
        Intrinsics.checkNotNullParameter(property, "property");
        if (c127f.LIZLLL == 0) {
            c127f.LIZLLL = c127f.LIZIZ;
            C197407125i c197407125i = this.a;
            String str = c127f.LIZ;
            Object obj = c127f.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
            c197407125i.LJJJJJL(obj, str);
        }
        T t2 = c127f.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(String str) {
        Object obj;
        Object objInvoke;
        C127F c127f = this.c;
        KProperty<Object> property = d[0];
        c127f.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        c127f.LIZLLL = str;
        C197407125i c197407125i = this.a;
        String str2 = c127f.LIZ;
        Function1<? super T, ? extends Object> function1 = c127f.LIZJ;
        if (function1 != 0 && (objInvoke = function1.invoke(str)) != null) {
            obj = objInvoke;
        } else {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.Any");
            obj = str;
        }
        c197407125i.LJJJJJL(obj, str2);
    }
}
