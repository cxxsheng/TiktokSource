package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797840VBj {
    public static final /* synthetic */ int LJFF = 0;
    public long LIZ;
    public long LIZIZ;
    public String LIZJ = "";
    public JSONObject LIZLLL = new JSONObject();
    public boolean LJ;

    public final void LIZ(Step step) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(step, "step");
        if (this.LJ) {
            String strLIZIZ = C795680V3b.LIZIZ(step);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append("_duration");
            this.LIZLLL.put(StringBuilderCache.release(sb), System.currentTimeMillis() - this.LIZIZ);
            this.LIZIZ = 0L;
            if (TextUtils.isEmpty(this.LIZJ)) {
                str = "";
            } else {
                str = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str);
            sb2.append(strLIZIZ);
            this.LIZJ = StringBuilderCache.release(sb2);
        }
    }

    public final void LIZIZ(String str, String str2, Step step, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (!this.LJ) {
            return;
        }
        LIZ(step);
        JSONObject jSONObject = this.LIZLLL;
        if (str == null) {
            str = "";
        }
        jSONObject.put("enter_from", str);
        JSONObject jSONObject2 = this.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject2.put("enter_method", str2);
        this.LIZLLL.put("total_duration", System.currentTimeMillis() - this.LIZ);
        this.LIZLLL.put("through_page", this.LIZJ);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.LIZLLL.put(entry.getKey(), entry.getValue());
            }
        }
        C795680V3b.LIZ("login_show_monitor", this.LIZLLL);
        this.LJ = false;
    }
}
