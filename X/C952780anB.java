package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0anB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952780anB {
    public transient String LIZ;

    @SerializedName("widget_list")
    public final JsonArray LIZIZ;
    public JSONArray LIZJ;

    public final void LIZ(String episodeId) {
        boolean z;
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        this.LIZ = episodeId;
        try {
            JsonArray jsonArray = this.LIZIZ;
            JSONArray jSONArray = null;
            if (jsonArray != null) {
                if (jsonArray.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    jSONArray = new JSONArray(jsonArray.toString());
                }
            }
            this.LIZJ = jSONArray;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.n.mo.epi3", "in", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
