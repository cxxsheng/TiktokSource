package X;

import com.tiktok.ttm.TTMParamData;
import com.tiktok.ttm.ttmparam.ITTMParamData;
import com.tiktok.ttm.ttmparam.TTMCollectionParam;
import com.tiktok.ttm.ttmparam.TTMDefaultParamData;
import com.tiktok.ttm.ttmparam.TTMJSONArrayParam;
import com.tiktok.ttm.ttmparam.TTMJSONObjectParam;
import com.tiktok.ttm.ttmparam.TTMMapParam;
import com.tiktok.ttm.ttmparam.TTMNumberArrayParam;
import com.tiktok.ttm.ttmparam.TTMNumberObjectArrayParam;
import com.tiktok.ttm.ttmparam.TTMNumberParam;
import com.tiktok.ttm.ttmparam.TTMStringArrayParam;
import com.tiktok.ttm.ttmparam.TTMStringParam;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13L6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13L6 {
    public static ITTMParamData LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return new TTMMapParam((Map) obj);
        }
        if (obj instanceof List) {
            return new TTMCollectionParam((List<Object>) obj);
        }
        if (obj instanceof Collection) {
            return new TTMCollectionParam((Collection<Object>) obj);
        }
        if (obj instanceof String) {
            return new TTMStringParam((String) obj);
        }
        if (obj instanceof Number) {
            return new TTMNumberParam((Number) obj);
        }
        if (obj instanceof JSONObject) {
            return new TTMJSONObjectParam((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return new TTMJSONArrayParam((JSONArray) obj);
        }
        if (obj instanceof String[]) {
            return new TTMStringArrayParam((String[]) obj);
        }
        if (obj instanceof ITTMParamData) {
            return (ITTMParamData) obj;
        }
        if (obj instanceof TTMParamData) {
            return ((TTMParamData) obj).getActualParamData();
        }
        if (obj instanceof Number[]) {
            return new TTMNumberObjectArrayParam((Number[]) obj);
        }
        if (obj instanceof Boolean) {
            return new TTMNumberParam((Boolean) obj);
        }
        if (obj instanceof int[]) {
            return new TTMNumberArrayParam((int[]) obj);
        }
        if (obj instanceof long[]) {
            return new TTMNumberArrayParam((long[]) obj);
        }
        if (obj instanceof float[]) {
            return new TTMNumberArrayParam((float[]) obj);
        }
        if (obj instanceof double[]) {
            return new TTMNumberArrayParam((double[]) obj);
        }
        return new TTMDefaultParamData(obj);
    }
}
