package com.bytedance.android.ec.common.api.order;

import com.bytedance.android.ec.model.order.OrderSchemaVO;
import com.bytedance.android.ec.model.order.SkuOrderParams;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IOrderSchemaService {
    JSONObject cjInfo(JSONObject jSONObject, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    String comboId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    String comboNum(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    JSONObject entranceInfo(JSONObject jSONObject, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    Map<String, String> insuranceParam(Map<String, String> map, Map<String, String> map2, OrderSchemaVO orderSchemaVO, boolean z);

    JSONObject logData(JSONObject jSONObject, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    String marketingChannel(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    void mergeTwoJson(JSONObject jSONObject, JSONObject jSONObject2);

    String poiId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    String spellGroupId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z);

    public static final class DefaultImpls {
        public static JSONObject cjInfo(IOrderSchemaService iOrderSchemaService, JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static JSONObject entranceInfo(IOrderSchemaService iOrderSchemaService, JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static Map<String, String> insuranceParam(IOrderSchemaService iOrderSchemaService, Map<String, String> map, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static JSONObject logData(IOrderSchemaService iOrderSchemaService, JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static String marketingChannel(IOrderSchemaService iOrderSchemaService, String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static String poiId(IOrderSchemaService iOrderSchemaService, String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static String spellGroupId(IOrderSchemaService iOrderSchemaService, String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            return null;
        }

        public static void mergeTwoJson(IOrderSchemaService iOrderSchemaService, JSONObject output, JSONObject input) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(input, "input");
            Iterator<Integer> it = RangesKt___RangesKt.until(0, input.names().length()).iterator();
            while (it.hasNext()) {
                String string = input.names().get(((IntIterator) it).nextInt()).toString();
                output.put(string, input.get(string));
            }
        }

        public static String comboId(IOrderSchemaService iOrderSchemaService, String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            SkuOrderParams skuOrderParams = orderSchemaVo.getSkuOrderParams();
            if (skuOrderParams != null) {
                return skuOrderParams.getComboId();
            }
            return null;
        }

        public static String comboNum(IOrderSchemaService iOrderSchemaService, String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
            Long comboNum;
            Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
            Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
            SkuOrderParams skuOrderParams = orderSchemaVo.getSkuOrderParams();
            if (skuOrderParams != null && (comboNum = skuOrderParams.getComboNum()) != null) {
                return comboNum.toString();
            }
            return null;
        }
    }
}
