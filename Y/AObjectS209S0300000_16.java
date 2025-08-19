package Y;

import X.AbstractC2274651Dts;
import X.C08VT;
import X.C0R5G;
import X.C0R5P;
import X.C0R5T;
import X.C0R6A;
import X.C0R6C;
import X.C0R93;
import X.C0RQX;
import X.C1388880m8Z;
import X.C1496380ovx;
import X.C685260QnZ;
import X.C685320Qnf;
import X.C685330Qng;
import X.C685620Qo9;
import X.C687430Qr4;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C700060RRh;
import X.C705360Ret;
import X.C706280RgN;
import X.InterfaceC685340Qnh;
import X.InterfaceC687510QrC;
import X.InterfaceC688550Qss;
import X.InterfaceC697230RGk;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.sticker.presenter.handler.MicStickerAudioController;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.dynamic.commerce.core.EffectMessageController;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class AObjectS209S0300000_16 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
        }
    }

    public static final void onChanged$4(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        ((C0R93) aObjectS209S0300000_16.l0).LIZIZ(Long.valueOf(((Ref.LongRef) aObjectS209S0300000_16.l1).element), false);
        ((C0R5T) aObjectS209S0300000_16.l2).a.G3.LIZ(aObjectS209S0300000_16);
    }

    public static final void onChanged$7(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        ((AwemeStickerPanelUiComponent) aObjectS209S0300000_16.l0).H = ((InterfaceC687510QrC) aObjectS209S0300000_16.l1).F00();
        if (C0RQX.LJJJI(C700060RRh.LIZLLL((InterfaceC697230RGk) aObjectS209S0300000_16.l2))) {
            AwemeStickerPanelUiComponent awemeStickerPanelUiComponent = (AwemeStickerPanelUiComponent) aObjectS209S0300000_16.l0;
            if (awemeStickerPanelUiComponent.H) {
                MicStickerAudioController micStickerAudioController = awemeStickerPanelUiComponent.E;
                if (micStickerAudioController != null) {
                    micStickerAudioController.LIZLLL(C0R6C.LIZ);
                    return;
                }
                return;
            }
            MicStickerAudioController micStickerAudioController2 = awemeStickerPanelUiComponent.E;
            if (micStickerAudioController2 == null) {
                return;
            }
            micStickerAudioController2.LIZIZ(C0R6A.LIZ);
        }
    }

    public static final void onChanged$1(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C689040Qtf) aObjectS209S0300000_16.l0).LIZ(aObjectS209S0300000_16);
            ((ArrayList) ((PostAssembleIntentTask) aObjectS209S0300000_16.l1).h).remove((C689040Qtf) aObjectS209S0300000_16.l0);
            PostAssembleIntentTask postAssembleIntentTask = (PostAssembleIntentTask) aObjectS209S0300000_16.l1;
            Function1 function1 = (Function1) aObjectS209S0300000_16.l2;
            if (!(!((ArrayList) postAssembleIntentTask.h).isEmpty())) {
                function1.invoke(Boolean.FALSE);
                C0R93 c0r93 = postAssembleIntentTask.n;
                if (c0r93 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeCallback");
                    c0r93 = null;
                }
                c0r93.LIZIZ(postAssembleIntentTask.LJII(), false);
            }
        }
    }

    public static final void onChanged$2(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ArrayList) ((RecordControlCoreComponent) aObjectS209S0300000_16.l0).I).remove((C692300Qyv) aObjectS209S0300000_16.l1);
            RecordControlCoreComponent recordControlCoreComponent = (RecordControlCoreComponent) aObjectS209S0300000_16.l0;
            C0R5P c0r5p = (C0R5P) aObjectS209S0300000_16.l2;
            if (!(!((ArrayList) recordControlCoreComponent.I).isEmpty())) {
                recordControlCoreComponent.f12513J.LJFF(Boolean.FALSE);
                if (((HashMap) recordControlCoreComponent.Q).get(recordControlCoreComponent.R) != null) {
                    Object obj2 = ((HashMap) recordControlCoreComponent.Q).get(recordControlCoreComponent.R);
                    Intrinsics.checkNotNull(obj2);
                    ((C0R5G) obj2).LIZIZ(c0r5p);
                } else {
                    CukaieManifest.LJFF().i("RecordControl goNext nextActionMap curActionType is null");
                }
            }
            ((C692300Qyv) aObjectS209S0300000_16.l1).LIZ(aObjectS209S0300000_16);
        }
    }

    public static final void onChanged$3(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ArrayList) ((RecordControlCoreComponent) aObjectS209S0300000_16.l0).I).remove((C692300Qyv) aObjectS209S0300000_16.l1);
            RecordControlCoreComponent recordControlCoreComponent = (RecordControlCoreComponent) aObjectS209S0300000_16.l0;
            Function1 function1 = (Function1) aObjectS209S0300000_16.l2;
            if (!(!((ArrayList) recordControlCoreComponent.I).isEmpty())) {
                recordControlCoreComponent.f12513J.LJFF(Boolean.FALSE);
                function1.invoke(((HashMap) recordControlCoreComponent.Q).get(recordControlCoreComponent.R));
            }
            ((C692300Qyv) aObjectS209S0300000_16.l1).LIZ(aObjectS209S0300000_16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$6(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        PanelInfoModel panelInfoModel;
        String categoryKey;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        ((RecordStickerLogicComponent) aObjectS209S0300000_16.l0).M.LJIILLIIL().setReceivePanelInfoTime2(Long.valueOf(System.currentTimeMillis()));
        if (liveDataWrapper != null && (panelInfoModel = (PanelInfoModel) liveDataWrapper.LIZ) != null) {
            IStickerSource iStickerSource = (IStickerSource) aObjectS209S0300000_16.l1;
            RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aObjectS209S0300000_16.l0;
            IStickerRepository iStickerRepository = (IStickerRepository) aObjectS209S0300000_16.l2;
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel != null && (categoryKey = categoryEffectModel.getCategoryKey()) != null && categoryKey.length() != 0 && categoryEffectModel != null) {
                iStickerSource.LJIJ(true, true, null, false, null, false).removeObserver(aObjectS209S0300000_16);
                recordStickerLogicComponent.E0(iStickerRepository, iStickerSource, categoryEffectModel.getCategoryKey());
            }
        }
    }

    public static final void onChanged$9(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        Ref.LongRef longRef = (Ref.LongRef) aObjectS209S0300000_16.l0;
        if (jLongValue - longRef.element >= 40) {
            Intrinsics.checkNotNull(l);
            longRef.element = l.longValue();
            C1388880m8Z.LJ(((DynamicVideoRecordActivity) aObjectS209S0300000_16.l1).o, 2, l.longValue() / 1000.0f, null, null);
        }
        long j = 1000;
        long jLongValue2 = l.longValue() / j;
        Ref.LongRef longRef2 = (Ref.LongRef) aObjectS209S0300000_16.l2;
        if (jLongValue2 != longRef2.element) {
            longRef2.element = l.longValue() / j;
            C706280RgN c706280RgN = ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l1).o;
            int iLongValue = (int) (l.longValue() / j);
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            C1388880m8Z.LJIIIIZZ(c706280RgN, "updateRecordTime", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recordTime", Integer.valueOf(iLongValue))));
        }
    }

    public static final void onChanged$0(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        C685620Qo9 c685620Qo9 = (C685620Qo9) obj;
        C685320Qnf.LIZ.LIZ = c685620Qo9.LIZ;
        C685330Qng c685330Qng = (C685330Qng) ((C685260QnZ) aObjectS209S0300000_16.l0).LJIIL.getValue();
        c685330Qng.c = R.drawable.__res_0x7f083290;
        ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS209S0300000_16.l1).LJII(null, InterfaceC685340Qnh.class)).ue(c685330Qng);
        final C685330Qng c685330Qng2 = (C685330Qng) ((C685260QnZ) aObjectS209S0300000_16.l0).LIZLLL.getValue();
        c685330Qng2.h = c685620Qo9.LIZIZ;
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aObjectS209S0300000_16.l2;
        final ObjectContainer objectContainer = (ObjectContainer) aObjectS209S0300000_16.l1;
        SceneExtensionsKt.LIZJ(abstractC2274651Dts, new Runnable() { // from class: X.0Qnj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((InterfaceC685340Qnh) objectContainer.LJII(null, InterfaceC685340Qnh.class)).ue(c685330Qng2);
            }
        });
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ((List) new ALambdaS489S0200000_16(arrayList, (List<C685330Qng>) arrayList2, (List<C685330Qng>) 65).invoke(Boolean.valueOf(!r5.LIZ))).add(((C685260QnZ) aObjectS209S0300000_16.l0).LJIIL.getValue());
        ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS209S0300000_16.l1).LJII(null, InterfaceC685340Qnh.class)).Jd1(arrayList);
        ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS209S0300000_16.l1).LJII(null, InterfaceC685340Qnh.class)).CV(arrayList2);
        ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS209S0300000_16.l1).LJII(null, InterfaceC685340Qnh.class)).id(6);
    }

    public static final void onChanged$10(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        InterfaceC688550Qss interfaceC688550QssF0;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ != null) {
                if (bool.booleanValue()) {
                    if (Intrinsics.areEqual(((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.getTag(), "RecordLiveScene")) {
                        if (!((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.LLJJIJIIJIL()) {
                            InterfaceC688550Qss interfaceC688550QssF02 = ((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).F0();
                            if (interfaceC688550QssF02 != null) {
                                interfaceC688550QssF02.oF0(true, false);
                            }
                        } else {
                            InterfaceC688550Qss interfaceC688550QssF03 = ((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).F0();
                            if (interfaceC688550QssF03 != null) {
                                interfaceC688550QssF03.dm0();
                            }
                        }
                        if (((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).Qg() && ((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).c5()) {
                            ((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).LLLLILI(-1);
                        }
                    }
                    ((AbstractC2274651Dts) aObjectS209S0300000_16.l2).show(((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ);
                    ((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.show();
                    return;
                }
                if (Intrinsics.areEqual(((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.getTag(), "RecordLiveScene") && !((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.LLJJIJIIJIL() && (interfaceC688550QssF0 = ((StoryBaseRecordBottomTabComponent) aObjectS209S0300000_16.l1).F0()) != null) {
                    interfaceC688550QssF0.oF0(false, true);
                }
                ((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ.hide();
                ((AbstractC2274651Dts) aObjectS209S0300000_16.l2).hide(((C687430Qr4) aObjectS209S0300000_16.l0).LIZIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$5(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        PanelInfoModel panelInfoModel;
        String key;
        String categoryKey;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "finish_request", null, 4, null);
        ((RecordStickerLogicComponent) aObjectS209S0300000_16.l0).M.LJIILLIIL().setReceivePanelInfoTime2(Long.valueOf(System.currentTimeMillis()));
        if (liveDataWrapper != null && (panelInfoModel = (PanelInfoModel) liveDataWrapper.LIZ) != null) {
            IStickerSource iStickerSource = (IStickerSource) aObjectS209S0300000_16.l1;
            RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aObjectS209S0300000_16.l0;
            IStickerRepository iStickerRepository = (IStickerRepository) aObjectS209S0300000_16.l2;
            if (CategoryEffectFetchByPageExperiment.panelInfoRequestMerge()) {
                CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
                if (categoryEffectModel != null && (categoryKey = categoryEffectModel.getCategoryKey()) != null && categoryKey.length() != 0 && categoryEffectModel != null) {
                    iStickerSource.LJIJ(true, true, null, false, null, false).removeObserver(aObjectS209S0300000_16);
                    recordStickerLogicComponent.E0(iStickerRepository, iStickerSource, categoryEffectModel.getCategoryKey());
                    return;
                }
                return;
            }
            if (iStickerSource.LJFF().isEmpty() || (key = ((EffectCategoryModel) CollectionsKt___CollectionsKt.first((List) iStickerSource.LJFF())).getKey()) == null || key.length() == 0) {
                return;
            }
            iStickerSource.LJIJ(true, true, null, false, null, false).removeObserver(aObjectS209S0300000_16);
            recordStickerLogicComponent.E0(iStickerRepository, iStickerSource, ((EffectCategoryModel) CollectionsKt___CollectionsKt.first((List) iStickerSource.LJFF())).getKey());
        }
    }

    public static final void onChanged$8(AObjectS209S0300000_16 aObjectS209S0300000_16, Object obj) {
        DynamicVideoRecordActivity dynamicVideoRecordActivity = (DynamicVideoRecordActivity) aObjectS209S0300000_16.l0;
        dynamicVideoRecordActivity.p.f = null;
        ((C705360Ret) dynamicVideoRecordActivity.w4().Ep()).LJII();
        String path = ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).w4().vD0().j.a.uf().getAbsolutePath();
        C1388880m8Z.LJ(((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).o, 3, ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).w4().vD0().i / 1000.0f, 0, path);
        DynamicVideoRecordActivity dynamicVideoRecordActivity2 = (DynamicVideoRecordActivity) aObjectS209S0300000_16.l0;
        dynamicVideoRecordActivity2.p.j = path;
        ((Ref.LongRef) aObjectS209S0300000_16.l1).element = 0L;
        ((Ref.LongRef) aObjectS209S0300000_16.l2).element = 0L;
        if (dynamicVideoRecordActivity2.E4() && ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && ((EffectMessageController) ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).v.getValue()).LJI >= 0) {
            ((DynamicVideoRecordActivity) aObjectS209S0300000_16.l0).w4().Kf1(C1496380ovx.LIZ("bpea-camera_tools_commerce_stop_record_release"), true, false);
            DynamicVideoRecordActivity dynamicVideoRecordActivity3 = (DynamicVideoRecordActivity) aObjectS209S0300000_16.l0;
            C706280RgN c706280RgN = dynamicVideoRecordActivity3.o;
            int i = ((EffectMessageController) dynamicVideoRecordActivity3.v.getValue()).LJI;
            Intrinsics.checkNotNull(path);
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:///");
            sb.append(path);
            C1388880m8Z.LJIIIIZZ(c706280RgN, "updatePreviewUI", MapsKt__MapsKt.mapOf(TuplesKt.to("videoUrl", StringBuilderCache.release(sb)), TuplesKt.to("gameScore", Integer.valueOf(i))));
        }
    }

    public AObjectS209S0300000_16(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj2;
        this.l2 = obj;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS209S0300000_16(com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity r2, kotlin.jvm.internal.Ref.LongRef r3, kotlin.jvm.internal.Ref.LongRef r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            int r5 = 8 - r5
            if (r5 == 0) goto L11
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            r0.l2 = r4
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            r0.l2 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS209S0300000_16.<init>(com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity, kotlin.jvm.internal.Ref$LongRef, kotlin.jvm.internal.Ref$LongRef, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS209S0300000_16(C689040Qtf c689040Qtf, C689040Qtf<Boolean> c689040Qtf2, PostAssembleIntentTask postAssembleIntentTask, Function1<? super Boolean, Unit> function1, FragmentActivity fragmentActivity, Intent intent) {
        this.$t = intent;
        this.l0 = c689040Qtf;
        this.l1 = c689040Qtf2;
        this.l2 = postAssembleIntentTask;
    }
}
