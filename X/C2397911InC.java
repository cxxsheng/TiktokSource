package X;

import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AITemplateLeftBackWindowText;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplateSupportAsyncSaveDraft;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1InC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397911InC implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final InterfaceC756950Tfu e;
    public final InterfaceC730710Seg f;
    public final C0SG4 g;
    public final C680150QfK h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC417940GKf LIZIZ() {
        return (InterfaceC417940GKf) this.d.getValue(this, i[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2397911InC.class, "aigcTemplateAsyncApi", "getAigcTemplateAsyncApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/async/AigcTemplateAsyncApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C2397911InC.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C2397911InC.class, "aiLivePhotoApi", "getAiLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C2397911InC.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        String taskId;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C680150QfK c680150QfK = this.h;
        KProperty<?>[] kPropertyArr = i;
        if (!C425650Gfo.LIZ((CreationData) c680150QfK.getValue(this, kPropertyArr[3]))) {
            ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false ToolAigcTemplateSupportAsyncForSafe");
        } else if (!((Boolean) ToolAigcTemplateSupportAsyncSaveDraft.LIZ.getValue()).booleanValue()) {
            ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false ToolAigcTemplateSupportAsyncSaveDraft");
        } else {
            InterfaceC417940GKf interfaceC417940GKfLIZIZ = LIZIZ();
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayJd1 = null;
            if (interfaceC417940GKfLIZIZ != null) {
                unifyAIGCLoadingSceneDisplayJd1 = interfaceC417940GKfLIZIZ.jd1();
            }
            if (unifyAIGCLoadingSceneDisplayJd1 != UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
                ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false 1");
            } else {
                InterfaceC417940GKf interfaceC417940GKfLIZIZ2 = LIZIZ();
                if (interfaceC417940GKfLIZIZ2 != null && (taskId = interfaceC417940GKfLIZIZ2.getTaskId()) != null && taskId.length() != 0) {
                    InterfaceC417940GKf interfaceC417940GKfLIZIZ3 = LIZIZ();
                    if (interfaceC417940GKfLIZIZ3 != null && interfaceC417940GKfLIZIZ3.Iz()) {
                        ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false 3");
                    } else {
                        InterfaceC428450GkK interfaceC428450GkK = (InterfaceC428450GkK) this.c.getValue(this, kPropertyArr[0]);
                        if (interfaceC428450GkK != null && interfaceC428450GkK.Oc()) {
                            ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = true");
                            boolean zFromDraft = ((BaseShortVideoContext) this.h.getValue(this, kPropertyArr[3])).fromDraft();
                            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f08259a);
                            if (zFromDraft) {
                                if (!InfiniExitPageExtKt.LIZ(this.e, this.f, this.g, false, null, 24) && !InfiniExitPageExtKt.LIZIZ((CreationData) this.h.getValue(this, kPropertyArr[3]))) {
                                    return ExitActionDescriptorExtKt.LJ("AsyncTemplateActionDescriptorProducer", "FromDraftDirectExit", new ALambdaS884S0100000_53(this, 82));
                                }
                                return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AsyncTemplateActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS937S0100000_53(this, 125), 8), new C0S0Y("保存修改", numValueOf, false, null, new ALambdaS937S0100000_53(this, 126), 12)})), 4);
                            }
                            return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "AsyncTemplateActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y(AITemplateLeftBackWindowText.LIZJ, Integer.valueOf(R.drawable.__res_0x7f08258f), true, null, new ALambdaS937S0100000_53(this, 123), 8), new C0S0Y(AITemplateLeftBackWindowText.LIZLLL, numValueOf, false, null, new ALambdaS937S0100000_53(this, 124), 12)})), 4);
                        }
                        ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false 4");
                    }
                } else {
                    ToolsUtilKt.LJI("AsyncTemplateActionDescriptorProducer needIntercept = false 2");
                }
            }
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, null, null, null, 14);
    }

    public C2397911InC(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC428450GkK.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC425450GfU.class);
        this.e = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.f = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        this.g = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
