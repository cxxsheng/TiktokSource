package X;

import com.bytedance.android.ec.core.utils.CarModelSelectInfo;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import org.json.JSONObject;

/* renamed from: X.0Dh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC350000Dh5 {
    void LIZ(C352930Dlo c352930Dlo);

    void LIZIZ(JSONObject jSONObject);

    void LIZJ(JSONObject jSONObject);

    void onCarModelEvent(CarModelSelectInfo carModelSelectInfo);

    void onChartEvent();

    void onIMClosedEvent(String str);

    void onPoiInfoEvent(ProductSelectPoiInfo productSelectPoiInfo);
}
