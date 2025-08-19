package X;

import androidx.lifecycle.MediatorLiveData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.170T, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170T implements Observer<Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ MediatorLiveData<Pair<String, JSONObject>> b;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        anonymousClass1700.getClass();
        if (((Boolean) AnonymousClass1700.LJIJ.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[16])).booleanValue() && obj == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.a);
        if (obj instanceof String) {
            jSONObject.put("data", obj);
        } else {
            String json = GsonProtectorUtils.toJson(Json.getGson(), obj);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            jSONObject.put("data", json);
        }
        this.b.setValue(new Pair<>(this.a, jSONObject));
    }

    public C170T(String str, MediatorLiveData<Pair<String, JSONObject>> mediatorLiveData) {
        this.a = str;
        this.b = mediatorLiveData;
    }
}
