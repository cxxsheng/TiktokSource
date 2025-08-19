package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0gk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181530gk8 {
    public final C1181640gkJ LIZ = new C1181640gkJ();

    public final void LIZ(int i, SearchResultParam searchResultParam) {
        Object objCreateFailure;
        String fromGid;
        if (C1178790gfi.LIZJ(searchResultParam) && i == 0 && searchResultParam != null) {
            try {
                String str = this.LIZ.p;
                if (str == null) {
                    str = "{}";
                }
                JSONObject jSONObject = new JSONObject(str);
                SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
                if (searchEnterParam != null) {
                    fromGid = searchEnterParam.getFromGid();
                } else {
                    fromGid = null;
                }
                jSONObject.put("productId", fromGid);
                this.LIZ.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.opt.sea403", "exapsec4flo6", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
