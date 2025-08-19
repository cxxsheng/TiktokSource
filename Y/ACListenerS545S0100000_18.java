package Y;

import X.C0TEW;
import X.C0TH7;
import X.C680160QfL;
import X.InterfaceC1373650lk0;
import X.InterfaceC772540UCb;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditComponent;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditEvent;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class ACListenerS545S0100000_18 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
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
        }
    }

    public ACListenerS545S0100000_18(int i) {
        this.$t = i;
        this.l0 = null;
    }

    public ACListenerS545S0100000_18(C0TH7 c0th7, int i) {
        this.$t = i;
        switch (i) {
            case 12:
            case 13:
                this.l0 = c0th7;
                break;
            default:
                this.l0 = c0th7;
                break;
        }
    }

    public ACListenerS545S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$10(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((ActionBarComponent) aCListenerS545S0100000_18.l0).s0();
    }

    public static final void onClick$14(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((C0TH7) aCListenerS545S0100000_18.l0).YV();
    }

    public static final void onClick$2(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((CutVideoRootScene) aCListenerS545S0100000_18.l0).LLJJJIL();
    }

    public static final void onClick$5(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS545S0100000_18.l0).invoke();
    }

    public static final void onClick$6(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS545S0100000_18.l0).invoke();
    }

    public static final void onClick$9(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((ActionBarComponent) aCListenerS545S0100000_18.l0).u0();
    }

    public static final void onClick$0(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS545S0100000_18.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((DialogInterface.OnClickListener) aCListenerS545S0100000_18.l0).onClick(dialogInterface, i);
    }

    public static final void onClick$11(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((FragmentActivity) aCListenerS545S0100000_18.l0, "storage");
        RecordPermissionMob.LIZJ("unknown");
    }

    public static final void onClick$12(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((C0TH7) aCListenerS545S0100000_18.l0).D.setChecked(false);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((C0TH7) aCListenerS545S0100000_18.l0).D.setChecked(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$17(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((CoverTemplateScene) aCListenerS545S0100000_18.l0).getUiActions().LJI.invoke();
    }

    public static final void onClick$19(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((GenericTemplateUIComponent) aCListenerS545S0100000_18.l0).hZ0().LJIILIIL();
    }

    public static final void onClick$24(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS545S0100000_18.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$8(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        DraftAndPublishApi draftAndPublishApiZ0 = ((ActionBarComponent) aCListenerS545S0100000_18.l0).z0();
        if (draftAndPublishApiZ0 != null) {
            draftAndPublishApiZ0.OM(DraftAndPublishApi.SaveDraftFrom.USER);
        }
    }

    public static final void onClick$21(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        SlotEditComponent slotEditComponent = (SlotEditComponent) aCListenerS545S0100000_18.l0;
        slotEditComponent.w.LJI(TuplesKt.to(slotEditComponent.f13460m, SlotEditEvent.CANCEL_POPUP_CLICK_CANCEL));
    }

    public static final void onClick$22(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        SlotEditComponent slotEditComponent = (SlotEditComponent) aCListenerS545S0100000_18.l0;
        slotEditComponent.w.LJI(TuplesKt.to(slotEditComponent.f13460m, SlotEditEvent.CANCEL_POPUP_CLICK_SURE));
        ((SlotEditComponent) aCListenerS545S0100000_18.l0).onCancel();
    }

    public static final void onClick$7(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        C0TEW.LIZIZ("UserSaveDraft");
        DraftMonitorLog.LIZIZ("couldn't upload video click to save draft");
        ((Function0) aCListenerS545S0100000_18.l0).invoke();
    }

    public static final void onClick$15(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        String templateId;
        ImageTemplateParams imageTemplateParamsLIZ = ((PreviewScene) aCListenerS545S0100000_18.l0).b.LIZ();
        NLEImagePreviewView nLEImagePreviewView = ((PreviewScene) aCListenerS545S0100000_18.l0).g;
        if (nLEImagePreviewView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView = null;
        }
        TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
        if (curTemplateData != null) {
            templateId = curTemplateData.getTemplateId();
        } else {
            templateId = null;
        }
        MobHelper.LIZIZ(imageTemplateParamsLIZ, templateId, "yes");
        ((PreviewScene) aCListenerS545S0100000_18.l0).LLJJJIL().LIZ(null);
    }

    public static final void onClick$16(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ImageTemplateParams imageTemplateParamsLIZ = ((PreviewScene) aCListenerS545S0100000_18.l0).b.LIZ();
        NLEImagePreviewView nLEImagePreviewView = ((PreviewScene) aCListenerS545S0100000_18.l0).g;
        String templateId = null;
        if (nLEImagePreviewView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView = null;
        }
        TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
        if (curTemplateData != null) {
            templateId = curTemplateData.getTemplateId();
        }
        MobHelper.LIZIZ(imageTemplateParamsLIZ, templateId, "no");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$20(Y.ACListenerS545S0100000_18 r6, android.content.DialogInterface r7, int r8) {
        /*
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction r0 = (com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5 = r0.LIZ()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction r0 = (com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction) r0
            android.app.Activity r4 = r0.a
            X.0U7e r0 = r0.LIZIZ()
            if (r0 == 0) goto L36
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.O91()
            if (r0 == 0) goto L36
            java.lang.String r3 = r0.getTemplate_id()
        L1e:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction r0 = (com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction) r0
            X.0SM6 r0 = r0.LIZJ()
            r2 = 0
            if (r0 == 0) goto L34
            boolean r1 = r0.Th()
            r0 = 1
            if (r1 != r0) goto L34
        L30:
            com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob.LJIIJ(r5, r4, r2, r0, r3)
            return
        L34:
            r0 = 0
            goto L30
        L36:
            r3 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS545S0100000_18.onClick$20(Y.ACListenerS545S0100000_18, android.content.DialogInterface, int):void");
    }

    public static final void onClick$23(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        UnifyEditorConfig unifyEditorConfig = (UnifyEditorConfig) aCListenerS545S0100000_18.l0;
        C680160QfL c680160QfL = unifyEditorConfig.q;
        KProperty<?>[] kPropertyArr = UnifyEditorConfig.x;
        if (c680160QfL.getValue(unifyEditorConfig, kPropertyArr[1]) != null) {
            UnifyEditorApi unifyEditorApi = (UnifyEditorApi) unifyEditorConfig.q.getValue(unifyEditorConfig, kPropertyArr[1]);
            Intrinsics.checkNotNull(unifyEditorApi);
            unifyEditorApi.Ld0(unifyEditorConfig.LJJJJL());
            unifyEditorConfig.LJJJJIZL();
        }
    }

    public static final void onClick$3(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        TemplateScene templateScene = (TemplateScene) aCListenerS545S0100000_18.l0;
        templateScene.LLJLLIL(templateScene.u.getFirst().intValue(), ((TemplateScene) aCListenerS545S0100000_18.l0).u.getSecond().intValue());
        ((TemplateScene) aCListenerS545S0100000_18.l0).LLJZIJLIL();
    }

    public static final void onClick$4(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        TemplateScene templateScene = (TemplateScene) aCListenerS545S0100000_18.l0;
        templateScene.LLJLLIL(templateScene.u.getFirst().intValue(), ((TemplateScene) aCListenerS545S0100000_18.l0).u.getSecond().intValue());
        ((TemplateScene) aCListenerS545S0100000_18.l0).LLJZIJLIL();
    }

    public static final void onClick$18(ACListenerS545S0100000_18 aCListenerS545S0100000_18, DialogInterface dialogInterface, int i) {
        ((GenericTemplateUIComponent) aCListenerS545S0100000_18.l0).hZ0().LJIILLIIL();
        GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) aCListenerS545S0100000_18.l0;
        InterfaceC772540UCb interfaceC772540UCb = (InterfaceC772540UCb) genericTemplateUIComponent.findReadyComponent(genericTemplateUIComponent, InterfaceC772540UCb.class);
        if (interfaceC772540UCb != null) {
            interfaceC772540UCb.LO0().LJI(TuplesKt.to(null, Boolean.FALSE));
            interfaceC772540UCb.zu0();
        }
        GenericTemplateUIComponent genericTemplateUIComponent2 = (GenericTemplateUIComponent) aCListenerS545S0100000_18.l0;
        InterfaceC1373650lk0 interfaceC1373650lk0 = genericTemplateUIComponent2.x;
        if (interfaceC1373650lk0 != null) {
            genericTemplateUIComponent2.W0(interfaceC1373650lk0, -1, false);
        }
        ((GenericTemplateUIComponent) aCListenerS545S0100000_18.l0).bC("physical_button", false, true);
    }
}
