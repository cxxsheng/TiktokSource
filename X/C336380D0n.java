package X;

import android.view.View;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.sku.PassThroughAppendType;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336380D0n extends CommonActionHandler<C336420D0r> {
    public final AnchorV4VM a;

    public C336380D0n(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336420D0r> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CheckParamResult.Companion.normalResult(C0D10.LIZ(map));
    }

    public final C0D19 LIZ(String str, C336420D0r c336420D0r, View view) {
        C0D1J c0d1jLIZJ;
        C330710Cr4 c330710Cr4LIZ;
        C330710Cr4 c330710Cr4LIZ2;
        String strLIZIZ;
        float f;
        boolean z;
        String selectedSkuId;
        String strTakeIfNotEmpty;
        String[] selectSkuKeys;
        String str2;
        SkuRestoreState skuRestoreState;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        Map<String, Object> mapLIZJ;
        List<Map<String, Object>> listLIZIZ;
        List<String> list;
        IECSkuYataService skuYataService;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        Map<String, ? extends Object> mapLIZ = null;
        if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
            c0d1jLIZJ = skuYataService.LIZJ(str);
        } else {
            c0d1jLIZJ = null;
        }
        String str3 = "";
        if (c336420D0r != null && (listLIZIZ = c336420D0r.LIZIZ()) != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                Object obj = map.get("to");
                if ((obj instanceof List) && (list = (List) obj) != null) {
                    for (String str4 : list) {
                        if (c0d1jLIZJ != null) {
                            String string = ExtensionsKt.getString(map, "data", null);
                            if (string == null) {
                                string = "";
                            }
                            c0d1jLIZJ.LIZJ(PassThroughAppendType.MERGE.getValue(), str4, string);
                        }
                    }
                }
            }
        }
        if (c336420D0r != null && (mapLIZJ = c336420D0r.LIZJ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZJ.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Number) {
                    Number number = (Number) value;
                    if (number.intValue() == number.doubleValue()) {
                        value = Integer.valueOf(number.intValue());
                    }
                }
                if (c0d1jLIZJ != null) {
                    c0d1jLIZJ.LIZIZ(value, entry.getKey());
                }
            }
        }
        String str5 = C336400D0p.LIZ;
        AnchorV4VM anchorV4VM = this.a;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (c0d1jLIZJ != null) {
            if (C335980CzZ.LIZIZ(anchorV4VM)) {
                c0d1jLIZJ.LIZIZ(Integer.valueOf(anchorV4VM.rl1()), C336400D0p.LIZJ);
            }
            c0d1jLIZJ.LIZIZ(UUID.randomUUID().toString(), C336400D0p.LIZLLL);
            String str6 = C336400D0p.LJ;
            if (anchorV4VM.pl1().LJFF || ((anchorV4Param = anchorV4VM.e) != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFullMode())) {
                f = 0.5f;
            } else {
                f = 0.0f;
            }
            c0d1jLIZJ.LIZIZ(Float.valueOf(f), str6);
            String str7 = C336400D0p.LJFF;
            if (anchorV4VM.k != null) {
                z = true;
            } else {
                z = false;
            }
            c0d1jLIZJ.LIZIZ(Boolean.valueOf(z), str7);
            if (!Intrinsics.areEqual(c0d1jLIZJ.LJIIIZ(C336400D0p.LIZ), "105") || ((skuRestoreState = anchorV4VM.k) != null && skuRestoreState.allSelected())) {
                SkuRestoreState skuRestoreState2 = anchorV4VM.k;
                if (skuRestoreState2 != null && (selectSkuKeys = skuRestoreState2.getSelectSkuKeys()) != null && selectSkuKeys.length != 0) {
                    c0d1jLIZJ.LIZIZ(selectSkuKeys, C336400D0p.LJI);
                }
                SkuRestoreState skuRestoreState3 = anchorV4VM.k;
                if (skuRestoreState3 != null) {
                    c0d1jLIZJ.LIZIZ(Long.valueOf(skuRestoreState3.getProductCount()), C336400D0p.LJII);
                }
                SkuRestoreState skuRestoreState4 = anchorV4VM.k;
                if (skuRestoreState4 != null && (selectedSkuId = skuRestoreState4.getSelectedSkuId()) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(selectedSkuId)) != null) {
                    c0d1jLIZJ.LIZIZ(strTakeIfNotEmpty, C336400D0p.LIZIZ);
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (anchorV4VM.pl1().LJFF) {
                str2 = "full_screen";
            } else {
                str2 = "half_screen";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "page_type", str2);
            c0d1jLIZJ.LJ(PassThroughAppendType.MERGE.getValue(), jSONObject);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (c336420D0r != null && (c330710Cr4LIZ2 = c336420D0r.LIZ()) != null && (strLIZIZ = c330710Cr4LIZ2.LIZIZ()) != null) {
            str3 = strLIZIZ;
        }
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams.Companion companion = BcmParams.Companion;
        if (c336420D0r != null && (c330710Cr4LIZ = c336420D0r.LIZ()) != null) {
            mapLIZ = c330710Cr4LIZ.LIZ();
        }
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str3, pageFinderVia, companion.fromMap(mapLIZ));
        if (strCreateJumpSourceBtmToken != null && c0d1jLIZJ != null) {
            c0d1jLIZJ.LIZ(strCreateJumpSourceBtmToken);
        }
        return c0d1jLIZJ;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C336420D0r c336420D0r, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01ac  */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r22, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r23, X.C336420D0r r24, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r25, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C336380D0n.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
    }
}
