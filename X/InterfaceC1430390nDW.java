package X;

import android.app.Activity;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* renamed from: X.0nDW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1430390nDW extends InterfaceC926170a6G {
    void Ag1(int i, Extra extra, RequestError requestError, String str);

    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> BB(String str, Map<String, String> map, Map<String, String> map2, JsonObject jsonObject);

    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> Y70(String str, Map<String, String> map, Map<String, String> map2, Map<String, ? extends List<String>> map3, Map<String, String> map4, Map<String, ? extends List<String>> map5);

    C19778912Ka d30(int i, String str, Map map);

    <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls);

    <T> T getService(Class<T> cls);

    void hQ(Activity activity, int i, String str, InterfaceC1430380nDV interfaceC1430380nDV, String str2, String str3, String str4, RequestError requestError, boolean z);

    Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> nF0(String str, Map<String, String> map, Map<String, String> map2, Map<String, ? extends List<String>> map3);

    String xy(String str);
}
