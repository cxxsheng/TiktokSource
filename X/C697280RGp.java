package X;

import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697280RGp implements InterfaceC697320RGt, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC697320RGt
    public final RecordStickerPanelScene create() {
        ObjectContainer objectContainer = this.a;
        C697270RGo c697270RGo = new C697270RGo(objectContainer);
        final ObjectContainer objectContainer2 = this.a;
        return new RecordStickerPanelScene(objectContainer, c697270RGo, new InterfaceC2307171FCm(objectContainer2) { // from class: X.0QmM
            public final ObjectContainer LIZ;
            public final boolean LIZIZ;

            {
                Intrinsics.checkNotNullParameter(objectContainer2, "diContainer");
                this.LIZ = objectContainer2;
                this.LIZIZ = StudioCreateCameraSpecificationsRecord.LIZ();
            }

            @Override // X.InterfaceC2307171FCm
            public final void onShow(boolean z) {
                InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.LIZ.LJIILIIL(null, InterfaceC684500QmL.class);
                if (interfaceC684500QmL != null) {
                    interfaceC684500QmL.v70(z);
                    if (interfaceC684500QmL.PE0()) {
                        return;
                    }
                    interfaceC684500QmL.VT0(!z, false, this.LIZIZ);
                }
            }
        }, new C0MB1() { // from class: X.0RGs
            @Override // X.C0MB1
            public final C0GX3 LIZ(Object obj) {
                throw null;
            }
        }, new ALambdaS893S0100000_9(this, 641));
    }

    public C697280RGp(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}
