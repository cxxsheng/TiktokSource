package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ib5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473680Ib5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final JSONObject LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("taskId", this.LIZ);
        jSONObject.put("caseId", this.LIZIZ);
        jSONObject.put("executionId", this.LIZJ);
        jSONObject.put("mpCaseId", this.LIZLLL);
        jSONObject.put("startTime", this.LJ);
        jSONObject.put("result", this.LJFF);
        return jSONObject;
    }

    public C473680Ib5(String taskId, String caseId, String executionId, String mpCaseId, long j, JSONObject result) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(caseId, "caseId");
        Intrinsics.checkNotNullParameter(executionId, "executionId");
        Intrinsics.checkNotNullParameter(mpCaseId, "mpCaseId");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = taskId;
        this.LIZIZ = caseId;
        this.LIZJ = executionId;
        this.LIZLLL = mpCaseId;
        this.LJ = j;
        this.LJFF = result;
    }
}
