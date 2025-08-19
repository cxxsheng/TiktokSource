package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0iVM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249250iVM {
    public InterfaceC832770Weu LIZJ;
    public final Map<String, List<String>> LIZ = new LinkedHashMap();
    public final Map<String, List<Integer>> LIZIZ = new LinkedHashMap();
    public final String LIZLLL = "collect_count";

    public final int LIZ(int i) {
        List list;
        Integer num;
        if (i == -1 || (list = (List) ((LinkedHashMap) this.LIZIZ).get("api_id")) == null || (num = (Integer) list.get(i)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int LIZJ(int i) {
        List<Integer> arrayList = (List) ((LinkedHashMap) this.LIZIZ).get("api_id");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZIZ.put("api_id", arrayList);
        }
        int iIndexOf = arrayList.indexOf(Integer.valueOf(i));
        if (iIndexOf == -1) {
            arrayList.add(Integer.valueOf(i));
            iIndexOf = arrayList.size() - 1;
            InterfaceC832770Weu interfaceC832770Weu = this.LIZJ;
            if (interfaceC832770Weu != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("api_id");
                sb.append('/');
                sb.append(iIndexOf);
                interfaceC832770Weu.putInt(StringBuilderCache.release(sb), i);
            }
        }
        return iIndexOf;
    }

    public final String LIZIZ(int i, String str) {
        List list;
        if (i == -1 || (list = (List) ((LinkedHashMap) this.LIZ).get(str)) == null) {
            return null;
        }
        return (String) list.get(i);
    }

    public final int LIZLLL(String str, String str2) {
        List<String> arrayList = (List) ((LinkedHashMap) this.LIZ).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZ.put(str, arrayList);
        }
        int iIndexOf = arrayList.indexOf(str2);
        if (iIndexOf == -1) {
            arrayList.add(str2);
            iIndexOf = arrayList.size() - 1;
            InterfaceC832770Weu interfaceC832770Weu = this.LIZJ;
            if (interfaceC832770Weu != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('/');
                sb.append(iIndexOf);
                interfaceC832770Weu.putString(StringBuilderCache.release(sb), str2);
            }
        }
        return iIndexOf;
    }
}
