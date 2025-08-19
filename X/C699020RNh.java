package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699020RNh implements InterfaceC700170RRs, C0ROB {
    public final ShortVideoContext a;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public C699020RNh(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.LIZ(session);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) throws JSONException {
        EditReportModel editReportModel;
        String activityExtraJson;
        JSONObject jSONObject;
        String strLIZJ;
        if (i == 12288 && (editReportModel = this.a.getEditReportModel()) != null && (activityExtraJson = editReportModel.getActivityExtraJson()) != null) {
            try {
                ConcurrentHashMap<String, Object> concurrentHashMapLIZ = C01ZR.LIZ(activityExtraJson);
                if (concurrentHashMapLIZ == null) {
                    return;
                }
                Object obj = concurrentHashMapLIZ.get("gq_activity");
                if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null && jSONObject.has("target_face_count")) {
                    jSONObject.put("face_count", String.valueOf(i2));
                    concurrentHashMapLIZ.put("gq_activity", jSONObject);
                    EditReportModel editReportModel2 = this.a.getEditReportModel();
                    if (editReportModel2 == null || (strLIZJ = C01ZR.LIZJ(concurrentHashMapLIZ)) == null) {
                        return;
                    }
                    editReportModel2.setActivityExtraJson(strLIZJ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.fac12", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJII(C418520GMl.LIZIZ, "FaceStickerHandler", e.getStackTrace().toString());
            }
        }
    }
}
