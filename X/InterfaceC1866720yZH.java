package X;

import android.content.Context;
import android.os.Bundle;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: X.0yZH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1866720yZH {
    ExecutorService LIZ();

    void LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i, boolean z);

    void LIZJ();

    String LIZLLL();

    C1849320y7D LJ(Object obj);

    void LJFF(String str, Map<String, String> map, List<String> list);

    C1849320y7D LJI();

    String LJII();

    void LJIIIIZZ(Context context, JSONObject jSONObject, String str, String str2);

    void LJIIIZ(String str, Map<String, String> map);

    void LJIIJ(Context context, String str, Map map, String str2);

    C1854620yFl LJIIJJI();

    Observable<String> LJIIL();

    C205096157b LJIILIIL();

    void LJIILJJIL(String str, JSONObject jSONObject, List<String> list);

    void LJIJJLI(String str, Bundle bundle);

    boolean needDropEventBySampling(String str);

    void onEvent(InterfaceC1754020vdV interfaceC1754020vdV);

    void onEvent(String str, String str2, String str3, long j);

    void onEventV3(String str);

    void onEventV3(String str, Map<String, String> map);

    void onEventV3(String str, JSONObject jSONObject);
}
