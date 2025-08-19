package X;

import com.bytedance.bdturing.ttnet.INetworkApi;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444390HNy {
    public static INetworkApi LIZ(String str) {
        return (INetworkApi) RetrofitUtils.getSsRetrofit(str).create(INetworkApi.class);
    }

    public static List<Header> LIZIZ(Map<String, String> map) {
        LinkedList linkedList = new LinkedList();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        return linkedList;
    }
}
