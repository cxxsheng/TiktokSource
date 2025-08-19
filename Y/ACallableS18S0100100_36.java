package Y;

import X.AbstractC1866010yY8;
import X.C1858460yLx;
import X.C1866710yZG;
import X.C20433614qh;
import com.bytedance.ies.im.core.client.LiveConsultBoxModelImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ACallableS18S0100100_36 implements Callable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS18S0100100_36 aCallableS18S0100100_36) {
        LiveConsultBoxModelImpl liveConsultBoxModelImplLIZ = C1858460yLx.LIZ();
        String uid = String.valueOf(aCallableS18S0100100_36.j1);
        liveConsultBoxModelImplLIZ.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        ((ISimpleCallback) aCallableS18S0100100_36.l0).callback(Integer.valueOf((int) C20433614qh.LJIILL().LL(uid)));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS18S0100100_36 aCallableS18S0100100_36) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("page_type", "im").put("enter_from", ((AbstractC1866010yY8) aCallableS18S0100100_36.l0).CV()).put("duration", (int) aCallableS18S0100100_36.j1);
        AbstractC1866010yY8 abstractC1866010yY8 = (AbstractC1866010yY8) aCallableS18S0100100_36.l0;
        String strUV = abstractC1866010yY8.uV();
        if (strUV != null) {
            jSONObjectPut.put("chat_type", strUV);
        }
        String strZV = abstractC1866010yY8.zV();
        if (strZV != null) {
            jSONObjectPut.put("group_create_type", strZV);
        }
        String strXV = abstractC1866010yY8.xV();
        if (strXV != null) {
            jSONObjectPut.put("group_category", strXV);
        }
        String strAV = abstractC1866010yY8.AV();
        if (strAV != null) {
            jSONObjectPut.put("group_create_type_new", strAV);
        }
        String strEV = abstractC1866010yY8.EV();
        if (strEV != null) {
            jSONObjectPut.put("con_session_id", strEV);
        }
        String strVV = abstractC1866010yY8.vV();
        if (strVV != null) {
            jSONObjectPut.put("conversation_id", strVV);
        }
        String strWV = abstractC1866010yY8.wV();
        if (strWV != null) {
            jSONObjectPut.put("conversation_short_id", strWV);
        }
        String strFV = abstractC1866010yY8.FV();
        if (strFV != null) {
            jSONObjectPut.put("share_id", strFV);
        }
        C1866710yZG.LJI("stay_time", jSONObjectPut);
        return Unit.INSTANCE;
    }

    public ACallableS18S0100100_36(long j, Object obj, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = obj;
    }
}
