package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0hR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208190hR8 extends C1207320hPj implements QModel {

    @SerializedName("raw_data")
    public String a;

    @SerializedName("feedback")
    public C1208140hR3 b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final C1208140hR3 LIZIZ() {
        if (this.b == null) {
            try {
                this.b = (C1208140hR3) C898070Z4w.LIZ.fromJson(this.a, C1208140hR3.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.ope3.mo.AiOperationModel", "getRawDataModel", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.b;
    }
}
