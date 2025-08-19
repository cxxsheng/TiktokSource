package X;

import com.bytedance.android.ec.common.impl.order.OrderSchema;
import com.bytedance.android.ec.core.buynow.OrderSchemaNotSupportException;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337260D3x implements IEntranceInfo {
    public final IEntranceInfo LIZ;
    public final /* synthetic */ OrderSchema LIZIZ;

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void delete(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.LIZ.delete(keys);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void deleteAll(String[] keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.LIZ.deleteAll(keys);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getBoolean(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final JSONObject getEntranceInfoJsonObject() {
        return this.LIZ.getEntranceInfoJsonObject();
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Integer getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getInt(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getString(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Iterator<String> keys() {
        return this.LIZ.keys();
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void merge(IEntranceInfo iEntranceInfo) {
        this.LIZ.merge(iEntranceInfo);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.putAll(params);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(JSONObject jSONObject) {
        this.LIZ.putAll(jSONObject);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.putAll(params);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putIf(Map<String, ? extends Object> params, Function2<Object, Object, Boolean> condition) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.LIZ.putIf(params, condition);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putIf(Pair<String, ? extends Object>[] params, Function2<Object, Object, Boolean> condition) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.LIZ.putIf(params, condition);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putWithValueFilter(Map<String, ? extends Object> params, Function1<Object, Boolean> filter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ.putWithValueFilter(params, filter);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putWithValueFilter(Pair<String, ? extends Object>[] params, Function1<Object, Boolean> filter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ.putWithValueFilter(params, filter);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void replace(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.replace(params);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String tag() {
        return this.LIZ.tag();
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String getEntranceInfoString() {
        if (!this.LIZIZ.e && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException("不支序列化"));
        }
        return this.LIZ.getEntranceInfoString();
    }

    public C337260D3x(OrderSchema orderSchema, C337220D3t entranceInfo) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        this.LIZIZ = orderSchema;
        this.LIZ = entranceInfo;
    }
}
