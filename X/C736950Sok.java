package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736950Sok implements InterfaceC733730SjY<C736840SoZ>, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final C680150QfK d;
    public boolean e;

    @Override // X.InterfaceC733730SjY
    public final boolean L9() {
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZ(int i) {
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C736950Sok.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LIZLLL(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJFF(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJI(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJII(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILJJIL(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILL(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILLIIL(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJ(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJ(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(C736840SoZ c736840SoZ) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIIZ(C736840SoZ c736840SoZ) {
        if (c736840SoZ != null) {
            this.e = true;
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIJ(C736840SoZ c736840SoZ) {
        C736840SoZ c736840SoZ2 = c736840SoZ;
        if (c736840SoZ2 != null && this.e) {
            TagPanelApi tagPanelApi = (TagPanelApi) this.b.getValue();
            if (tagPanelApi != null) {
                tagPanelApi.onGestureEvent(c736840SoZ2, TagPanelApi.TagStickerGestureEventType.MOVE);
            }
            this.e = false;
        }
    }

    public C736950Sok(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, TagPanelApi.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJ(C736840SoZ c736840SoZ, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(C736840SoZ c736840SoZ, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIL(C736840SoZ c736840SoZ, Float f2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJI(C736840SoZ c736840SoZ, boolean z) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, C736840SoZ c736840SoZ) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, C736840SoZ c736840SoZ) {
        String str;
        C731290Sfc c731290Sfc;
        C736840SoZ c736840SoZ2 = c736840SoZ;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (c736840SoZ2 != null) {
            int i = C736850Soa.LIZ[itemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((InterfaceC732660Shp) this.c.getValue()).M6(c736840SoZ2.j).LJIIZILJ(c736840SoZ2);
                        return;
                    }
                    return;
                }
                TagPanelApi tagPanelApi = (TagPanelApi) this.b.getValue();
                if (tagPanelApi == null) {
                    return;
                }
                Pair pair = (Pair) ((EditStickerAdaptApi) this.d.getValue(this, f[0])).Ak().getValue();
                if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
                    str = "";
                }
                tagPanelApi.uh0(c736840SoZ2, str);
                return;
            }
            TagPanelApi tagPanelApi2 = (TagPanelApi) this.b.getValue();
            if (tagPanelApi2 == null) {
                return;
            }
            tagPanelApi2.eI0(c736840SoZ2);
        }
    }
}
