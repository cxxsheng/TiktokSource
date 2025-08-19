package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347620DdF extends AbstractC347610DdE {
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    @Override // X.AbstractC347600DdD
    public final String LIZ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC347610DdE
    public final Unit LIZLLL(JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        String str = this.LJ;
        JSONObject jSONObjectOptJSONObject = json.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String str2 = this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logId", this.LJFF);
        jSONObject.putOpt("detailUrl", this.LJI);
        jSONObject.putOpt("orderUrl", this.LJII);
        jSONObject.putOpt("jumpDestination", this.LJIIIIZZ);
        jSONObject.putOpt("eventParams", this.LJIIIZ);
        jSONObjectOptJSONObject.putOpt(str2, jSONObject);
        json.put(str, jSONObjectOptJSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C347620DdF(String originPath, String promotionId, String logId, String str, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        try {
            String path = Uri.parse(originPath).getPath();
            String str6 = path == null ? originPath : path;
            Result.m1866constructorimpl(str6);
            str5 = str6;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.mo.ecn9", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            str5 = objCreateFailure;
        }
        super(Result.m1872isFailureimpl(str5) ? originPath : str5);
        this.LJ = promotionId;
        this.LJFF = logId;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = "a1128.b3295";
    }
}
