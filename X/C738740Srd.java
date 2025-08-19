package X;

import Y.AObjectS287S0100000_17;
import android.os.SystemClock;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Srd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738740Srd extends LogicComponent<C0T0K> implements C0T0K, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextStickerEditPanelComponent";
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C738740Srd.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C738740Srd.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C738740Srd.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C738740Srd.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C738740Srd.class, "stickerContentApi", "getStickerContentApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextStickerContentApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0T0K
    public final void LJLLJ() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = g;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) c680160QfL.getValue(this, kPropertyArr[1]);
        if (baseShortVideoContext != null && baseShortVideoContext.fromDraft()) {
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, kPropertyArr[0]);
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.hc1();
        }
        InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.b.getValue(this, kPropertyArr[0]);
        if (interfaceC730710Seg2 == null || (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) == null || (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) == null) {
            return;
        }
        textStickerEditApi.cw0(null, new C737920SqJ(SystemClock.elapsedRealtime(), C735150Slq.LIZIZ), null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        CreationData creationData;
        C692300Qyv c692300QyvHS;
        super.onCreate();
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = g;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) c680160QfL.getValue(this, kPropertyArr[1]);
        if ((baseShortVideoContext != null && baseShortVideoContext.fromDraft()) || (creationData = (CreationData) this.c.getValue(this, kPropertyArr[1])) == null || !CreationReviewerExtKt.LLIZ(creationData)) {
            return;
        }
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSocialTextStickerEditPanelComponent, previewApi = ");
        sb.append(this.d.getValue(this, kPropertyArr[2]));
        sb.append(", editStickerAdaptApi = ");
        sb.append(this.e.getValue(this, kPropertyArr[3]));
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[2]);
        if (infiniWindowsPreviewApi == null || (c692300QyvHS = infiniWindowsPreviewApi.HS()) == null) {
            return;
        }
        c692300QyvHS.observe(this, new AObjectS287S0100000_17(this, 41));
    }

    public C738740Srd(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC738750Sre.class);
    }
}
