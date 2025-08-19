package X;

import com.bytedance.android.live.feature.api.FeatureType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0ZkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC912590ZkM {
    void LIZ(C923830a2U c923830a2U);

    void LIZIZ(String str);

    void LIZJ(InterfaceC912780Zkf interfaceC912780Zkf);

    void LIZLLL();

    void LJ(InterfaceC912610ZkO interfaceC912610ZkO);

    void LJFF(InterfaceC912620ZkP interfaceC912620ZkP);

    ConcurrentHashMap<String, Object> LJI(boolean z);

    boolean LJII(Object obj, String str);

    void LJIIIIZZ(String str, Map<String, C261980A8j> map);

    JSONObject LJIIIZ(String str);

    void LJIIJ(InterfaceC912780Zkf interfaceC912780Zkf);

    boolean LJIIJJI(String str);

    void LJIIL(String str, InterfaceC912780Zkf interfaceC912780Zkf);

    Object LJIILIIL(Object obj, String str, String str2);

    void LJIILJJIL(String str, JSONObject jSONObject);

    boolean LJIILL(String str, Object obj, FeatureType featureType);

    boolean LJIILLIIL(InterfaceC912780Zkf interfaceC912780Zkf, List<String> list);

    <T> T getFeature(String str, T t2);

    void removeFeature(String str);
}
