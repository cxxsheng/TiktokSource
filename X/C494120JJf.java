package X;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494120JJf extends AbstractC494130JJg {
    public boolean h;
    public boolean i;

    @Override // X.AbstractC494130JJg
    public final boolean LIZJ() {
        return this.h;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LIZLLL() {
        return this.h;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJ() {
        return this.i;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJFF() {
        if (this.e.size() >= 50) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC494130JJg
    public final void LJIIIIZZ(JSONArray ja) {
        Intrinsics.checkNotNullParameter(ja, "ja");
        String string = ja.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ja.toString()");
        LJII(string);
    }

    @Override // X.AbstractC494130JJg
    public final void LJI(IAppInfo appInfo) {
        String strOptString;
        JSONObject inspect;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (schemeInfo != null && (inspect = schemeInfo.getInspect()) != null) {
            strOptString = inspect.optString("timeline_server_url");
        } else {
            strOptString = null;
        }
        boolean z = !(!TextUtils.isEmpty(strOptString));
        this.h = z;
        if (!z) {
            this.d.post(new RunnableC494170JJk(this));
        } else {
            LIZIZ();
        }
    }

    @Override // X.AbstractC494130JJg
    public final void LJII(String content) throws JSONException {
        Intrinsics.checkNotNullParameter(content, "content");
        BdpAppContext bdpAppContext = this.a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("points", content);
            jSONObject.put("unique_id", this.b);
            jSONObject.put("index", this.c.getAndIncrement());
            jSONObject.put("cpu_time", SystemClock.elapsedRealtime());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.sal2", "pac1d", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(C494120JJf.class.getName(), "", e);
        }
        C486640Ivz.LIZJ(bdpAppContext, null, null, "mp_load_timeline", 0, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C494120JJf(BdpAppContext appContext, Looper looper) {
        super(appContext, looper);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.h = true;
    }
}
