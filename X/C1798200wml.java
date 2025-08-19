package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import org.json.JSONObject;

/* renamed from: X.0wml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798200wml {
    public volatile long LIZ;
    public volatile long LIZIZ;
    public volatile long LIZJ;
    public final String LIZLLL;

    public C1798200wml(JSONObject jSONObject) {
        this.LIZ = 150000L;
        this.LIZIZ = 23151L;
        this.LIZJ = PageSessionHandleDelay.DEFAULT;
        this.LIZLLL = C496360JRv.LJIJJLI(R.string.__res_0x7f115892).toString();
        if (jSONObject == null) {
            return;
        }
        long jOptLong = jSONObject.optLong("task_polling_period", 150L);
        this.LIZ = jOptLong * 1000;
        this.LIZJ = Math.max(jSONObject.optLong("delay_interval", jOptLong) * 1000, 0L);
        this.LIZIZ = jSONObject.optLong("faq_item_id", 23151L);
        String strOptString = jSONObject.optString("tips_for_anti_addiction");
        this.LIZLLL = strOptString;
        if (TextUtils.isEmpty(strOptString.trim())) {
            this.LIZLLL = C496360JRv.LJIJJLI(R.string.__res_0x7f115892).toString();
        }
    }
}
