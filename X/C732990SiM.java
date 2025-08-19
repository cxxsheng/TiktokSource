package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732990SiM implements InterfaceC737680Spv, InterfaceC680210QfQ {
    public final StickerItemModel a;
    public final ObjectContainer b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZ() {
        ((InterfaceC732920SiF) this.c.getValue()).Je1(this.a, "");
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZIZ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        ((InterfaceC732920SiF) this.c.getValue()).Je1(this.a, packUuid);
    }

    public C732990SiM(StickerItemModel sticker, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = sticker;
        this.b = diContainer;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732920SiF.class);
    }
}
