package X;

import com.bytedance.frameworks.baselib.netx.NetX;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289040jXX {
    public final Map<String, List<String>> LIZ = new LinkedHashMap();

    public final String LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) ((LinkedHashMap) this.LIZ).get(name);
        if (list != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull(list);
        }
        return null;
    }

    public final void LIZLLL(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) ((LinkedHashMap) this.LIZ).get(name);
        if (list != null) {
            list.clear();
        }
        LIZIZ(name, str);
    }

    public final void LJ(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) ((LinkedHashMap) this.LIZ).get(name);
        if (list != null) {
            list.clear();
        }
        LIZIZ(name, str);
    }

    public final void LIZIZ(String name, String str) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (NetX.INSTANCE.getNetXConfig().LJ()) {
            LIZ(name, str, true);
            return;
        }
        String strLIZIZ2 = C1292000jcJ.LIZIZ(name, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", true, true);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "EncodeUtil.canonicalize(…false, false, true, true)");
        if (str != null) {
            strLIZIZ = C1292000jcJ.LIZIZ(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", true, true);
        } else {
            strLIZIZ = null;
        }
        LIZ(strLIZIZ2, strLIZIZ, false);
    }

    public final void LIZ(String str, String str2, boolean z) {
        if (!z) {
            str = C1292000jcJ.LIZJ(str, 0, str.length(), true);
            Intrinsics.checkNotNullExpressionValue(str, "EncodeUtil.percentDecode(encodeKey, true)");
            if (str2 == null) {
                str2 = null;
            } else {
                str2 = C1292000jcJ.LIZJ(str2, 0, str2.length(), true);
            }
        }
        List<String> arrayList = (List) ((LinkedHashMap) this.LIZ).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZ.put(str, arrayList);
        }
        arrayList.add(str2);
    }
}
