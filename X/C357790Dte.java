package X;

import com.bytedance.android.ec.yata.common.biz.ability.YataHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Dte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357790Dte {
    public final List<YataHeader> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    public final String LIZ() {
        YataHeader yataHeader;
        YataHeader yataHeader2;
        String value;
        List<YataHeader> listLIZIZ = LIZIZ("X-Tt-Logid");
        if (listLIZIZ != null && (yataHeader2 = (YataHeader) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0)) != null && (value = yataHeader2.getValue()) != null) {
            return value;
        }
        List<YataHeader> listLIZIZ2 = LIZIZ("x-tt-logid");
        if (listLIZIZ2 != null && (yataHeader = (YataHeader) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ2, 0)) != null) {
            return yataHeader.getValue();
        }
        return null;
    }

    public final List<YataHeader> LIZIZ(String str) {
        List<YataHeader> list = this.LIZ;
        ArrayList arrayList = null;
        if (list != null) {
            for (YataHeader yataHeader : list) {
                if (StringsKt__StringsJVMKt.equals(str, yataHeader.getName(), true)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(yataHeader);
                }
            }
        }
        return arrayList;
    }

    public C357790Dte(int i, List list, String str, Map map) {
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LIZ = Collections.unmodifiableList(new ArrayList(list));
    }
}
