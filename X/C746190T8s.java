package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostStage;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746190T8s {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0TpL] */
    @JvmStatic
    public static final C762800TpL LIZ(final VideoPublishEditModel model, CommercePostStage stage) {
        String taskId;
        String id;
        Mission mission;
        String type;
        Mission mission2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (stage == CommercePostStage.PUBLISH_START) {
            HashMap<String, String> map = new HashMap<>();
            CommerceModel commerceModel = model.getCommerceModel();
            if (commerceModel != null) {
                taskId = commerceModel.getTaskId();
            } else {
                taskId = null;
            }
            CommerceModel commerceModel2 = model.getCommerceModel();
            String str = "";
            if (commerceModel2 == null || (mission2 = commerceModel2.getMission()) == null || (id = mission2.getId()) == null) {
                id = "";
            }
            CommerceModel commerceModel3 = model.getCommerceModel();
            if (commerceModel3 != null && (mission = commerceModel3.getMission()) != null && (type = mission.getType()) != null) {
                str = type;
            }
            if (!TextUtils.isEmpty(taskId)) {
                map.put("mission_id", id);
                map.put("mission_type", str);
                ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
                if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                    iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.checkCommercePostParams(map);
                }
            }
        }
        return new InterfaceC762820TpN() { // from class: X.0TpL
            /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[PHI: r1
              0x0110: PHI (r1v8 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>) = 
              (r1v7 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
              (r1v7 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
              (r1v10 java.util.List<com.ss.android.ugc.aweme.shortvideo.AVChallenge>)
             binds: [B:46:0x00f0, B:51:0x0102, B:54:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
            @Override // X.InterfaceC762820TpN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<X.C199G> LIZ() {
                /*
                    Method dump skipped, instructions count: 535
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C762800TpL.LIZ():java.util.List");
            }
        };
    }
}
