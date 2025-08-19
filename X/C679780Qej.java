package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679780Qej extends LogicComponent<InterfaceC679790Qek> implements InterfaceC679790Qek, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditTextLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C679780Qej.class, "textStickerApi", "getTextStickerApi()Lcom/ss/android/ugc/aweme/sticker/TextStickerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C679780Qej.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C679780Qej(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC734140SkD.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC679790Qek
    public final void Bg(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.b.getValue(this, d[0]);
        if (interfaceC734140SkD != null) {
            interfaceC734140SkD.Bg(sticker);
        }
    }

    @Override // X.InterfaceC679790Qek
    public final void d8(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.b.getValue(this, d[0]);
        if (interfaceC734140SkD != null) {
            interfaceC734140SkD.d8(sticker);
        }
    }

    @Override // X.InterfaceC679790Qek
    public final TextStickerV2 jW(TextStickerModel model, Function1<? super C733290Siq, C733290Siq> config) {
        String uuid;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(config, "config");
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = d;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.b.getValue(this, kPropertyArr[0]);
        if (interfaceC734140SkD != null) {
            return interfaceC734140SkD.lG(model, uuid, config);
        }
        return null;
    }
}
