package X;

import com.bytedance.objectcontainer.ObjectContainer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429630GmE implements InterfaceC680210QfQ, InterfaceC740980SvF {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Map<Object, Integer> c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C429630GmE.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C429630GmE(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.c = new LinkedHashMap();
    }

    public final int LIZ(Object obj) {
        if (this.c.containsKey(obj)) {
            Object obj2 = ((LinkedHashMap) this.c).get(obj);
            Intrinsics.checkNotNull(obj2);
            return ((Number) obj2).intValue();
        }
        int iHashCode = obj.hashCode();
        this.c.put(obj, Integer.valueOf(iHashCode));
        return iHashCode;
    }

    @Override // X.InterfaceC740980SvF
    public final void LJJIJIIJIL(C0GR3 listener) {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iLIZ = LIZ(listener);
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.b.getValue(this, d[0]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZLLL(iLIZ);
        }
        this.c.remove(listener);
    }

    @Override // X.InterfaceC740980SvF
    public final void LJJLIL(C0GR3 listener) {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iLIZ = LIZ(listener);
        C429610GmC c429610GmC = new C429610GmC(listener);
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.b.getValue(this, d[0]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZ(iLIZ, c429610GmC);
        }
    }

    @Override // X.InterfaceC740980SvF
    public final void LJL(C0GR3 listener) {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iLIZ = LIZ(listener);
        C429610GmC c429610GmC = new C429610GmC(listener);
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.b.getValue(this, d[0]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZ(iLIZ, c429610GmC);
        }
    }
}
