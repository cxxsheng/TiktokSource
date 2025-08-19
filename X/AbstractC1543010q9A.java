package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1543010q9A extends AbstractC1516870pT0 {
    public final C1543000q99 LIZ;

    public AbstractC1543010q9A(C1543000q99 c1543000q99) throws JSONException {
        String str;
        JSONObject jSONObjectLIZ;
        JSONObject jSONObjectLIZ2;
        this.LIZ = c1543000q99;
        String str2 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) c1543000q99.LJIILJJIL);
        str2 = str2 == null ? "init" : str2;
        if (str2.length() > 0) {
            put("curr_state", str2);
        }
        String str3 = c1543000q99.LJJIFFI;
        if (str3.length() > 0) {
            put("loader_strategy", str3);
        }
        String str4 = c1543000q99.LJJ;
        if (str4.length() > 0) {
            put("session_id", str4);
        }
        String str5 = c1543000q99.LJJI;
        if (str5.length() > 0) {
            put("origin_url", str5);
        }
        String str6 = c1543000q99.LJJII;
        if (str6 != null && str6.length() > 0) {
            put(Scene.SCENE_SERVICE, str6);
        }
        List<String> list = c1543000q99.LJIILJJIL;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("_");
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "session.loadStatusList.f…_\")\n        }).toString()");
        if (string.length() > 0) {
            put("all_states", string);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) this.LIZ.LJJI, (CharSequence) "://lynxview", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) this.LIZ.LJJI, (CharSequence) "://lynx_page", false, 2, (Object) null)) {
            str = "web";
        } else {
            str = "lynx";
        }
        if (str.length() > 0) {
            put("kit_type", str);
        }
        Object obj = this.LIZ.LIZLLL;
        InterfaceC1543250q9Y interfaceC1543250q9Y = (InterfaceC1543250q9Y) (obj instanceof InterfaceC1543250q9Y ? obj : null);
        if (interfaceC1543250q9Y != null && (jSONObjectLIZ2 = interfaceC1543250q9Y.LIZ()) != null) {
            C402501ae.LIZ(jSONObjectLIZ2, this);
        }
        ISchemaModel iSchemaModel = this.LIZ.LJ;
        InterfaceC1543250q9Y interfaceC1543250q9Y2 = (InterfaceC1543250q9Y) (iSchemaModel instanceof InterfaceC1543250q9Y ? iSchemaModel : null);
        if (interfaceC1543250q9Y2 != null && (jSONObjectLIZ = interfaceC1543250q9Y2.LIZ()) != null) {
            C402501ae.LIZ(jSONObjectLIZ, this);
        }
        HashMap map = new HashMap();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.putCommonParams(map, false);
        }
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                put((String) entry.getKey(), entry.getValue());
            }
        }
    }
}
