package X;

import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.0oqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493080oqd {
    String LIZ();

    void LIZIZ(String str);

    JSONObject LIZJ(String str);

    void LIZLLL(String str, PoiBundle poiBundle, Map<String, String> map, Map<String, String> map2);

    boolean LJ(String str, String str2, HashMap map);

    void LJFF(String str, String str2);

    void LJI(String str, HashMap<String, String> map, Function2<? super HashMap<String, String>, ? super ConcurrentHashMap<String, String>, Boolean> function2);

    void LJII(String str);

    String generateSession(HashMap<String, String> map);
}
