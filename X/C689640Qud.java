package X;

import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.setting.ReactDuetControlUtil;
import com.ss.android.ugc.aweme.shortvideo.RecordingOperationPanel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.PlanCLifeCycle;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.teen.TeenRecordActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.toolbar.refactory.ToolbarMoreScene;
import kotlin.jvm.internal.ALambdaS30S0200100_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689640Qud extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final Bundle b;
    public final C680150QfK c;
    public InterfaceC689680Quh d;
    public PlanCLifeCycle e;
    public View f;
    public Space g;
    public final C692300Qyv<Boolean> h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LLJJIJIIJIL() {
        if (SupportRecordComponentsLoadOnDemand.LIZ()) {
            SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0Que
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVPerformance.a.step("av_video_record_init", "RecordPageUIScene#doAttachAction");
                    this.a.h.LJFF(Boolean.TRUE);
                }
            });
        }
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, i[0]);
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        InterfaceC689680Quh interfaceC689680Quh = this.d;
        if (interfaceC689680Quh != null) {
            interfaceC689680Quh.LIZ();
        }
        this.e = PlanCLifeCycle.PostActivityCreated;
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostResume() {
        super.onPostResume();
        InterfaceC689680Quh interfaceC689680Quh = this.d;
        if (interfaceC689680Quh != null) {
            interfaceC689680Quh.onPostResume();
        }
        this.e = PlanCLifeCycle.PostResumed;
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostStart() {
        super.onPostStart();
        InterfaceC689680Quh interfaceC689680Quh = this.d;
        if (interfaceC689680Quh != null) {
            interfaceC689680Quh.onPostStart();
        }
        this.e = PlanCLifeCycle.PostStarted;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C689640Qud.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        InterfaceC689670Qug interfaceC689670QugLIZIZ;
        IRecordingOperationPanel iRecordingOperationPanel;
        RecordingOperationPanel recordingOperationPanel;
        InterfaceC687510QrC interfaceC687510QrC;
        C692300Qyv c692300QyvD11;
        InterfaceC689590QuY interfaceC689590QuY;
        C694510R5y c694510R5yR0;
        ObjectContainer objectContainerLJIIIIZZ;
        InterfaceC688550Qss interfaceC688550Qss;
        Space space;
        super.onActivityCreated(bundle);
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "PlanCUIRoot#buildUIComponentsStart");
        }
        C1G59.LIZJ(C530450KkS.LIZIZ, "ZAG-D PlanCUIRootComponent-buildUIComponents: ");
        this.f = findViewById(R.id.root_view);
        this.g = (Space) findViewById(R.id.yq7);
        if (StudioCreateCameraSpecificationsRecord.LIZ() && (space = this.g) != null) {
            C421580GYf.LIZ(space, C706770RhA.LJIILIIL(requireSceneContext()));
            space.setVisibility(0);
        }
        RecordTaskManager.LIZIZ(new ITask() { // from class: X.0Quk
            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final boolean directlyRun() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
            public final void run() {
                ReactDuetControlUtil.getDefaultReactDuetSetting();
            }
        });
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.LLJJIJIL(this, new InterfaceC682800Qjb() { // from class: X.0Quf
                @Override // X.InterfaceC682800Qjb
                public final void LJZL(Scene scene, Scene to, boolean z) {
                    Intrinsics.checkNotNullParameter(to, "to");
                    if (z) {
                        if (to instanceof ToolbarMoreScene) {
                            C685110QnK.LIZ = true;
                            View viewFindViewById = this.a.findViewById(R.id.vo4);
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                            }
                            View view = this.a.f;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            C685110QnK.LIZ = false;
                            return;
                        }
                        return;
                    }
                    if (!(scene instanceof ToolbarMoreScene)) {
                        return;
                    }
                    C685110QnK.LIZ = true;
                    View view2 = this.a.f;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    View viewFindViewById2 = this.a.findViewById(R.id.vo4);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    C685110QnK.LIZ = false;
                }
            });
        }
        if (C692320Qyx.LIZ() && (getActivity() instanceof TeenRecordActivity)) {
            Object service = ServiceManager.get().getService(InterfaceC689700Quj.class);
            Intrinsics.checkNotNull(service);
            ((InterfaceC689700Quj) service).LIZ(getShortVideoContext(), this);
        } else {
            if (C0RE4.LIZIZ(getShortVideoContext())) {
                interfaceC689670QugLIZIZ = ((InterfaceC689690Qui) ServiceManager.get().getService(InterfaceC689690Qui.class)).LIZJ();
            } else {
                interfaceC689670QugLIZIZ = ((InterfaceC689690Qui) ServiceManager.get().getService(InterfaceC689690Qui.class)).LIZIZ();
            }
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            C690300Qvh.LIZIZ(this, new ALambdaS900S0100000_16(interfaceC689670QugLIZIZ, 670));
            C2274291DtI.LIZIZ(this, false, new ALambdaS489S0200000_16(interfaceC689670QugLIZIZ, this, 235), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS94S0400000_16(interfaceC689670QugLIZIZ, this, longRef, longRef2, 36));
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS30S0200100_16(longRef2, longRef, System.currentTimeMillis(), 0));
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            C2317371Fga.LJIIZILJ.supportLive();
        }
        Activity activityRequireActivity = requireActivity();
        if ((activityRequireActivity instanceof AbstractActivityC706820RhF) && activityRequireActivity != null) {
            ((AbstractActivityC706820RhF) activityRequireActivity).yc0();
        }
        Activity activityRequireActivity2 = requireActivity();
        if ((!(activityRequireActivity2 instanceof AbstractActivityC706820RhF)) && activityRequireActivity2 != null && (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this)) != null && (interfaceC688550Qss = (InterfaceC688550Qss) objectContainerLJIIIIZZ.LJIILIIL(null, InterfaceC688550Qss.class)) != null) {
            interfaceC688550Qss.yc0();
        }
        if (!C692320Qyx.LIZ()) {
            ObjectContainer objectContainerLJIIIIZZ2 = AlsDSLKt.LJIIIIZZ(this);
            if (objectContainerLJIIIIZZ2 != null) {
                iRecordingOperationPanel = (IRecordingOperationPanel) objectContainerLJIIIIZZ2.LJIILIIL(null, IRecordingOperationPanel.class);
            } else {
                iRecordingOperationPanel = null;
            }
            if ((iRecordingOperationPanel instanceof RecordingOperationPanel) && (recordingOperationPanel = (RecordingOperationPanel) iRecordingOperationPanel) != null) {
                ObjectContainer objectContainerLJIIIIZZ3 = AlsDSLKt.LJIIIIZZ(this);
                recordingOperationPanel.LJIIIIZZ = objectContainerLJIIIIZZ3;
                if (objectContainerLJIIIIZZ3 != null && (interfaceC689590QuY = (InterfaceC689590QuY) objectContainerLJIIIIZZ3.LJIILIIL(null, InterfaceC689590QuY.class)) != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                    c694510R5yR0.observe(recordingOperationPanel.LIZIZ, new AObjectS286S0100000_16(recordingOperationPanel, 204));
                }
                ObjectContainer objectContainer = recordingOperationPanel.LJIIIIZZ;
                if (objectContainer != null && (interfaceC687510QrC = (InterfaceC687510QrC) objectContainer.LJIILIIL(null, InterfaceC687510QrC.class)) != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
                    c692300QyvD11.observe(recordingOperationPanel.LIZIZ, new AObjectS286S0100000_16(recordingOperationPanel, 205));
                }
            }
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "PlanCUIRoot#buildUIComponentsEnd");
        }
    }

    public C689640Qud(ObjectContainer diContainer, Bundle bundle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = bundle;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = PlanCLifeCycle.None;
        this.h = new C692300Qyv<>(Boolean.FALSE);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(true, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C687690QrU.LIZIZ(R.layout.__res_0x7f0d12be, activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12be, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
