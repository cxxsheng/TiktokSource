package X;

import com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243050iLM extends AbstractC1249960iWV<C1249990iWY> {
    public String LJIIJ;
    public String LJIIJJI;
    public final Map<String, List<String>> LJIIL;
    public final URLConnectionRequestHookImpl LJIILIIL;
    public final C1250030iWc LJIILJJIL;

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIZ() {
        return null;
    }

    @Override // X.InterfaceC1242370iKG
    public final Object getExtra(String str) {
        return null;
    }

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIIZZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1242310iKA
    public final Map<String, List<String>> getRequestHeaders() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZJ() {
        String str = this.LJIIJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZ() {
        String strLIZ = this.LJIILIIL.LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC1242590iKc
    public final String LIZLLL() {
        String statusMessage;
        C1250030iWc c1250030iWc = this.LJIILJJIL;
        if (c1250030iWc != null && (statusMessage = c1250030iWc.getStatusMessage()) != null) {
            return statusMessage;
        }
        return "";
    }

    @Override // X.InterfaceC1242590iKc
    public final Integer getStatusCode() {
        C1250030iWc c1250030iWc = this.LJIILJJIL;
        if (c1250030iWc != null) {
            return Integer.valueOf(c1250030iWc.getStatusCode());
        }
        return null;
    }

    @Override // X.InterfaceC1242590iKc
    public final String LJFF() {
        String body;
        if (this.LJIIJJI == null) {
            C1250030iWc c1250030iWc = this.LJIILJJIL;
            if (c1250030iWc != null) {
                body = c1250030iWc.getBody();
            } else {
                body = null;
            }
            this.LJIIJJI = body;
        }
        String str = this.LJIIJJI;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1242590iKc
    public final Map<String, List<String>> LJ() {
        C1250030iWc c1250030iWc = this.LJIILJJIL;
        if (c1250030iWc != null) {
            Map<String, List<String>> headers = c1250030iWc.getHeaders();
            ArrayList arrayList = new ArrayList(headers.size());
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value == null) {
                    value = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.add(TuplesKt.to(key, value));
            }
            Map<String, List<String>> map = MapsKt__MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJ(String str) {
        this.LJIIJ = str;
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJJI(String str) {
        this.LJIIJJI = str;
    }

    public C1243050iLM(URLConnectionRequestHookImpl uRLConnectionRequestHookImpl, C1250030iWc c1250030iWc) {
        List arrayList;
        super(new C1249990iWY(), "URLConnection", String.valueOf(uRLConnectionRequestHookImpl.getUrl()));
        this.LJIILIIL = uRLConnectionRequestHookImpl;
        this.LJIILJJIL = c1250030iWc;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJIIL = linkedHashMap;
        Map<String, List<String>> headers = uRLConnectionRequestHookImpl.getHeaders();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(headers.size()));
        Iterator<T> it = headers.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList();
            }
            linkedHashMap2.put(key, arrayList);
        }
        linkedHashMap.putAll(linkedHashMap2);
        this.LJIIJ = this.LJIILIIL.getBody();
    }
}
