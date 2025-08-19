package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PassThroughStruct;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335450Cyi extends PdpSchemaParam {
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public List<PassThroughStruct> LJFF;
    public final String LJI;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335450Cyi(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = new JSONObject();
        this.LIZLLL = new JSONObject();
        this.LJ = new JSONObject();
        this.LJFF = new ArrayList();
        this.LJI = "pass_through";
    }

    public final void LJ(String to, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(to, "to");
        if (str == null) {
            return;
        }
        JSONArray jSONArrayLIZIZ = LIZIZ();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(to);
        jSONObject.put("to", jSONArray);
        jSONObject.put("data", str);
        jSONArrayLIZIZ.put(jSONObject);
    }
}
