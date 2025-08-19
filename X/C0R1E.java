package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R1E, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1E implements InterfaceC685820QoT, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R1E.class, "controlProgressApiComponent", "getControlProgressApiComponent()Lcom/ss/android/ugc/gamora/recorder/progress/ControlProgressApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC685820QoT
    public final void B7() {
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f != null) {
            c0r1f.B7();
        }
    }

    @Override // X.InterfaceC685820QoT
    public final boolean LIZ() {
        C0R00 c0r00Ie;
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f == null || (c0r00Ie = c0r1f.Ie()) == null || c0r00Ie.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC685820QoT
    public final void LIZIZ() {
        C0R00 c0r00Ie;
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f != null && (c0r00Ie = c0r1f.Ie()) != null) {
            c0r00Ie.setRecordOnStickerPanel(false);
        }
    }

    public C0R1E(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0R1F.class);
    }
}
