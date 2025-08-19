package X;

import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

@Deprecated(message = "临时用来做实验，兼容旧版本埋点和新版本埋点的接口，待全量后删除")
/* renamed from: X.124M, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C124M {
    void LIZLLL(String str, Map<String, String> map);

    void LJIIJ(long j);

    void LJIIJJI(int i, String str);

    void LJIILIIL(String str, String str2, Integer num, String str3, JSONObject jSONObject, JSONObject jSONObject2);

    void LJIILL();

    void LJIIZILJ(String str, String str2, Map<String, String> map);

    void LJIJJLI(String str, int i, String str2, Map map, boolean z);

    void LJIL(String str);

    void LJJ(Boolean bool, Integer num, String str, String str2);

    void LJJII(int i, Boolean bool, String str);

    void LJJIII(String str, Map map, String str2, Integer num);

    void LJJIIJZLJL();

    void LJJIJ(int i, long j);

    void LJJIL(int i, int i2, String str);

    void LJJJ(String str, Map<String, ? extends Object> map);

    void LJJJI(String str, Map<String, String> map);

    void LJJJJJL(Object obj, String str);

    void LJJJJL(Map<String, String> map);

    void clear();
}
