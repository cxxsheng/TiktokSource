package Y;

import X.C0R3T;
import X.C0TQ4;
import X.C683740Ql7;
import X.C695070R8c;
import X.C695110R8g;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.ixigua.xgmediachooser.chooser.view.permission.MediaChooserPermissionController;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordPermissionActivity;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionComponentV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherFlowControl;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordActivity;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarRecordItemSlotItem;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* loaded from: classes9.dex */
public class ACListenerS543S0100000_16 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS543S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((ECommerceRecordPermissionActivity) aCListenerS543S0100000_16.l0).finish();
    }

    public static final void onClick$12(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((DraftPreviewScene) aCListenerS543S0100000_16.l0).getClass();
    }

    public static final void onClick$19(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((XmojiFaceRecordActivity) aCListenerS543S0100000_16.l0).finish();
    }

    public static final void onClick$23(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$24(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$25(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$28(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$3(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$4(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$6(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$0(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ(((MediaChooserPermissionController) aCListenerS543S0100000_16.l0).LIZ, "storage");
    }

    public static final void onClick$10(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS543S0100000_16.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$11(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS543S0100000_16.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$14(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((Context) aCListenerS543S0100000_16.l0, "storage");
    }

    public static final void onClick$15(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((Activity) aCListenerS543S0100000_16.l0, "storage");
    }

    public static final void onClick$16(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((IMShootTogetherFlowControl) aCListenerS543S0100000_16.l0).LIZ(null);
    }

    public static final void onClick$17(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((IMShootTogetherFlowControl) aCListenerS543S0100000_16.l0).c.getActivity().finish();
    }

    public static final void onClick$18(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) aCListenerS543S0100000_16.l0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public static final void onClick$20(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((XmojiFaceRecordActivity) aCListenerS543S0100000_16.l0, null);
        ((XmojiFaceRecordActivity) aCListenerS543S0100000_16.l0).finish();
    }

    public static final void onClick$21(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((Context) aCListenerS543S0100000_16.l0, "storage");
    }

    public static final void onClick$22(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((RecordDockBarRecordItemSlotItem) aCListenerS543S0100000_16.l0).c.getLifecycle().getCurrentState();
    }

    public static final void onClick$26(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((AllInOneRecordControlProgressScene) aCListenerS543S0100000_16.l0).getLifecycle().getCurrentState();
    }

    public static final void onClick$27(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((StoryBaseRecordControlProgressScene) aCListenerS543S0100000_16.l0).getLifecycle().getCurrentState();
    }

    public static final void onClick$29(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS543S0100000_16.l0).invoke();
    }

    public static final void onClick$5(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((C695110R8g) aCListenerS543S0100000_16.l0).LIZLLL.uO(true, false);
    }

    public static final void onClick$7(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((Activity) aCListenerS543S0100000_16.l0, "storage");
    }

    public static final void onClick$8(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ((C695070R8c) aCListenerS543S0100000_16.l0).h.uO(true, false);
    }

    public static final void onClick$9(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        ScanGuideScene scanGuideScene = (ScanGuideScene) aCListenerS543S0100000_16.l0;
        scanGuideScene.LLJJIJIIJIL(scanGuideScene.i, 0, false);
    }

    public static final void onClick$2(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        if (((Boolean) ((ECRecordPermissionComponentV2) aCListenerS543S0100000_16.l0).f9664t.getValue()).booleanValue()) {
            AVExternalServiceImpl.LIZ().openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("No album permissions"));
        }
    }

    public static final void onClick$13(ACListenerS543S0100000_16 aCListenerS543S0100000_16, DialogInterface dialogInterface, int i) {
        AwemeDraft awemeDraft;
        DraftPreviewScene draftPreviewScene = (DraftPreviewScene) aCListenerS543S0100000_16.l0;
        if (draftPreviewScene.LLJJIJIIJIL()) {
            CreativeMonitorExperiment.LJII("delete_drafts", new ALambdaS900S0100000_16(draftPreviewScene, 986));
        }
        C0R3T c0r3t = draftPreviewScene.f;
        if (c0r3t != null) {
            int i2 = draftPreviewScene.a;
            if (c0r3t.LLLLJI(i2)) {
                ArrayList<AwemeDraft> arrayList = c0r3t.c;
                if (arrayList != null && (awemeDraft = arrayList.get(i2)) != null) {
                    DraftServiceOld.LIZ.LIZJ(awemeDraft, "SwipeDraft_deleteItem", true, true);
                    ArrayList<AwemeDraft> arrayList2 = c0r3t.c;
                    if (arrayList2 != null) {
                        arrayList2.remove(i2);
                    }
                    c0r3t.notifyItemRangeRemoved(i2, 1);
                    c0r3t.notifyDataSetChanged();
                }
                ArrayList<AwemeDraft> arrayList3 = c0r3t.c;
                if (arrayList3 != null && arrayList3.size() == 0) {
                    c0r3t.a.d.setValue(Unit.INSTANCE);
                }
            }
        }
        C0R3T c0r3t2 = draftPreviewScene.f;
        if (c0r3t2 != null) {
            c0r3t2.f = true;
        }
        C0TQ4.LIZJ = true;
    }
}
