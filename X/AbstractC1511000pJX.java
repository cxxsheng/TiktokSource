package X;

import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1511000pJX {
    public final String LIZ;
    public C2321541FnJ LIZIZ;
    public String LIZJ;

    public abstract String LIZJ();

    public abstract HashMap<String, Object> LJFF(HashMap<String, Object> map);

    public AbstractC1511000pJX(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public boolean LIZ(String str) {
        return Intrinsics.areEqual(LIZJ(), str);
    }

    public static HashMap LIZIZ(String str) {
        HashMap map = new HashMap();
        map.put("code", 0);
        if (str != null) {
            map.put("message", str);
        }
        return map;
    }

    public HashMap<String, Object> LJ(HashMap<String, Object> map) {
        String strLJFF;
        C2321541FnJ c2321541FnJ;
        if (map == null || (strLJFF = C02MG.LJFF(map, "containerID")) == null) {
            strLJFF = "";
        }
        this.LIZJ = strLJFF;
        IContextProvider provider = C1509930pHo.LIZ(strLJFF).getProvider(C2321541FnJ.class);
        if (provider != null) {
            c2321541FnJ = (C2321541FnJ) provider.provideInstance();
        } else {
            c2321541FnJ = null;
        }
        this.LIZIZ = c2321541FnJ;
        HashMap<String, Object> mapLIZJ = C1511100pJh.LIZJ("data", map);
        if (mapLIZJ == null) {
            return LIZIZ("param is null");
        }
        return LJFF(mapLIZJ);
    }

    public static HashMap LIZLLL(AbstractC1511000pJX abstractC1511000pJX, Map map, int i) {
        if ((i & 2) != 0) {
            map = null;
        }
        abstractC1511000pJX.getClass();
        HashMap map2 = new HashMap();
        map2.put("code", 1);
        if (map != null) {
            map2.put("data", map);
        }
        return map2;
    }
}
