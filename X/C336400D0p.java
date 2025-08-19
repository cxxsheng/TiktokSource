package X;

import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.model.sku.SkuSchemaCategory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336400D0p {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;

    static {
        StringBuilder sb = StringBuilderCache.get();
        SkuSchemaCategory skuSchemaCategory = SkuSchemaCategory.KEY_BIZ_CONTEXT;
        sb.append(skuSchemaCategory.getValue());
        sb.append(".scene_type");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(skuSchemaCategory.getValue());
        sb2.append(".sku_id");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        SkuSchemaCategory skuSchemaCategory2 = SkuSchemaCategory.KEY_CLIENT_PARAMS;
        sb3.append(skuSchemaCategory2.getValue());
        sb3.append(".height_percent");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(skuSchemaCategory2.getValue());
        sb4.append(".sku_session_id");
        LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(skuSchemaCategory2.getValue());
        sb5.append(".mask_alpha");
        LJ = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(skuSchemaCategory2.getValue());
        sb6.append(".disable_server_specs_default_select");
        LJFF = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(skuSchemaCategory2.getValue());
        sb7.append(".default_spec_id");
        LJI = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(skuSchemaCategory2.getValue());
        sb8.append(".default_count");
        LJII = StringBuilderCache.release(sb8);
    }

    public static void LIZ(InterfaceC349760Dgh interfaceC349760Dgh, AnchorV4VM anchorV4VM) {
        String[] selectSkuKeys;
        String strLJIJJ;
        boolean z;
        float f;
        String str;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        SkuRestoreState skuRestoreState;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (interfaceC349760Dgh != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC349760Dgh.replaceOrAppendParam("sku_session_id", string);
            if (!Intrinsics.areEqual(interfaceC349760Dgh.getQueryParam("scene_type"), "105") || ((skuRestoreState = anchorV4VM.k) != null && skuRestoreState.allSelected())) {
                SkuRestoreState skuRestoreState2 = anchorV4VM.k;
                if (skuRestoreState2 != null) {
                    interfaceC349760Dgh.replaceOrAppendParam("combo_num", String.valueOf(skuRestoreState2.getProductCount()));
                }
                SkuRestoreState skuRestoreState3 = anchorV4VM.k;
                if (skuRestoreState3 != null && (selectSkuKeys = skuRestoreState3.getSelectSkuKeys()) != null && (strLJIJJ = C337620D5h.LJIJJ(selectSkuKeys)) != null) {
                    interfaceC349760Dgh.replaceOrAppendParam("default_spec_id", strLJIJJ);
                }
            }
            if (anchorV4VM.k != null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC349760Dgh.replaceOrAppendParam("disable_server_specs_default_select", String.valueOf(z));
            if (anchorV4VM.pl1().LJFF || ((anchorV4Param = anchorV4VM.e) != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFullMode())) {
                f = 0.5f;
            } else {
                f = 0.0f;
            }
            interfaceC349760Dgh.replaceOrAppendParam("mask_alpha", String.valueOf(f));
            if (C335980CzZ.LIZIZ(anchorV4VM)) {
                interfaceC349760Dgh.replaceOrAppendParam("height_percent", String.valueOf(anchorV4VM.rl1()));
            }
            if (anchorV4VM.pl1().LJFF) {
                str = "full_screen";
            } else {
                str = "half_screen";
            }
            interfaceC349760Dgh.putValueInSkuLogData("page_type", str);
        }
    }
}
