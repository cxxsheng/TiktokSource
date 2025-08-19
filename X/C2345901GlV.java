package X;

import android.content.Context;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345901GlV extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("Log");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        final String strOptString;
        final AbsBaseParams absBaseParams;
        JSONObject jSONObject2 = jSONObject;
        final Map<String, String> map = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("event");
        } else {
            strOptString = null;
        }
        if (strOptString != null && strOptString.length() != 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                map = StringExtensionsKt.toMap(jSONObjectOptJSONObject);
            }
            final String strOptString2 = jSONObject2.optString("btm_id");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() == 0) {
                this.LIZ.LIZ("btm_id is null");
            }
            if ((obj instanceof AbsBaseParams) && (absBaseParams = (AbsBaseParams) obj) != null) {
                AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OJQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C622230OLy c622230OLy = new C622230OLy(strOptString, absBaseParams);
                        c622230OLy.LIZLLL(map);
                        c622230OLy.LJII(strOptString2);
                    }
                });
            } else {
                AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OIz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(strOptString2, strOptString) { // from class: X.0OIy
                            {
                                super(str);
                                LIZLLL("page_name", "live_list");
                                LIZLLL("source_page", C622130OLo.LJIILLIIL());
                                LIZLLL("ecom_entrance_form", "live_list_card");
                                LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                                LIZLLL("group_id", C622130OLo.LJIIJJI("group_id"));
                                LIZLLL("carrier_source", C622130OLo.LJFF());
                                LIZLLL("source_method", C622130OLo.LJI());
                                LIZLLL("enter_from_merge", C622130OLo.LJFF());
                                LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
                                LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
                                Intrinsics.checkNotNull(str);
                                if (str.length() > 0) {
                                    LIZLLL("btm_id", str);
                                }
                            }
                        };
                        abstractC621950OKw.LJ(map);
                        abstractC621950OKw.LJII();
                    }
                });
            }
            if (interfaceC2346711Gmo != null) {
                interfaceC2346711Gmo.onSuccess();
                return;
            }
            return;
        }
        if (interfaceC2346711Gmo == null) {
            return;
        }
        interfaceC2346711Gmo.onFail(0, "event name is null");
    }
}
