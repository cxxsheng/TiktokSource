package Y;

import X.C08VT;
import X.C1760220vnV;
import X.C768910TzC;
import X.InterfaceC1881510yx8;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishRestartDelayExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMusicBeatLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.prepublish.SingleVideoPrePublishComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AObjectS355S0200000_37 implements C08VT {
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
        }
    }

    public static final void onChanged$0(AObjectS355S0200000_37 aObjectS355S0200000_37, Object obj) {
        if (((InfiniMusicPanelComponentApi) aObjectS355S0200000_37.l0).bF0().getValue() != 0 && obj != null) {
            InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent = (InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l1;
            InterfaceC1881510yx8 interfaceC1881510yx8 = infiniMusicBeatLogicComponent.p;
            InterfaceC1881510yx8 interfaceC1881510yx82 = null;
            if (interfaceC1881510yx8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
                interfaceC1881510yx8 = null;
            }
            interfaceC1881510yx8.LJIIL();
            InterfaceC1881510yx8 interfaceC1881510yx83 = infiniMusicBeatLogicComponent.p;
            if (interfaceC1881510yx83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
            } else {
                interfaceC1881510yx82 = interfaceC1881510yx83;
            }
            interfaceC1881510yx82.LIZLLL(infiniMusicBeatLogicComponent.u0().getMusicInfo(), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C1760220vnV LIZ$0(SingleVideoPrePublishComponent singleVideoPrePublishComponent, InfiniMusicPanelComponentApi infiniMusicPanelComponentApi) {
        Long lValueOf;
        Double dValueOf = Double.valueOf(singleVideoPrePublishComponent.s0().getData().getAudioData().getMusicModel().getVoiceVolume());
        Double dValueOf2 = Double.valueOf(singleVideoPrePublishComponent.s0().getData().getAudioData().getMusicModel().getMusicVolume());
        AVMusic aVMusic = (AVMusic) infiniMusicPanelComponentApi.jm().LIZLLL();
        if (aVMusic != null) {
            lValueOf = Long.valueOf(aVMusic.id);
        } else {
            lValueOf = null;
        }
        C1760220vnV c1760220vnV = new C1760220vnV(dValueOf, dValueOf2, lValueOf);
        singleVideoPrePublishComponent.u0(c1760220vnV.toString());
        return c1760220vnV;
    }

    public static final void onChanged$2(AObjectS355S0200000_37 aObjectS355S0200000_37, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SingleVideoPrePublishComponent singleVideoPrePublishComponent = (SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0;
            singleVideoPrePublishComponent.o = LIZ$0(singleVideoPrePublishComponent, (InfiniMusicPanelComponentApi) aObjectS355S0200000_37.l1);
            return;
        }
        C1760220vnV c1760220vnVLIZ$0 = LIZ$0((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0, (InfiniMusicPanelComponentApi) aObjectS355S0200000_37.l1);
        C1760220vnV c1760220vnV = ((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0).o;
        if (c1760220vnV == null || !c1760220vnV.equals(c1760220vnVLIZ$0)) {
            ((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0).u0("user choose music");
            ((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0).n = true;
            ((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0).x0(((Number) InfiniSingleVideoEditPagePrePublishRestartDelayExperiment.LIZ.getValue()).longValue(), "user_change_music");
        }
        ((SingleVideoPrePublishComponent) aObjectS355S0200000_37.l0).o = null;
    }

    public static final void onChanged$1(AObjectS355S0200000_37 aObjectS355S0200000_37, Object obj) {
        boolean z;
        ((InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0).w.LJI(obj);
        InterfaceC1881510yx8 interfaceC1881510yx8 = ((InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0).p;
        if (interfaceC1881510yx8 != null) {
            if (obj != InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD && obj != InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK) {
                z = true;
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(interfaceC1881510yx8.getStrategy(), ((InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0).z0()) && z) {
                InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent = (InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0;
                InterfaceC1881510yx8 interfaceC1881510yx82 = infiniMusicBeatLogicComponent.p;
                InterfaceC1881510yx8 interfaceC1881510yx83 = null;
                if (interfaceC1881510yx82 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
                    interfaceC1881510yx82 = null;
                }
                interfaceC1881510yx82.LJIIJ();
                InterfaceC1881510yx8 interfaceC1881510yx84 = infiniMusicBeatLogicComponent.p;
                if (interfaceC1881510yx84 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
                    interfaceC1881510yx84 = null;
                }
                interfaceC1881510yx84.LJIIIIZZ(null, null);
                InterfaceC1881510yx8 interfaceC1881510yx85 = infiniMusicBeatLogicComponent.p;
                if (interfaceC1881510yx85 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
                    interfaceC1881510yx85 = null;
                }
                interfaceC1881510yx85.LIZIZ();
                if (AigcRefactorMultiModeEnable.LIZ() && obj == InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE && ((InfiniWindowsPreviewApi) aObjectS355S0200000_37.l1).Ae().LJJIJLIJ().size() > 1) {
                    ((InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0).u0().getData().getAudioData().setMusicBeatModel(null);
                    EditContextModel editContextModel = ((InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0).getCreationData().getEditContextModel();
                    if (editContextModel != null) {
                        editContextModel.setOpenMusicBeats(Boolean.TRUE);
                    }
                }
                InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent2 = (InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0;
                infiniMusicBeatLogicComponent2.p = infiniMusicBeatLogicComponent2.s0(infiniMusicBeatLogicComponent2.z0());
                InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent3 = (InfiniMusicBeatLogicComponent) aObjectS355S0200000_37.l0;
                MutableLiveData<C768910TzC> mutableLiveData = infiniMusicBeatLogicComponent3.r;
                InterfaceC1881510yx8 interfaceC1881510yx86 = infiniMusicBeatLogicComponent3.p;
                if (interfaceC1881510yx86 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicBeatStrategy");
                } else {
                    interfaceC1881510yx83 = interfaceC1881510yx86;
                }
                mutableLiveData.setValue(new C768910TzC(interfaceC1881510yx83.LJI(), false, false));
            }
        }
    }

    public AObjectS355S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
