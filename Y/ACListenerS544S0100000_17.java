package Y;

import X.C0S1H;
import X.C0S7R;
import X.C0S8H;
import X.C0SXI;
import X.C0SZP;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C715310Ruw;
import X.C715960Rvz;
import X.C718510S0g;
import X.C720450S7s;
import X.C722920SHf;
import X.C724500SNh;
import X.InterfaceC716520Rwt;
import X.InterfaceC717640Ryh;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config.PointCutConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAdvanceEditorConfig;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS544S0100000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Exception {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, dialogInterface, i);
                break;
            case 40:
                onClick$40(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, dialogInterface, i);
                break;
            case 48:
                onClick$48(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS544S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS544S0100000_17.l0).invoke();
    }

    public static final void onClick$21(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS544S0100000_17.l0).invoke();
    }

    public static final void onClick$36(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniAdvanceEditorConfig) aCListenerS544S0100000_17.l0).LJJJJJL();
    }

    public static final void onClick$45(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((EditRootScene) aCListenerS544S0100000_17.l0).LLLII();
    }

    public static final void onClick$46(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((C718510S0g) aCListenerS544S0100000_17.l0).LJJJJ();
    }

    public static final void onClick$11(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.F4(false, false);
    }

    public static final void onClick$12(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.E4(false);
    }

    public static final void onClick$19(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        BottomBarMobHelper.LJIILL(((PointCutConfig) aCListenerS544S0100000_17.l0).LIZLLL());
    }

    public static final void onClick$22(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        BrushMobHelpKt.LIZJ(((InfiniBrushUIComponentV2) aCListenerS544S0100000_17.l0).B0());
    }

    public static final void onClick$27(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJJJI.invoke();
    }

    public static final void onClick$3(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.finish();
    }

    public static final void onClick$34(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJJJI.invoke();
    }

    public static final void onClick$38(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((ImageEditingRootScene) aCListenerS544S0100000_17.l0).LLLLIILL(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$40(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C0S7R c0s7r = (C0S7R) aCListenerS544S0100000_17.l0;
        if (c0s7r != null) {
            c0s7r.LIZ(TemplateListCallback.TemplateResult.USER_CANCEL);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$41(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS544S0100000_17.l0;
        if (function1 != null) {
            function1.invoke(TemplateListCallback.TemplateResult.USER_CANCEL);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$44(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS544S0100000_17.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$47(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS544S0100000_17.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$5(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onClick$6(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onClick$7(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onClick$8(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0).f12406J.xU0();
    }

    public ACListenerS544S0100000_17(EditRootScene editRootScene, boolean z, int i) {
        this.$t = i;
        this.l0 = editRootScene;
    }

    public static final void onClick$0(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        NLEEditorContext nLEEditorContext = ((AdvancedEditorActivity) aCListenerS544S0100000_17.l0).k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        C722920SHf.LJIJI(nLEEditorContext, "about_to_exit_edit_page", Boolean.FALSE);
    }

    public static final void onClick$10(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        C2268221DjV.LIZ().LJJII().LIZ();
        vEVideoPublishEditActivity.Y4();
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onClick$2(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        CreativeMonitorExperiment.LJII("flashback_local_album_close_check", new ALambdaS27S0010000_17(true, 2));
        ((Function0) aCListenerS544S0100000_17.l0).invoke();
    }

    public static final void onClick$20(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C722920SHf.LJIJI(((ADVEditorNavigationBarComponent) aCListenerS544S0100000_17.l0).z0().f40(), "about_to_exit_edit_page", Boolean.FALSE);
    }

    public static final void onClick$23(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        CreationData creationData = ((CoverEditOperateUIComponent) aCListenerS544S0100000_17.l0).getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cover_exit_toast_cancel", new ALambdaS901S0100000_17(creationData, 441));
    }

    public static final void onClick$24(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        UndoRedoApi undoRedoApiX0 = ((InfiniMusicPanelComponent) aCListenerS544S0100000_17.l0).X0();
        if (undoRedoApiX0 != null) {
            undoRedoApiX0.Qx0();
        }
        InfiniMusicMobHelper.LIZJ(((InfiniMusicPanelComponent) aCListenerS544S0100000_17.l0).B);
    }

    public static final void onClick$37(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        EditRootScene editRootScene = (EditRootScene) aCListenerS544S0100000_17.l0;
        C0S1H c0s1hLLLJIL = editRootScene.LLLJIL();
        if (c0s1hLLLJIL != null) {
            C715310Ruw.LIZLLL("EditRootScene#showAdvancedEditorPage", c0s1hLLLJIL, new ALambdaS901S0100000_17(editRootScene, 781));
        }
    }

    public static final void onClick$39(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((ImageEditingRootScene) aCListenerS544S0100000_17.l0).LLJZIJLIL().tc(true, false, true);
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        EditRootScene editRootScene = vEVideoPublishEditActivity.N;
        if (editRootScene != null) {
            editRootScene.LLJZIJLIL(vEVideoPublishEditActivity.o, vEVideoPublishEditActivity.z, new ARunnableS353S0100000_17(vEVideoPublishEditActivity, 3), NextStepType.SAVE_EDIT_FOR_DRAFT);
        }
    }

    public static final void onClick$42(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aCListenerS544S0100000_17.l0;
        imageEditingRootScene.getClass();
        imageEditingRootScene.LLLL(new ALambdaS848S0100000_17(imageEditingRootScene, 954), true);
    }

    public static final void onClick$43(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        Activity activity = ((ImageEditingRootScene) aCListenerS544S0100000_17.l0).getActivity();
        if (activity != null) {
            C0S8H c0s8h = C0S8H.LIZ;
            C720450S7s c720450S7s = new C720450S7s(activity);
            c0s8h.getClass();
            C0S8H.LIZ(c720450S7s);
        }
    }

    public static final void onClick$9(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS544S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        C2268221DjV.LIZ().LJJII().LIZ();
        vEVideoPublishEditActivity.Y4();
        vEVideoPublishEditActivity.E4(true);
    }

    public ACListenerS544S0100000_17(C718510S0g c718510S0g, boolean z, int i) {
        this.$t = i;
        this.l0 = c718510S0g;
    }

    public static final void onClick$13(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        if (((EditSubtitleScene) aCListenerS544S0100000_17.l0).LLLLLILLIL()) {
            ((EditSubtitleScene) aCListenerS544S0100000_17.l0).LLLLLLZ();
        } else {
            ((EditSubtitleScene) aCListenerS544S0100000_17.l0).LLLLLL();
        }
        ((EditSubtitleScene) aCListenerS544S0100000_17.l0).cancel();
    }

    public static final void onClick$14(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C2260271DSc c2260271DSc = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ;
        UIKitEventMonitorHelper.LIZ(3, c2260271DSc.LJIL, c2260271DSc.LIZIZ, String.valueOf(c2260271DSc.LIZ));
        DialogInterface.OnClickListener onClickListener = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ.LJII;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$15(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C2260271DSc c2260271DSc = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ;
        UIKitEventMonitorHelper.LIZ(4, c2260271DSc.LJIL, c2260271DSc.LIZIZ, String.valueOf(c2260271DSc.LIZ));
        DialogInterface.OnClickListener onClickListener = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ.LJ;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$16(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C2260271DSc c2260271DSc = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ;
        UIKitEventMonitorHelper.LIZ(5, c2260271DSc.LJIL, c2260271DSc.LIZIZ, String.valueOf(c2260271DSc.LIZ));
        DialogInterface.OnClickListener onClickListener = ((C1DRD) aCListenerS544S0100000_17.l0).LIZ.LJIIJ;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$17(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C0SZP c0szp;
        TextStickerInputLayout textStickerInputLayout;
        IMEditActivity iMEditActivity = (IMEditActivity) aCListenerS544S0100000_17.l0;
        int i2 = IMEditActivity.f12877t;
        iMEditActivity.setResult(5);
        C0SXI c0sxi = iMEditActivity.n;
        if (c0sxi != null && (c0szp = c0sxi.LJIIJ) != null && (textStickerInputLayout = c0szp.r) != null) {
            textStickerInputLayout.LIZJ();
        }
        iMEditActivity.finish();
        iMEditActivity.overridePendingTransition(0, R.anim.slide_out_right);
    }

    public static final void onClick$18(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) throws Exception {
        ((PointCutConfig) aCListenerS544S0100000_17.l0).LIZJ().fB0().LIZIZ((C724500SNh) ((PointCutConfig) aCListenerS544S0100000_17.l0).p.getValue());
        BottomBarMobHelper.LJIILLIIL(((PointCutConfig) aCListenerS544S0100000_17.l0).LIZLLL());
    }

    public static final void onClick$30(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        if (((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJIIIIZZ.invoke().booleanValue()) {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLLIILLL(false);
        } else {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLL();
        }
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).cancel();
    }

    public static final void onClick$32(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).cancel();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLLIILLL();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJIJJ.invoke();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJIIZ.invoke("click_icon");
    }

    public static final void onClick$33(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        if (((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJIIIIZZ.invoke().booleanValue()) {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLLIILLL();
        } else {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLL();
        }
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).cancel();
    }

    public static final void onClick$48(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        C715960Rvz c715960Rvz = (C715960Rvz) aCListenerS544S0100000_17.l0;
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) c715960Rvz.q.getValue(c715960Rvz, C715960Rvz.u[2])).Ll().getValue();
        if (c0s1h != null) {
            C715310Ruw.LIZLLL("EditRootScene#showAdvancedEditorPage", c0s1h, new ALambdaS901S0100000_17(c715960Rvz, 891));
        }
    }

    public static final void onClick$25(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJJJJ.invoke();
        if (((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJIIIIZZ.invoke().booleanValue()) {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLLIILLL();
        } else {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLL();
        }
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).cancel();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJIIJZLJL.invoke("cancel", "", "");
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJJ.invoke(Boolean.FALSE);
    }

    public static final void onClick$26(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJJJJ.invoke();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).cancel();
        if (((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJIIIIZZ.invoke().booleanValue()) {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLLIILLL(false);
        } else {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLL();
        }
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJIIJZLJL.invoke("cancel", "", "");
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJJ.invoke(Boolean.FALSE);
    }

    public static final void onClick$29(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).cancel();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLLIILLL(false);
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJIJJ.invoke();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJIIZ.invoke("click_icon");
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LIZJ.invoke(Boolean.TRUE);
    }

    public static final void onClick$35(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLLIILLL();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).showLoading(true);
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).C.clear();
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLL().setVisibility(0);
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLLLILLIL();
        InfiniSubtitleScene infiniSubtitleScene = (InfiniSubtitleScene) aCListenerS544S0100000_17.l0;
        infiniSubtitleScene.f13499t = true;
        infiniSubtitleScene.getUiActions().LJIJJLI.invoke();
        SubtitleExtentionsKt.LIZ = "";
        if (((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLILZ().isChecked()) {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).LLLILZ().setChecked(false);
        } else {
            ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LIZLLL.invoke(Boolean.FALSE);
        }
        ((InfiniSubtitleScene) aCListenerS544S0100000_17.l0).getUiActions().LJJJJ.invoke();
    }

    public static final void onClick$28(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = (InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0;
        infiniSubtitleSceneV2.f13507t = true;
        InterfaceC717640Ryh interfaceC717640Ryh = infiniSubtitleSceneV2.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.LIZJ();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLLIILLL(true);
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).showLoading(true);
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).D.clear();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLL().setVisibility(0);
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLLLLLLL();
        InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = (InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0;
        infiniSubtitleSceneV22.u = true;
        infiniSubtitleSceneV22.getUiActions().LJIJJLI.invoke();
        SubtitleExtentionsKt.LIZ = "";
        if (((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLIILIL().isChecked()) {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).LLLIILIL().setChecked(false);
        } else {
            ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LIZLLL.invoke(Boolean.FALSE);
        }
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).getUiActions().LJJJJ.invoke();
    }

    public static final void onClick$31(ACListenerS544S0100000_17 aCListenerS544S0100000_17, DialogInterface dialogInterface, int i) {
        InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = (InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0;
        InfoStickerModel infoStickerModel = infiniSubtitleSceneV2.p;
        InterfaceC717640Ryh interfaceC717640Ryh = null;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        InfoStickerModel infoStickerModel2 = infiniSubtitleSceneV2.q;
        if (infoStickerModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel2 = null;
        }
        infoStickerModel.mAlign = infoStickerModel2.mAlign;
        InfoStickerModel infoStickerModel3 = infiniSubtitleSceneV2.p;
        if (infoStickerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel3 = null;
        }
        InfoStickerModel infoStickerModel4 = infiniSubtitleSceneV2.q;
        if (infoStickerModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel4 = null;
        }
        infoStickerModel3.mBgMode = infoStickerModel4.mBgMode;
        InfoStickerModel infoStickerModel5 = infiniSubtitleSceneV2.p;
        if (infoStickerModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel5 = null;
        }
        InfoStickerModel infoStickerModel6 = infiniSubtitleSceneV2.q;
        if (infoStickerModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel6 = null;
        }
        infoStickerModel5.mColor = infoStickerModel6.mColor;
        InfoStickerModel infoStickerModel7 = infiniSubtitleSceneV2.p;
        if (infoStickerModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel7 = null;
        }
        InfoStickerModel infoStickerModel8 = infiniSubtitleSceneV2.q;
        if (infoStickerModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel8 = null;
        }
        infoStickerModel7.mFontType = infoStickerModel8.mFontType;
        InfoStickerModel infoStickerModel9 = infiniSubtitleSceneV2.p;
        if (infoStickerModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel9 = null;
        }
        InfoStickerModel infoStickerModel10 = infiniSubtitleSceneV2.q;
        if (infoStickerModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel10 = null;
        }
        infoStickerModel9.mFontPath = infoStickerModel10.mFontPath;
        InfoStickerModel infoStickerModel11 = infiniSubtitleSceneV2.p;
        if (infoStickerModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel11 = null;
        }
        InfoStickerModel infoStickerModel12 = infiniSubtitleSceneV2.q;
        if (infoStickerModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel12 = null;
        }
        infoStickerModel11.mFontId = infoStickerModel12.mFontId;
        infiniSubtitleSceneV2.getUiActions().LJJI.invoke();
        infiniSubtitleSceneV2.getUiActions().LJJIII.invoke();
        InterfaceC717640Ryh interfaceC717640Ryh2 = infiniSubtitleSceneV2.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
        } else {
            interfaceC717640Ryh = interfaceC717640Ryh2;
        }
        interfaceC717640Ryh.LLIL();
        ((InfiniSubtitleSceneV2) aCListenerS544S0100000_17.l0).cancel();
    }
}
