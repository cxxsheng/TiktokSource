package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.qrcode.impl.ScanQRCodeComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686550Qpe implements ReadOnlyProperty<Object, ScanQRCodeComponent> {
    public ScanQRCodeComponent a;
    public final /* synthetic */ ObjectContainer b;

    public C686550Qpe(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadOnlyProperty
    public final ScanQRCodeComponent getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        ScanQRCodeComponent scanQRCodeComponent = this.a;
        if (scanQRCodeComponent == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(ScanQRCodeComponent.class);
            ScanQRCodeComponent scanQRCodeComponent2 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, ScanQRCodeComponent.class);
                scanQRCodeComponent2 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = scanQRCodeComponent2;
            return scanQRCodeComponent2;
        }
        return scanQRCodeComponent;
    }
}
