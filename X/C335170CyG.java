package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import com.bytedance.android.shopping.api.anchorv3.ECUIParamKt;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335170CyG extends PdpSchemaParam {
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public WireFrameSchemaInfo LJIIIIZZ;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ() {
        String strOptString = LIZJ().optString("product_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.LIZLLL = strOptString;
        String strOptString2 = LIZJ().optString("promotion_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.LJ = strOptString2;
        this.LJFF = LIZJ().optString("cover_img");
        this.LJI = LIZJ().optString("cover_img_uri");
        this.LJII = LIZJ().optString("shop_id");
        String strOptString3 = LIZJ().optString("product_pre_info");
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() <= 0) {
            strOptString3 = null;
        }
        this.LJIIIIZZ = (WireFrameSchemaInfo) ECUIParamKt.toObjectOrNull(strOptString3, WireFrameSchemaInfo.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335170CyG(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "product_info";
        this.LIZLLL = "";
        this.LJ = "";
    }
}
