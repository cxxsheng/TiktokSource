package X;

import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Mui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC587770Mui {
    void LIZ(Map<String, ? extends Object> map);

    void LIZIZ(List<String> list, C2068807wp c2068807wp, ECHybridNetworkTask.Callback callback);

    void LIZJ(C588200MvP c588200MvP, String str, List list, Map map, boolean z);

    void LIZLLL(String str);

    void LJ();

    void LJII(String str);

    void fetch(String str, Map<String, ? extends Object> map, Map<String, String> map2, ECHybridNetworkTask.Callback callback);

    void fetchList(List<String> list, ECHybridNetworkTask.Callback callback);

    String getCacheByApiKey(String str);
}
