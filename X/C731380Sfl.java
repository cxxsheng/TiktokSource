package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731380Sfl extends LogicComponent<InterfaceC718580S0n> implements InterfaceC718580S0n, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C731380Sfl.class, "pixelTemplateResourceSlotApi", "getPixelTemplateResourceSlotApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/pixeltemplate/PixelTemplateResourceSlotApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C731380Sfl.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C731380Sfl(FragmentActivity context, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC731370Sfk.class);
        C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.c = "PixelTemplateResourceSlotRestoreComponent";
    }

    @Override // X.InterfaceC718580S0n
    public final void R50(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = d;
        InterfaceC731370Sfk interfaceC731370Sfk = (InterfaceC731370Sfk) c680150QfK.getValue(this, kPropertyArr[0]);
        String uuid = model.uuid;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        if (interfaceC731370Sfk.n01(uuid, packUuid)) {
            InterfaceC731370Sfk interfaceC731370Sfk2 = (InterfaceC731370Sfk) this.b.getValue(this, kPropertyArr[0]);
            String uuid2 = model.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
            interfaceC731370Sfk2.of0(model, uuid2, packUuid);
            return;
        }
        ((InterfaceC731370Sfk) this.b.getValue(this, kPropertyArr[0])).Qb1(model, packUuid);
    }
}
