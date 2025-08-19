package X;

import Y.AObjectS156S0100000_18;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitorImage;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0U6E, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6E extends LogicComponent<C0U6G> implements C0U6G, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public InterfaceC741680SwN f;
    public final String g;
    public final C0U6E h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, i[0]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, i[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.f = ik().r5();
        IMExtKt.LJIIJ(ik().Yh(), this, new AObjectS156S0100000_18(this, 14));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0U6E.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0U6E.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0U6E.class, "templateBusinessApi", "getTemplateBusinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0U6E.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0U6E.class, "loadingApi", "getLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C0U6E(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC771440U7v.class);
        this.e = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC748010TFs.class);
        this.g = "TemplateAutoApplyComponent";
        this.h = this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0U6F] */
    public final void s0(CKGenericTemplateModel cKGenericTemplateModel) {
        String str;
        Float fValueOf;
        C0T5S c0t5s;
        GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
        if (CreationReviewerExtKt.G(getCreationData())) {
            C2268221DjV.LIZ().LJJJLZIJ();
            boolean zIsGenericTemplateReady = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate);
            ApplyEffectConfig applyEffectConfig = new ApplyEffectConfig("slide", getCreationData().getEditReportModel().getEnterMethod(), 0, false, 0L, 0, false, 192);
            C680150QfK c680150QfK = this.e;
            KProperty<?>[] kPropertyArr = i;
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = (EditEffectPanelPerfMonitor) c680150QfK.getValue(this, kPropertyArr[3]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC741680SwN interfaceC741680SwN = null;
            if (CreationReviewerExtKt.A(getCreationData())) {
                str = "pixel_mix_image_template";
            } else {
                str = null;
            }
            if (EnableEditSlideApplyPreviewFPSMonitorImage.LIZ() && (c0t5s = (C0T5S) ik().oP0().getValue()) != null) {
                fValueOf = Float.valueOf(c0t5s.LIZ);
            } else {
                fValueOf = null;
            }
            editEffectPanelPerfMonitor.LJIILLIIL(genericTemplate, jCurrentTimeMillis, applyEffectConfig, null, zIsGenericTemplateReady, str, C0U83.LJIIIIZZ(genericTemplate.getGenericTemplateModel()), fValueOf, null);
            InterfaceC771440U7v interfaceC771440U7v = (InterfaceC771440U7v) this.d.getValue(this, kPropertyArr[2]);
            InterfaceC741680SwN interfaceC741680SwN2 = this.f;
            if (interfaceC741680SwN2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workingPack");
            } else {
                interfaceC741680SwN = interfaceC741680SwN2;
            }
            interfaceC771440U7v.M11(interfaceC741680SwN, genericTemplate, new C0U7V() { // from class: X.0U6F
                @Override // X.C0U7V
                public final void LIZ(InterfaceC741680SwN interfaceC741680SwN3) {
                }

                @Override // X.C0U7V
                public final void onFail(Integer num, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }
            });
        }
    }
}
