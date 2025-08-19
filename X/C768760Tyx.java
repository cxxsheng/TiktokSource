package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768760Tyx implements ReadOnlyProperty<Object, EditSlideSlipBottomStickerApi> {
    public EditSlideSlipBottomStickerApi a;
    public final /* synthetic */ ObjectContainer b;

    public C768760Tyx(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final EditSlideSlipBottomStickerApi getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = this.a;
        if (editSlideSlipBottomStickerApi == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(EditSlideSlipBottomStickerApi.class);
            ?? r0 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, EditSlideSlipBottomStickerApi.class);
                r0 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = r0;
            return r0;
        }
        return editSlideSlipBottomStickerApi;
    }
}
