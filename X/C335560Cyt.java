package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335560Cyt extends PdpSchemaParam {
    public final String LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public final boolean LJFF;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        JSONObject jSONObject = this.LJ;
        if (jSONObject != null) {
            return jSONObject.optString("creative_id");
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335560Cyt(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "custom_params";
        JSONObject jSONObject = this.LJ;
        boolean z = false;
        if (jSONObject != null && jSONObject.optInt("is_luban") == 1) {
            z = true;
        }
        this.LJFF = z;
    }
}
