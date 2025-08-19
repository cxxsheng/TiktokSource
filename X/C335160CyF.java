package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335160CyF extends PdpSchemaParam {
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public Boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public Integer LJIJJ;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ() {
        this.LIZLLL = LIZJ().optString("enter_from", null);
        this.LJ = LIZJ().optString("enter_method", null);
        this.LJIIIZ = LIZJ().optString("domain_params", null);
        this.LJI = LIZJ().optString("source_method", null);
        this.LJFF = LIZJ().optString("ecom_group_type", null);
        this.LJII = LIZJ().optString("share_content", null);
        this.LJIIIIZZ = LIZJ().optString("share_object", null);
        this.LJIIJ = LIZJ().optString("module_label", null);
        this.LJIIJJI = Boolean.valueOf(C337620D5h.LJIIJJI(LIZJ().optString("from_video", null), false));
        this.LJIIL = LIZJ().optString("carrier_source", null);
        this.LJIILIIL = LIZJ().optString("ecom_entrance_form", null);
        this.LJIILJJIL = LIZJ().optString("product_source_page", null);
        this.LJIILL = LIZJ().optString("ecom_scene_id", null);
        this.LJIILLIIL = Integer.valueOf(LIZJ().optInt("toutiao_app_id", 0));
        this.LJIIZILJ = LIZJ().optString("header_config", null);
        this.LJIJ = LIZJ().optString("card_type", null);
        this.LJIJI = LIZJ().optString("channel_id", null);
        this.LJIJJ = Integer.valueOf(LIZJ().optInt("channel_type", 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335160CyF(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "chain_info";
        this.LJIIJJI = Boolean.FALSE;
        this.LJIILLIIL = 0;
    }
}
