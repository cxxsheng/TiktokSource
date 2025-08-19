package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickResult;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC651102Ze<V> implements Callable {
    public final /* synthetic */ DoubleClickResult a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Aweme d;

    public CallableC651102Ze(Aweme aweme, DoubleClickResult doubleClickResult, String str, String str2) {
        this.a = doubleClickResult;
        this.b = str;
        this.c = str2;
        this.d = aweme;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        int i;
        String aid;
        JSONObject jSONObject = new JSONObject();
        if (this.a == DoubleClickResult.Success) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("status", i);
        jSONObject.put("enter_from", this.b);
        jSONObject.put("error_msg", this.a.getResult());
        String str = this.c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("activity_id", str);
        Aweme aweme = this.d;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        jSONObject.put("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("digg_alienation_double", jSONObject, "com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggHelper", "com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggHelper$monitorDoubleClickShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
