package X;

import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1ItL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401721ItL extends LogicComponent<LegacyWindowPreviewApi> implements InterfaceC680210QfQ, LegacyWindowPreviewApi, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "LegacyInfiniWindowsPreviewComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final void s7() {
        s0().s7();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final InterfaceC756950Tfu Ae() {
        return s0().Ae();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final LiveData<C725660SRt> Ec() {
        return s0().JD0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final C705340Rer<LegacyWindowPreviewApi.PackFrom> Ph() {
        return s0().g91();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final LiveData<Pair<AbstractC2401751ItO, Boolean>> R9() {
        return s0().Ee0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final C705340Rer<Pair<InterfaceC741680SwN, C0SOG>> Y2() {
        return s0().Fj();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final LiveData<Long> Yh() {
        return s0().Yh();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final InterfaceC741680SwN r5() {
        return s0().r5();
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2401721ItL.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final void Me0() {
        AbstractC2401761ItP abstractC2401761ItP;
        C2401941Ith from = C2401941Ith.LIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        InfiniWindowsPreviewApi infiniWindowsPreviewApiS0 = s0();
        if (Intrinsics.areEqual(from, C2401821ItV.LIZ)) {
            abstractC2401761ItP = C2402031Itq.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402181Iu5.LIZ)) {
            abstractC2401761ItP = C1372400lhz.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402111Ity.LIZ)) {
            abstractC2401761ItP = C1373060lj3.LIZIZ;
        } else if (Intrinsics.areEqual(from, from)) {
            abstractC2401761ItP = C2402071Itu.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402161Iu3.LIZ)) {
            abstractC2401761ItP = C2402171Iu4.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401771ItQ.LIZ)) {
            abstractC2401761ItP = C1374470llK.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401781ItR.LIZ)) {
            abstractC2401761ItP = C1376020lnp.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401791ItS.LIZ)) {
            abstractC2401761ItP = C2402011Ito.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401801ItT.LIZ)) {
            abstractC2401761ItP = C2402021Itp.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401811ItU.LIZ)) {
            abstractC2401761ItP = C1097530eYe.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401831ItW.LIZ)) {
            abstractC2401761ItP = C1373030lj0.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401841ItX.LIZ)) {
            abstractC2401761ItP = C2402041Itr.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401851ItY.LIZ)) {
            abstractC2401761ItP = C1370690lfE.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401861ItZ.LIZ)) {
            abstractC2401761ItP = C1373170ljE.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401871Ita.LIZ)) {
            abstractC2401761ItP = C1HDF.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401881Itb.LIZ)) {
            abstractC2401761ItP = C1377300lpt.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401891Itc.LIZ)) {
            abstractC2401761ItP = C2402051Its.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401901Itd.LIZ)) {
            abstractC2401761ItP = C1373590lju.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401911Ite.LIZ)) {
            abstractC2401761ItP = C2402061Itt.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401961Itj.LIZ)) {
            abstractC2401761ItP = C1371900lhB.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401971Itk.LIZ)) {
            abstractC2401761ItP = C1373070lj4.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401981Itl.LIZ)) {
            abstractC2401761ItP = C1373100lj7.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401991Itm.LIZ)) {
            abstractC2401761ItP = C2402091Itw.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402121Itz.LIZ)) {
            abstractC2401761ItP = C2402131Iu0.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402141Iu1.LIZ)) {
            abstractC2401761ItP = C2402151Iu2.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2402001Itn.LIZ)) {
            abstractC2401761ItP = C2402101Itx.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401921Itf.LIZ)) {
            abstractC2401761ItP = C1374230lkw.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401931Itg.LIZ)) {
            abstractC2401761ItP = C1373480ljj.LIZIZ;
        } else if (Intrinsics.areEqual(from, C2401951Iti.LIZ)) {
            abstractC2401761ItP = C2402081Itv.LIZIZ;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        infiniWindowsPreviewApiS0.rW(abstractC2401761ItP);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final void Sg(Function0<Unit> onSeekDone) {
        Intrinsics.checkNotNullParameter(onSeekDone, "onSeekDone");
        s0().Sg(onSeekDone);
    }

    public C2401721ItL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final void X4(InterfaceC741680SwN pack, INLEPurePlayer.INLEPurePlayerInfoListener playerInfoListener) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(playerInfoListener, "playerInfoListener");
        s0().X4(pack, playerInfoListener);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi
    public final void My0(InterfaceC741680SwN pack, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, LegacyWindowPreviewApi.PackFrom from) {
        InfiniWindowsPreviewApi.PackFrom packFrom;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(from, "from");
        InfiniWindowsPreviewApi infiniWindowsPreviewApiS0 = s0();
        switch (C2401741ItN.LIZ[from.ordinal()]) {
            case 1:
                packFrom = InfiniWindowsPreviewApi.PackFrom.DEBUG;
                break;
            case 2:
                packFrom = InfiniWindowsPreviewApi.PackFrom.DEBUG_TEXT_COMPILE;
                break;
            case 3:
                packFrom = InfiniWindowsPreviewApi.PackFrom.INIT;
                break;
            case 4:
                packFrom = InfiniWindowsPreviewApi.PackFrom.WINDOW_SETTLE;
                break;
            case 5:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED;
                break;
            case 6:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
                break;
            case 7:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PLAYER_START;
                break;
            case 8:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PLAYER_END;
                break;
            case 9:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PLAY_MUSIC;
                break;
            case 10:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UPDATE_MUSIC;
                break;
            case 11:
                packFrom = InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO;
                break;
            case 12:
                packFrom = InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_SWITCH;
                break;
            case 13:
                packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_CLICK;
                break;
            case 14:
                packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_START;
                break;
            case 15:
                packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END;
                break;
            case 16:
                packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_DELETE;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START;
                break;
            case 18:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PROGRESS_BAR_CLICK;
                break;
            case 19:
                packFrom = InfiniWindowsPreviewApi.PackFrom.SAVE_LOCAL;
                break;
            case 20:
                packFrom = InfiniWindowsPreviewApi.PackFrom.BACK_FROM_PUBLISH;
                break;
            case 21:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UPDATE_PACKS;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.TRIM_CLICK;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_ADD;
                break;
            case 24:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWAP;
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_DELETE;
                break;
            case 26:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWITCH;
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_CANCEL;
                break;
            case 28:
                packFrom = InfiniWindowsPreviewApi.PackFrom.CLIP_REPLACE;
                break;
            case 29:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP;
                break;
            case 30:
                packFrom = InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD;
                break;
            case 31:
                packFrom = InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK;
                break;
            case 32:
                packFrom = InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE;
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_SWAP;
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP_MOVE;
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.ADVANCE_EDITOR;
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.INFINI_TEMPLATE_CHANGE_PACK;
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AI_IMAGE_EXPAND;
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.COVER_CHANGE;
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.PIXEL_MULTI_TEMPLATE_PACK_ADD;
                break;
            case 40:
                packFrom = InfiniWindowsPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK;
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE;
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.TEXT_TO_IMAGE;
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AI_ERASE;
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AI_ENHANCE;
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_UNIFY_ASYNC_UPDATE;
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                packFrom = InfiniWindowsPreviewApi.PackFrom.TAKE_PHOTO_HD;
                break;
            case 48:
                packFrom = InfiniWindowsPreviewApi.PackFrom.EFFECT_SLIDES_AUTO;
                break;
            case 49:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP;
                break;
            case 50:
                packFrom = InfiniWindowsPreviewApi.PackFrom.MEMORIES_PLAYER;
                break;
            case 51:
                packFrom = InfiniWindowsPreviewApi.PackFrom.NATIVE_TEXT_TEMPLATE_CHANGE;
                break;
            case 52:
                packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        infiniWindowsPreviewApiS0.j70(pack, z, z2, z3, z4, z5, str, packFrom);
    }
}
