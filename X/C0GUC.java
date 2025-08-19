package X;

import android.app.Activity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GUC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUC implements InterfaceC680210QfQ, InterfaceC736130SnQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC736130SnQ
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0GUC.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC736130SnQ
    public final boolean isVisible() {
        return Intrinsics.areEqual(ActivityStack.getTopActivity(), this.b.getValue(this, c[0]));
    }

    public C0GUC(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
    }
}
