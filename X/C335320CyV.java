package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParamKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0CyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335320CyV extends PdpSchemaParam {
    public final String LIZJ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public Integer LJFF;
    public boolean LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public Boolean LJIIJJI;
    public Boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public JSONObject LJIILL;
    public Integer LJIILLIIL;
    public ECSceneTransitionData LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ() {
        boolean z;
        Integer numValueOf;
        if (LIZJ().optInt("full_mode", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LIZLLL = Boolean.valueOf(z);
        String str = null;
        this.LJIIJ = LIZJ().optString("live_window_room_id", null);
        this.LJ = Boolean.valueOf(C337620D5h.LJIIJJI(LIZJ().optString("small_window_mute", null), false));
        this.LJIIL = Boolean.valueOf(C337620D5h.LJIIJJI(LIZJ().optString("small_window_priority", null), true));
        this.LJIIJJI = Boolean.valueOf(C337620D5h.LJIIJJI(LIZJ().optString("disable_live_window", null), false));
        this.LJII = Integer.valueOf(C337620D5h.LJIILJJIL(LIZJ().optString("show_sku_panel"), 0));
        this.LJIIIIZZ = LIZJ().optString("mask_color", null);
        this.LJIIIZ = LIZJ().optString("clear_screen_upon", null);
        this.LJI = C337620D5h.LJIIJJI(LIZJ().optString("open_with_activity", null), false);
        this.LJIILIIL = LIZJ().optString("share_scene", null);
        this.LJIILJJIL = LIZJ().optString("sec_activity_info", null);
        String strOptString = LIZJ().optString("img_proportion", null);
        if (strOptString != null) {
            StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString);
        }
        this.LJIILL = C337620D5h.LJIJI(LIZJ().optString("ecom_share_track_params"));
        String strOptString2 = LIZJ().optString("height_percent");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString2);
        if (floatOrNull != null) {
            numValueOf = Integer.valueOf((int) floatOrNull.floatValue());
        } else {
            numValueOf = null;
        }
        this.LJIILLIIL = numValueOf;
        this.LJFF = Integer.valueOf(C337620D5h.LJIILJJIL(LIZJ().optString("panel_height"), 0));
        String strOptString3 = LIZJ().optString("scene_transition_data");
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() > 0) {
            str = strOptString3;
        }
        this.LJIIZILJ = (ECSceneTransitionData) ECUIParamKt.toObjectOrNull(str, ECSceneTransitionData.class);
        this.LJIJ = LIZJ().optString("fraction_listener_id");
        LIZJ().optString("page_state_listener_id");
        LIZJ().optString("page_state_listener_extra");
        this.LJIJI = LIZJ().optString("first_cid");
        LIZJ().optString("live_hot_sale_component");
        this.LJIJJ = LIZJ().optString("pdp_event_transparent_id");
        this.LJIJJLI = LIZJ().optString("preload_extra");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335320CyV(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "client_params";
        Boolean bool = Boolean.FALSE;
        this.LIZLLL = bool;
        this.LJ = bool;
        this.LJII = 0;
        this.LJIIJJI = bool;
        this.LJIIL = Boolean.TRUE;
    }
}
