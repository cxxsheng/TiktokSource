package X;

import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DRA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRA extends C0O4A {
    public final JSONObject LJ;
    public final JSONObject LJFF;
    public final List<String> LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    public C0DRA() {
        super("commerce_api_feedback");
        this.LJ = new JSONObject();
        this.LJFF = new JSONObject();
        this.LJI = new ArrayList();
    }

    @Override // X.C0O4A
    public final void LJ() {
        String strValueOf = String.valueOf(this.LJII);
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("status_code", strValueOf, c0dpf);
        LIZJ("http_status_code", "null", c0dpf);
        LIZJ("type", this.LJIIIZ, c0dpf);
        LIZJ("api_path", this.LJIIIIZZ, c0dpf);
        LIZJ("lost_keys", CollectionsKt___CollectionsKt.joinToString$default(this.LJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), c0dpf);
    }

    public final void LJIIIIZZ() throws JSONException {
        this.LJ.put("lost_keys", CollectionsKt___CollectionsKt.joinToString$default(this.LJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        MonitorUtils.monitorEvent("goods_api_feedback", this.LJ, this.LJFF, null);
        LJI();
    }
}
