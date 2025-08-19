package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.MaxSizeLinkedHashMap;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* renamed from: X.0qC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544810qC4 {
    public static C1544810qC4 LIZLLL;
    public final MaxSizeLinkedHashMap<String, C1544820qC5> LIZ = new MaxSizeLinkedHashMap<>(16, 16);
    public final C1544820qC5 LIZIZ = new C1544820qC5();
    public List<InterfaceC1544860qC9> LIZJ;

    public static C1544810qC4 LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C1544810qC4.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1544810qC4();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZ(List list, JSONArray jSONArray) {
        if (jSONArray != null && list != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    ((ArrayList) list).add(strOptString);
                }
            }
        }
    }
}
