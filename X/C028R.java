package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.028R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028R {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, Object> LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C028R() {
        this((String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (Map) (0 == true ? 1 : 0), 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C028R)) {
            return false;
        }
        C028R c028r = (C028R) obj;
        return Intrinsics.areEqual(this.LIZ, c028r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c028r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c028r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c028r.LIZLLL) && Intrinsics.areEqual(this.LJ, c028r.LJ) && Intrinsics.areEqual(this.LJFF, c028r.LJFF) && Intrinsics.areEqual(this.LJI, c028r.LJI) && Intrinsics.areEqual(this.LJII, c028r.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, Object> map = this.LJII;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRouterEvent(path=");
        sb.append(this.LIZ);
        sb.append(", host=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", result=");
        sb.append(this.LIZLLL);
        sb.append(", error=");
        sb.append(this.LJ);
        sb.append(", mall_schema=");
        sb.append(this.LJFF);
        sb.append(", auto_half_page=");
        sb.append(this.LJI);
        sb.append(", extraReportParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        new Object() { // from class: X.028S
        };
    }

    public final void LIZ() throws JSONException {
        Set<String> setKeySet;
        Unit unit;
        String str = "";
        try {
            String str2 = this.LIZJ;
            if (str2 != null) {
                Uri uri = Uri.parse(str2);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "gd_label");
                if (strLJFF != null) {
                    str = strLJFF;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ro.mal37", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZ);
        jSONObject.putOpt("schema", this.LIZJ);
        jSONObject.putOpt("result", this.LIZLLL);
        jSONObject.putOpt("error", this.LJ);
        jSONObject.putOpt("host", this.LIZIZ);
        jSONObject.putOpt("gd_label", str);
        jSONObject.putOpt("mall_schema", this.LJFF);
        jSONObject.putOpt("auto_half_page", this.LJI);
        Map<String, Object> map = this.LJII;
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (String str3 : setKeySet) {
                jSONObject.putOpt(str3, this.LJII.get(str3));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_mall_open_schema", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router.MallRouterEvent", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router.MallRouterEvent", "report", "()V", "0");
    }

    public C028R(String path, String host, String str, String result, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = path;
        this.LIZIZ = host;
        this.LIZJ = str;
        this.LIZLLL = result;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = map;
    }

    public /* synthetic */ C028R(String str, String str2, String str3, String str4, String str5, String str6, Map map, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? "empty" : str4, (String) null, (i & 32) != 0 ? "" : str5, (i & 64) == 0 ? str6 : "", (Map<String, ? extends Object>) ((i & 128) == 0 ? map : null));
    }
}
