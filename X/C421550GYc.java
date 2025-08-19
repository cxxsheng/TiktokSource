package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421550GYc implements InterfaceC740980SvF, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C421550GYc.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public final C0GX3 LIZ() {
        ComponentCallbacks2 componentCallbacks2 = (Activity) this.b.getValue(this, c[0]);
        if (componentCallbacks2 instanceof C0GX3) {
            return (C0GX3) componentCallbacks2;
        }
        return null;
    }

    @Override // X.InterfaceC740980SvF
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GX3 c0gx3LIZ = LIZ();
        if (c0gx3LIZ != null) {
            c0gx3LIZ.LJJIJIIJIL(listener);
        }
    }

    @Override // X.InterfaceC740980SvF
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GX3 c0gx3LIZ = LIZ();
        if (c0gx3LIZ != null) {
            c0gx3LIZ.LJJLIL(listener);
        }
    }

    @Override // X.InterfaceC740980SvF
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GX3 c0gx3LIZ = LIZ();
        if (c0gx3LIZ != null) {
            c0gx3LIZ.LJL(listener);
        }
    }

    public C421550GYc(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
    }
}
