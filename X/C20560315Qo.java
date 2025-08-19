package X;

import com.bytedance.android.shopping.commentv3.data.MultiPicMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20560315Qo {
    public final Map<String, Object> LIZ;
    public final C15RQ LIZIZ;
    public final C15RN LIZJ;
    public final C1920230zxa LIZLLL;

    public C20560315Qo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = new C15RQ(linkedHashMap);
        this.LIZJ = new C15RN(linkedHashMap);
        this.LIZLLL = new C1920230zxa(linkedHashMap);
    }

    public final void LIZIZ(MultiPicMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("multi_pic_mode", Integer.valueOf(mode.getMode()))));
    }

    public final void LIZ(Map<?, ?> incomeData) {
        String str;
        Intrinsics.checkNotNullParameter(incomeData, "incomeData");
        for (Map.Entry<?, ?> entry : incomeData.entrySet()) {
            Object key = entry.getKey();
            if ((key instanceof String) && (str = (String) key) != null && str.length() != 0) {
                Map<String, Object> map = this.LIZ;
                Object value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                map.put(str, value);
            }
        }
    }
}
