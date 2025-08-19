package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528620KhV {
    public static final void LIZ(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", model.getEditModel().getEditContextModel().getCreationId());
            if (result instanceof C502410JgK) {
                jSONObject.put("status", "success");
            } else if (result instanceof C520050KKy) {
                jSONObject.put("status", "failed");
                Pair pairLIZ = AutoRetryMob.LIZ((C520050KKy) result);
                int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
                String str = (String) pairLIZ.getSecond();
                jSONObject.put("error_code", iIntValue);
                jSONObject.put("error_desc", str);
            } else if (result instanceof C519560KJb) {
                jSONObject.put("status", "cancel");
            } else {
                throw new NoWhenBranchMatchedException();
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            C545560LLb.LIZJ.LJIIJ(O.C("collectPublishMsgFroDraftFeedback: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            draftServiceOld.LJIJJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.pub38", "col1pubmsfro2drfee", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
