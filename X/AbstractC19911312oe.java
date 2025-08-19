package X;

import Y.AContinuationS306S0200000_20;
import Y.AContinuationS319S0200000_40;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.UgPraiseNewStyleDialogExp;
import com.ss.android.ugc.aweme.praise.IPraiseDialogController;
import com.ss.android.ugc.aweme.praise.PraiseGuideDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC19911312oe implements IPraiseDialogController {
    public boolean LIZ;

    static {
        new Object() { // from class: X.12of
        };
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void LIZ(final Context context) {
        Task.delay(300L).continueWith(new Continuation() { // from class: X.0XV0
            @Override // bolts.Continuation
            public final Object then(Task task) {
                return Boolean.valueOf(this.a.LJIIIZ(context));
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.12mL
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Boolean bool = (Boolean) task.getResult();
                AbstractC19911312oe abstractC19911312oe = this.a;
                Intrinsics.checkNotNull(bool);
                abstractC19911312oe.LJIIL(context, bool.booleanValue());
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void tryShowLikeDialog(Context context) {
        if (this.LIZ) {
            this.LIZ = false;
            Task.delay(300L).continueWith(new AContinuationS306S0200000_20(this, context, 1), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS319S0200000_40(this, context, 7), Task.UI_THREAD_EXECUTOR);
        } else {
            C19911512og.LIZ.getClass();
            C19911512og.LIZIZ("conditions not met or not return from 「thumbs-up」list", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogController
    public final void enterLikeList(int i) {
        int iIntValue;
        try {
            Integer newLikeNum = C01Z8.LIZIZ.LIZ.getLikePraiseDialogInfo().getNewLikeNum();
            Intrinsics.checkNotNullExpressionValue(newLikeNum, "getNewLikeNum(...)");
            iIntValue = newLikeNum.intValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra.abs52", "enlikli", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            iIntValue = 3;
        }
        if (i >= iIntValue) {
            this.LIZ = true;
            C19911512og.LIZ.getClass();
            C19911512og.LIZ("into the 「thumbs-up」list,Condition is met like num " + i + " minLikeNum " + iIntValue, false);
            return;
        }
        C19911512og.LIZ.getClass();
        C19911512og.LIZ("into the 「thumbs-up」list,But conditions not met like num " + i + " minLikeNum " + iIntValue, false);
    }

    public final void LJIIL(Context context, boolean z) {
        if (z) {
            if (((Boolean) UgPraiseNewStyleDialogExp.LIZ.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(context);
                new C0X57(context, this).LIZ();
            } else {
                Intrinsics.checkNotNull(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PraiseGuideDialog(context, true, this));
            }
        }
    }
}
