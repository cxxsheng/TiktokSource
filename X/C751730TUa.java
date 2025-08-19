package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751730TUa extends C0GJT {
    @Override // X.C0GJT
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C0GJT
    public final void LIZJ(CreationData creationData, DraftRestorerFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751730TUa(C0GJR params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C0GJT
    public final void LIZIZ(CreationData creationData) {
        Intent intent;
        C0GJR c0gjr = this.LIZ;
        Context context = c0gjr.LIZ;
        AwemeDraft awemeDraft = c0gjr.LIZIZ;
        Intent intent2 = new Intent(context, (Class<?>) InfiniEditActivity.class);
        boolean z = context instanceof Activity;
        if (z) {
            if (((Activity) context).isFinishing()) {
                DraftMonitorLog.LJFF("contextInValid");
                return;
            }
        } else {
            intent2.addFlags(268435456);
        }
        if (creationData != null) {
            String stringExtra = null;
            if (CreationModelExperiment.LIZ()) {
                C761870Tnq c761870TnqLIZ = C761880Tnr.LIZ();
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                CreationModel creationModelLIZ = c761870TnqLIZ.LIZ(creationId, C717890Rz6.LIZ);
                creationModelLIZ.LIZIZ(InfiniComposer.class, null);
                creationModelLIZ.LIZIZ(CreationData.class, creationData);
                String creationId2 = creationData.getEditContextModel().getCreationId();
                if (creationId2 == null) {
                    creationId2 = C500380Jd3.LIZ();
                }
                intent2.putExtra("creation_model_creation_id", creationId2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                Lazy lazy = DraftMonitorLog.LJ;
                String strLJJIII = awemeDraft.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                DraftMonitorLog.LJFF(strLJJIII);
                if (!z) {
                    return;
                }
                ((Activity) context).overridePendingTransition(0, 0);
                return;
            }
            Lazy lazy2 = DraftMonitorLog.LJ;
            String strLJJIII2 = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
            DraftMonitorLog.LJFF(strLJJIII2);
            C0RZF c0rzfLIZ = C756900Tfp.LIZ();
            Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
            Intrinsics.checkNotNull(activityLIZIZ, "null cannot be cast to non-null type android.app.Activity");
            Activity activityLIZIZ2 = IMExtensionsKt.LIZIZ(context);
            if (activityLIZIZ2 != null && (intent = activityLIZIZ2.getIntent()) != null) {
                stringExtra = intent.getStringExtra("key_enter_edit_type");
            }
            c0rzfLIZ.LJIILLIIL(new C753190TZq(activityLIZIZ, creationData, null, null, stringExtra, true, 28));
            return;
        }
        DraftMonitorLog.LJFF("creationDataIsNull");
    }
}
