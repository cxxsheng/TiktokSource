package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.android.btm.api.util.BtmExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Eyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303101Eyf {
    public static C2303111Eyg LIZ(BcmRawChain.Item item) {
        BcmParams unit;
        Map<String, Object> map;
        BcmParams page;
        Map<String, Object> map2;
        C2303111Eyg c2303111Eyg = new C2303111Eyg();
        c2303111Eyg.setBtm(item.getBtm());
        c2303111Eyg.LIZJ = item.getBtmShowId();
        c2303111Eyg.LIZLLL = item.LIZLLL;
        BcmConfig.LIZ();
        List<String> listLIZJ = BcmConfig.LIZ.LIZJ();
        BcmRawChain.Item.Content content = item.getContent();
        if (content != null && (page = content.getPage()) != null && (map2 = page.toMap()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (listLIZJ.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                c2303111Eyg.LJFF = BtmExtKt.buildJSONObject(linkedHashMap);
            }
        }
        BcmRawChain.Item.Content content2 = item.getContent();
        if (content2 != null && (unit = content2.getUnit()) != null && (map = unit.toMap()) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                if (listLIZJ.contains(entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (!linkedHashMap2.isEmpty()) {
                c2303111Eyg.LJI = BtmExtKt.buildJSONObject(linkedHashMap2);
            }
        }
        return c2303111Eyg;
    }
}
