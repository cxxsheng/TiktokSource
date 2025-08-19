package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733050SiS implements InterfaceC737680Spv, InterfaceC680210QfQ {
    public final StickerItemModel a;
    public final ObjectContainer b;
    public final Lazy c;

    @Override // X.InterfaceC737680Spv
    public final void LIZ() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZIZ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        ((InterfaceC718580S0n) this.c.getValue()).R50(this.a, packUuid);
    }

    public C733050SiS(StickerItemModel stickerItemModel, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = stickerItemModel;
        this.b = diContainer;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC718580S0n.class);
    }
}
