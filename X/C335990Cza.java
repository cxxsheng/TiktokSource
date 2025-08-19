package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335990Cza extends ActionRateListener {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Function0<Unit> LJIIIZ;

    public final void LJIIIIZZ(int i, String statusMsg) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LJIIIZ(i, statusMsg, this.LJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335990Cza(String page, String action, Function0<Unit> fullFill) {
        super(page, action, fullFill);
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LJIIIZ = fullFill;
    }

    public final void LJIIIZ(int i, String str, JSONObject jSONObject) throws JSONException {
        String str2 = str;
        if (str2.length() == 0 && i == -1) {
            str2 = "接口请求失败";
        } else if (str2.length() == 0 && i == -2) {
            str2 = "schema为空";
        } else if (str2.length() == 0 && i == -3) {
            str2 = "法务检查失败";
        }
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str3 = this.LIZ;
        String str4 = this.LIZIZ;
        Integer numValueOf = Integer.valueOf(i);
        JSONObject jSONObject2 = this.LJFF;
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIJJI(this, str3, str4, numValueOf, str2, jSONObject, jSONObject2);
        this.LJIIIZ.invoke();
    }

    public final void LJIIJ(int i, String statusMsg, Map<String, ? extends Object> map) {
        Unit unit;
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LJ);
        if (map != null) {
            try {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        jSONObjectLIZ.put(entry.getKey(), entry.getValue());
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.lis2.com233", "loerwex", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        LJIIIZ(i, statusMsg, jSONObjectLIZ);
    }
}
