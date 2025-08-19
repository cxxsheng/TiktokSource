package X;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567850qnE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JsMsg msg, JSONObject res, int i, Context context, C1558430qY2 c1558430qY2) {
        boolean z;
        int iHashCode;
        String componentId;
        String componentId2;
        C1568730qoe c1568730qoe;
        String slotName;
        C1673830tYA<C1573140qvl> c1673830tYA;
        LokiComponentData lokiComponentDataLJIIIZ;
        LokiComponentData lokiComponentDataLJIIIZ2;
        C1567870qnG c1567870qnG;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z2 = false;
        if (c1558430qY2 != null && (c1567870qnG = c1558430qY2.LIZIZ) != null && c1567870qnG.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1567870qnG c1567870qnG2 = c1558430qY2.LIZIZ;
            InterfaceC21510018zv interfaceC21510018zv = c1558430qY2.LIZJ;
            String str = null;
            if (interfaceC21510018zv != null && (lokiComponentDataLJIIIZ2 = interfaceC21510018zv.LJIIIZ()) != null) {
                componentId = lokiComponentDataLJIIIZ2.getComponentId();
            } else {
                componentId = null;
            }
            if (!CollectionsKt___CollectionsKt.contains((Set) c1567870qnG2.LIZIZ.getValue(), componentId)) {
                Set<String> set = C1567820qnB.g;
                InterfaceC21510018zv interfaceC21510018zv2 = c1558430qY2.LIZJ;
                if (interfaceC21510018zv2 != null && (lokiComponentDataLJIIIZ = interfaceC21510018zv2.LJIIIZ()) != null) {
                    componentId2 = lokiComponentDataLJIIIZ.getComponentId();
                } else {
                    componentId2 = null;
                }
                if (C1567730qn2.LIZIZ(componentId2)) {
                    C1567820qnB c1567820qnBLIZ = C1567730qn2.LIZ(c1558430qY2.LIZ);
                    if (c1567820qnBLIZ != null && (c1673830tYA = c1567820qnBLIZ.f) != null) {
                        c1673830tYA.setValue(new C1573140qvl(msg.params, null));
                    }
                    res.put("code", 1);
                    return;
                }
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1558430qY2.LIZ, null, true);
                if (viewModelProviderLIZ != null) {
                    c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class);
                } else {
                    c1568730qoe = null;
                }
                JSONObject jSONObject = msg.params;
                if (jSONObject == null) {
                    res.put("code", -1);
                    res.put("msg", "params is null");
                    return;
                }
                int iOptInt = jSONObject.optInt("status", 0);
                String strOptString = msg.params.optString("fail_reason", "");
                InterfaceC21510018zv interfaceC21510018zv3 = c1558430qY2.LIZJ;
                if (interfaceC21510018zv3 == null) {
                    return;
                }
                LokiLayoutParams layout = interfaceC21510018zv3.LJIIIZ().getLayout();
                if (layout != null) {
                    slotName = layout.getSlotName();
                } else {
                    slotName = null;
                }
                AbstractC917010ZrU abstractC917010ZrULIZ = C917000ZrT.LIZ(slotName);
                if (c1568730qoe == null) {
                    res.put("code", -1);
                    res.put("msg", "vm is null");
                    return;
                }
                if (abstractC917010ZrULIZ == null) {
                    res.put("code", -1);
                    res.put("msg", "slot does not exist");
                    return;
                }
                C1673830tYA<C1574490qxw> c1673830tYA2 = c1568730qoe.a;
                if (iOptInt == 1) {
                    z2 = true;
                }
                String componentId3 = interfaceC21510018zv3.LJIIIZ().getComponentId();
                if (!StringsKt__StringsKt.isBlank(strOptString)) {
                    str = strOptString;
                }
                c1673830tYA2.setValue(new C1574490qxw(z2, componentId3, abstractC917010ZrULIZ, str));
                res.put("code", 1);
                return;
            }
        }
        if (!msg.params.has("status")) {
            return;
        }
        int iOptInt2 = msg.params.optInt("from", 1);
        int iOptInt3 = msg.params.optInt("type", C1566440qkx.h);
        String strOptString2 = msg.params.optString("form_type", "");
        boolean zOptBoolean = msg.params.optBoolean("enable_card_click", false);
        boolean zOptBoolean2 = msg.params.optBoolean("disable_close_btn", false);
        C1567880qnH c1567880qnH = new C1567880qnH(JSONObjectProtectorUtils.getInt(msg.params, "status"), iOptInt2, iOptInt3, zOptBoolean);
        c1567880qnH.LJ = i;
        if (context != null) {
            iHashCode = context.hashCode();
        } else {
            iHashCode = 0;
        }
        c1567880qnH.LJFF = iHashCode;
        c1567880qnH.LJI = zOptBoolean2;
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0) {
            c1567880qnH.LIZLLL = strOptString2;
        }
        EventBusWrapper.post(c1567880qnH);
        res.put("code", 1);
    }
}
