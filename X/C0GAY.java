package X;

import com.bytedance.apm.ApmAgent;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GAY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GAY<V> implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d = "book_detail";

    public C0GAY(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        JSONObject jSONObject;
        if (this.a == 1) {
            jSONObject = new JSONObject();
            String str = this.b;
            String str2 = this.c;
            jSONObject.putOpt("url", str);
            jSONObject.putOpt("error_msg", str2);
        } else {
            jSONObject = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("enter_from", this.d);
        ApmAgent.monitorStatusAndEvent("learning_cover_load_monitor", this.a, jSONObject2, null, jSONObject);
        return Unit.INSTANCE;
    }
}
