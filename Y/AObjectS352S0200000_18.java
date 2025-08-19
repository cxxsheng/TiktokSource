package Y;

import X.AbstractC761690TnY;
import X.C08VT;
import X.C0R8K;
import X.C0SM6;
import X.C0SPM;
import X.C0T6C;
import X.C0UAC;
import X.C0UCH;
import X.C1881640yxL;
import X.C1G59;
import X.C429210GlY;
import X.C679090Qdc;
import X.C680160QfL;
import X.C700320RSh;
import X.C700330RSi;
import X.C754810TcS;
import X.C761740Tnd;
import X.C767900TxZ;
import X.C769260Tzl;
import X.C769280Tzn;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfComponent;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfMonitorConst;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipAutoUseLastScrollEffect;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class AObjectS352S0200000_18 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
        }
    }

    public static final void onChanged$6(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        GenericTemplateCoreComponent.N0((GenericTemplateCoreComponent) aObjectS352S0200000_18.l0, (InfiniMusicPanelComponentApi) aObjectS352S0200000_18.l1, (AVMusic) obj);
    }

    public static final void onChanged$11(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((C767900TxZ) aObjectS352S0200000_18.l0).LJIIJJI(((C0SM6) aObjectS352S0200000_18.l1).q6());
        }
    }

    public static final void onChanged$2(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        CommonUiState commonUiState = (CommonUiState) obj;
        EditSlideScene editSlideSceneT0 = ((InfiniSlideUIComponent) aObjectS352S0200000_18.l0).t0();
        Intrinsics.checkNotNull(commonUiState);
        editSlideSceneT0.LLJJIJIIJIL(commonUiState, new ALambdaS543S0200000_18((C0UAC) aObjectS352S0200000_18.l1, commonUiState, 59));
    }

    public static final void onChanged$0(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Long l = (Long) obj;
        InfiniTimeStampData timeStamp = ((C0T6C) aObjectS352S0200000_18.l0).d.getTimeStamp();
        Intrinsics.checkNotNull(l);
        timeStamp.recordNLEFirstFrame(l.longValue());
        ((PublishSubject) aObjectS352S0200000_18.l1).onNext(Unit.INSTANCE);
        ((PublishSubject) aObjectS352S0200000_18.l1).onComplete();
    }

    public static final void onChanged$10(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Long l = (Long) obj;
        InfiniTimeStampData timeStamp = ((InfiniPerfComponent) aObjectS352S0200000_18.l0).e.getTimeStamp();
        Intrinsics.checkNotNull(l);
        timeStamp.recordNLETopNFrame(l.longValue());
        ((PublishSubject) aObjectS352S0200000_18.l1).onNext(Unit.INSTANCE);
        ((PublishSubject) aObjectS352S0200000_18.l1).onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$7(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Object first;
        C429210GlY c429210GlY = (C429210GlY) obj;
        Pair pair = (Pair) ((InfiniWindowsPreviewApi) aObjectS352S0200000_18.l0).Nm().getValue();
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (first == InfiniWindowsPreviewApi.LoopMode.SINGLE) {
            if (c429210GlY.LIZ.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) aObjectS352S0200000_18.l1;
                if (infiniProgressBarApi != null) {
                    infiniProgressBarApi.SI(C769260Tzl.LIZ);
                    return;
                }
                return;
            }
            InfiniProgressBarApi infiniProgressBarApi2 = (InfiniProgressBarApi) aObjectS352S0200000_18.l1;
            if (infiniProgressBarApi2 == null) {
                return;
            }
            infiniProgressBarApi2.SI(C769280Tzn.LIZ);
        }
    }

    public static final void onChanged$1(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        View view;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() && !((Ref.BooleanRef) aObjectS352S0200000_18.l0).element && (view = ((InfiniSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).b1) != null) {
            C679090Qdc.LIZIZ(view);
        }
        if (!bool.booleanValue() && ((Ref.BooleanRef) aObjectS352S0200000_18.l0).element && !((InfiniSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).LJIILJJIL()) {
            ((InfiniSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).R2();
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS352S0200000_18.l0;
        Intrinsics.checkNotNull(bool);
        booleanRef.element = bool.booleanValue();
    }

    public static final void onChanged$12(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        View view;
        View view2;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() && !((Ref.BooleanRef) aObjectS352S0200000_18.l0).element && (view2 = ((EditPageSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).c) != null) {
            view2.setVisibility(8);
        }
        if (!bool.booleanValue() && ((Ref.BooleanRef) aObjectS352S0200000_18.l0).element && !((EditPageSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).LJIILJJIL() && (view = ((EditPageSlideSlipBottomStickerComponent) aObjectS352S0200000_18.l1).c) != null) {
            view.setVisibility(0);
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS352S0200000_18.l0;
        Intrinsics.checkNotNull(bool);
        booleanRef.element = bool.booleanValue();
    }

    public static final void onChanged$4(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() && !((Ref.BooleanRef) aObjectS352S0200000_18.l0).element) {
            ((InfiniSlideEntranceComponent) aObjectS352S0200000_18.l1).hide();
        }
        if (!bool.booleanValue() && ((Ref.BooleanRef) aObjectS352S0200000_18.l0).element && !((InfiniSlideEntranceComponent) aObjectS352S0200000_18.l1).z0().LJIILJJIL()) {
            ((InfiniSlideEntranceComponent) aObjectS352S0200000_18.l1).R2();
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS352S0200000_18.l0;
        Intrinsics.checkNotNull(bool);
        booleanRef.element = bool.booleanValue();
    }

    public static final void onChanged$5(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            if (bool.booleanValue()) {
                ((GenericTemplateEntranceComponent) aObjectS352S0200000_18.l0).setState(new ALambdaS902S0100000_18(bool, 623));
            }
            ((GenericTemplateEntranceComponent) aObjectS352S0200000_18.l0).setState(new ALambdaS902S0100000_18((C0UCH) aObjectS352S0200000_18.l1, 624));
            ((GenericTemplateEntranceComponent) aObjectS352S0200000_18.l0).setState(new ALambdaS902S0100000_18(bool, 625));
            return;
        }
        GenericTemplateEntranceComponent genericTemplateEntranceComponent = (GenericTemplateEntranceComponent) aObjectS352S0200000_18.l0;
        genericTemplateEntranceComponent.setState(new ALambdaS491S0200000_18(bool, genericTemplateEntranceComponent, 220));
    }

    public static final void onChanged$3(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        C0R8K c0r8k = (C0R8K) obj;
        if (c0r8k instanceof C700320RSh) {
            if (!((InfiniSlideUIComponent) aObjectS352S0200000_18.l0).LJIILJJIL()) {
                if (EditSlideSlipAutoUseLastScrollEffect.LIZ() && ((C0UAC) aObjectS352S0200000_18.l1).wB0().LIZLLL.getSecond().intValue() > 0) {
                    BaseSlideScene.LLLJIL(((InfiniSlideUIComponent) aObjectS352S0200000_18.l0).t0(), ((C0UAC) aObjectS352S0200000_18.l1).wB0().LIZLLL.getSecond().intValue());
                } else {
                    ((InfiniSlideUIComponent) aObjectS352S0200000_18.l0).t0().onlyScrollToHotFirst();
                }
            }
            ((InfiniSlideUIComponent) aObjectS352S0200000_18.l0).t0().setCurrentChooseEffect(null);
            ((C0UAC) aObjectS352S0200000_18.l1).wB0().LJFF(null, ((C700320RSh) c0r8k).LIZIZ);
        }
        if (c0r8k instanceof C700330RSi) {
            C700330RSi c700330RSi = (C700330RSi) c0r8k;
            ((C0UAC) aObjectS352S0200000_18.l1).wB0().LJFF(c700330RSi.LIZ, c700330RSi.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$8(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Object first;
        Object first2;
        C0SPM c0spm = (C0SPM) obj;
        if (!Intrinsics.areEqual(c0spm.LIZJ, "UNIFY_EDITOR_FOCUS") && !Intrinsics.areEqual(c0spm.LIZJ, "SingleFingerFocus")) {
            if (c0spm.LIZ) {
                ((C1881640yxL) aObjectS352S0200000_18.l0).LJJIJIIJI();
                return;
            }
            Object first3 = null;
            if (((C1881640yxL) aObjectS352S0200000_18.l0).LJIJJLI()) {
                Pair pair = (Pair) ((InfiniWindowsPreviewApi) aObjectS352S0200000_18.l1).Nm().getValue();
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                InfiniWindowsPreviewApi.LoopMode loopMode = InfiniWindowsPreviewApi.LoopMode.BEATS;
                if (first != loopMode) {
                    Pair pair2 = (Pair) ((InfiniWindowsPreviewApi) aObjectS352S0200000_18.l1).Nm().getValue();
                    if (pair2 != null) {
                        first2 = pair2.getFirst();
                    } else {
                        first2 = null;
                    }
                    if (first2 != InfiniWindowsPreviewApi.LoopMode.SINGLE) {
                        ((InfiniWindowsPreviewApi) aObjectS352S0200000_18.l1).Mc0(loopMode, "pack_focus_change");
                    }
                }
            }
            Pair pair3 = (Pair) ((InfiniWindowsPreviewApi) aObjectS352S0200000_18.l1).Nm().getValue();
            if (pair3 != null) {
                first3 = pair3.getFirst();
            }
            if (first3 != InfiniWindowsPreviewApi.LoopMode.BEATS) {
                return;
            }
            ((C1881640yxL) aObjectS352S0200000_18.l0).LJJIJ();
            return;
        }
        if (!Intrinsics.areEqual(c0spm.LIZJ, "UNIFY_EDITOR_FOCUS")) {
            return;
        }
        if (c0spm.LIZ) {
            C1881640yxL c1881640yxL = (C1881640yxL) aObjectS352S0200000_18.l0;
            c1881640yxL.getClass();
            C1G59.LIZJ(ToolsLogBusiness.InfiniFramework.LIZIZ, "SoftMusicBeat-pauseProgressAnim");
            c1881640yxL.LJIIZILJ().pause();
            return;
        }
        C1881640yxL c1881640yxL2 = (C1881640yxL) aObjectS352S0200000_18.l0;
        c1881640yxL2.getClass();
        C1G59.LIZJ(ToolsLogBusiness.InfiniFramework.LIZIZ, "SoftMusicBeat-resumeProgressAnim");
        if (!c1881640yxL2.LJIJJLI()) {
            return;
        }
        c1881640yxL2.LJJIIZI(true);
    }

    public static final void onChanged$9(AObjectS352S0200000_18 aObjectS352S0200000_18, Object obj) {
        Long l = (Long) obj;
        InfiniPerfComponent infiniPerfComponent = (InfiniPerfComponent) aObjectS352S0200000_18.l0;
        C680160QfL c680160QfL = infiniPerfComponent.d;
        KProperty<?>[] kPropertyArr = InfiniPerfComponent.n;
        ProgressPerformanceMonitor progressPerformanceMonitor = (ProgressPerformanceMonitor) c680160QfL.getValue(infiniPerfComponent, kPropertyArr[1]);
        if (progressPerformanceMonitor != null) {
            C761740Tnd.LIZ(progressPerformanceMonitor, C754810TcS.LIZLLL);
        }
        InfiniPerfComponent infiniPerfComponent2 = (InfiniPerfComponent) aObjectS352S0200000_18.l0;
        ProgressPerformanceMonitor progressPerformanceMonitor2 = (ProgressPerformanceMonitor) infiniPerfComponent2.d.getValue(infiniPerfComponent2, kPropertyArr[1]);
        if (progressPerformanceMonitor2 != null) {
            C761740Tnd.LIZ(progressPerformanceMonitor2, new AbstractC761690TnY() { // from class: X.0TcR
            });
        }
        InfiniTimeStampData timeStamp = ((InfiniPerfComponent) aObjectS352S0200000_18.l0).e.getTimeStamp();
        Intrinsics.checkNotNull(l);
        timeStamp.recordNLEFirstFrame(l.longValue());
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLE render first frame , cost ");
        sb.append(((InfiniPerfComponent) aObjectS352S0200000_18.l0).e.getTimeStamp().getNLERenderTimeCost());
        sb.append("ms");
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        AVPerformance.a.end(new InfiniPerfMonitorConst(((InfiniPerfComponent) aObjectS352S0200000_18.l0).c), "NLE_firstFrame");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", new ALambdaS900S0100000_16(l, 1108));
        ((PublishSubject) aObjectS352S0200000_18.l1).onNext(l);
        ((PublishSubject) aObjectS352S0200000_18.l1).onComplete();
    }

    public AObjectS352S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
