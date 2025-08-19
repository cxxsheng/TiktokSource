package X;

import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320370CaO {
    public static final C320370CaO LIZ = new C320370CaO();
    public static int LIZIZ = 100;
    public static final Map<String, String> LIZJ = new LinkedHashMap();

    public static int LIZ(String str, String str2) {
        HeadViewType headViewType = HeadViewType.PICTURE;
        if (Intrinsics.areEqual(str, headViewType.getType()) && C337620D5h.LIZJ(str2)) {
            return 5;
        }
        if (Intrinsics.areEqual(str, headViewType.getType())) {
            return 0;
        }
        if (Intrinsics.areEqual(str, HeadViewType.SKU.getType())) {
            return 6;
        }
        int i = LIZIZ;
        LIZIZ = i + 1;
        return i;
    }
}
