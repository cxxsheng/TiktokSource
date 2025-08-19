package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ItM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401731ItM {
    public static final /* synthetic */ int LIZ = 0;

    public static LegacyWindowPreviewApi.PackFrom LIZ(InfiniWindowsPreviewApi.PackFrom packFrom) {
        Intrinsics.checkNotNullParameter(packFrom, "packFrom");
        switch (C2401741ItN.LIZIZ[packFrom.ordinal()]) {
            case 1:
                return LegacyWindowPreviewApi.PackFrom.DEBUG;
            case 2:
                return LegacyWindowPreviewApi.PackFrom.DEBUG_TEXT_COMPILE;
            case 3:
                return LegacyWindowPreviewApi.PackFrom.INIT;
            case 4:
                return LegacyWindowPreviewApi.PackFrom.WINDOW_SETTLE;
            case 5:
                return LegacyWindowPreviewApi.PackFrom.PAGE_SELECTED;
            case 6:
                return LegacyWindowPreviewApi.PackFrom.PAGE_SELECTED_MANUAL;
            case 7:
                return LegacyWindowPreviewApi.PackFrom.PLAYER_START;
            case 8:
                return LegacyWindowPreviewApi.PackFrom.PLAYER_END;
            case 9:
                return LegacyWindowPreviewApi.PackFrom.PLAY_MUSIC;
            case 10:
                return LegacyWindowPreviewApi.PackFrom.UPDATE_MUSIC;
            case 11:
                return LegacyWindowPreviewApi.PackFrom.MUSIC_BEATS_AUTO;
            case 12:
                return LegacyWindowPreviewApi.PackFrom.MUSIC_BEATS_SWITCH;
            case 13:
                return LegacyWindowPreviewApi.PackFrom.THUMB_CLICK;
            case 14:
                return LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_START;
            case 15:
                return LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_END;
            case 16:
                return LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_DELETE;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return LegacyWindowPreviewApi.PackFrom.THUMB_ALBUM_START;
            case 18:
                return LegacyWindowPreviewApi.PackFrom.PROGRESS_BAR_CLICK;
            case 19:
                return LegacyWindowPreviewApi.PackFrom.SAVE_LOCAL;
            case 20:
                return LegacyWindowPreviewApi.PackFrom.BACK_FROM_PUBLISH;
            case 21:
                return LegacyWindowPreviewApi.PackFrom.UPDATE_PACKS;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return LegacyWindowPreviewApi.PackFrom.TRIM_CLICK;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_ADD;
            case 24:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_SWAP;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_DELETE;
            case 26:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_SWITCH;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_CANCEL;
            case 28:
                return LegacyWindowPreviewApi.PackFrom.CLIP_REPLACE;
            case 29:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP;
            case 30:
                return LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD;
            case 31:
                return LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK;
            case 32:
                return LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_SWAP;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP_MOVE;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return LegacyWindowPreviewApi.PackFrom.ADVANCE_EDITOR;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return LegacyWindowPreviewApi.PackFrom.INFINI_TEMPLATE_CHANGE_PACK;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return LegacyWindowPreviewApi.PackFrom.AI_IMAGE_EXPAND;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return LegacyWindowPreviewApi.PackFrom.COVER_CHANGE;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return LegacyWindowPreviewApi.PackFrom.PIXEL_MULTI_TEMPLATE_PACK_ADD;
            case 40:
                return LegacyWindowPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return LegacyWindowPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return LegacyWindowPreviewApi.PackFrom.TEXT_TO_IMAGE;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return LegacyWindowPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return LegacyWindowPreviewApi.PackFrom.AI_ERASE;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return LegacyWindowPreviewApi.PackFrom.AI_ENHANCE;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return LegacyWindowPreviewApi.PackFrom.AIGC_UNIFY_ASYNC_UPDATE;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return LegacyWindowPreviewApi.PackFrom.TAKE_PHOTO_HD;
            case 48:
                return LegacyWindowPreviewApi.PackFrom.EFFECT_SLIDES_AUTO;
            case 49:
                return LegacyWindowPreviewApi.PackFrom.NATIVE_TEXT_TEMPLATE_CHANGE;
            case 50:
                return LegacyWindowPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP;
            case 51:
                return LegacyWindowPreviewApi.PackFrom.AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP;
            case 52:
                return LegacyWindowPreviewApi.PackFrom.MEMORIES_PLAYER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static AbstractC2401751ItO LIZIZ(AbstractC2401761ItP playControl) {
        Intrinsics.checkNotNullParameter(playControl, "playControl");
        if (Intrinsics.areEqual(playControl, C2402031Itq.LIZIZ)) {
            return C2401821ItV.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1372400lhz.LIZIZ)) {
            return C2402181Iu5.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373060lj3.LIZIZ)) {
            return C2402111Ity.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402071Itu.LIZIZ)) {
            return C2401941Ith.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402171Iu4.LIZIZ)) {
            return C2402161Iu3.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1374470llK.LIZIZ)) {
            return C2401771ItQ.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1376020lnp.LIZIZ)) {
            return C2401781ItR.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402011Ito.LIZIZ)) {
            return C2401791ItS.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402021Itp.LIZIZ)) {
            return C2401801ItT.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1097530eYe.LIZIZ)) {
            return C2401811ItU.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373030lj0.LIZIZ)) {
            return C2401831ItW.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402041Itr.LIZIZ)) {
            return C2401841ItX.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1370690lfE.LIZIZ)) {
            return C2401851ItY.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373170ljE.LIZIZ)) {
            return C2401861ItZ.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1HDF.LIZIZ)) {
            return C2401871Ita.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1377300lpt.LIZIZ)) {
            return C2401881Itb.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402051Its.LIZIZ)) {
            return C2401891Itc.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373590lju.LIZIZ)) {
            return C2401901Itd.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402061Itt.LIZIZ)) {
            return C2401911Ite.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1371900lhB.LIZIZ)) {
            return C2401961Itj.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373070lj4.LIZIZ)) {
            return C2401971Itk.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373100lj7.LIZIZ)) {
            return C2401981Itl.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402091Itw.LIZIZ)) {
            return C2401991Itm.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402131Iu0.LIZIZ)) {
            return C2402121Itz.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402151Iu2.LIZIZ)) {
            return C2402141Iu1.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402101Itx.LIZIZ)) {
            return C2402001Itn.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1374230lkw.LIZIZ)) {
            return C2401921Itf.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C1373480ljj.LIZIZ)) {
            return C2401931Itg.LIZ;
        }
        if (Intrinsics.areEqual(playControl, C2402081Itv.LIZIZ)) {
            return C2401951Iti.LIZ;
        }
        return C2401831ItW.LIZ;
    }
}
