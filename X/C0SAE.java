package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAE implements InterfaceC732710Shu, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC732710Shu
    public final void LIZIZ(C733600SjL sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732710Shu
    public final void a9(int i, int i2, String str, String packUUID) {
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC732710Shu
    public final void show() {
        ((InterfaceC711480Rol) this.b.getValue()).LIZ(false);
    }

    @Override // X.InterfaceC732710Shu
    public final void LIZ(C733600SjL sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    public C0SAE(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZ(this, InterfaceC711480Rol.class);
    }
}
