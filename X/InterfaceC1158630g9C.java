package X;

import android.content.Context;
import com.bytedance.retrofit2.client.Header;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0g9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1158630g9C {
    Map LIZ();

    String LIZIZ(int i, String str, List<Header> list);

    String LIZJ(Context context, String str);

    void LIZLLL();

    String LJ(int i, String str, JSONObject jSONObject, List<Header> list);

    String LJFF(int i, String str, JSONObject jSONObject);

    String addCommonParams(String str, boolean z);

    Set<String> addInterceptPathPrefix();

    String executeGet(int i, String str);

    void getHost();

    List<String> getSafeHostList();

    void getUrlPrefix();

    void putCommonParams(Map<String, String> map, boolean z);
}
