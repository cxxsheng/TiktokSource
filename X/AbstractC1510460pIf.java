package X;

import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1510460pIf {
    public final String LIZ;
    public C2321491FnE LIZIZ;
    public String LIZJ;

    public abstract String LIZJ();

    public abstract HashMap<String, Object> LJFF(HashMap<String, Object> map);

    public AbstractC1510460pIf(String uniqueKey) {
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
        C2321491FnE c2321491FnE;
        if (map == null || (strLJFF = C513001sT.LJFF(map, "containerID")) == null) {
            strLJFF = "";
        }
        this.LIZJ = strLJFF;
        IContextProvider provider = C1509930pHo.LIZ(strLJFF).getProvider(C2321491FnE.class);
        if (provider != null) {
            c2321491FnE = (C2321491FnE) provider.provideInstance();
        } else {
            c2321491FnE = null;
        }
        this.LIZIZ = c2321491FnE;
        HashMap<String, Object> mapLIZJ = C1510510pIk.LIZJ("data", map);
        if (mapLIZJ == null) {
            return LIZIZ("param is null");
        }
        return LJFF(mapLIZJ);
    }

    public static HashMap LIZLLL(AbstractC1510460pIf abstractC1510460pIf, Map map, int i) {
        if ((i & 2) != 0) {
            map = null;
        }
        abstractC1510460pIf.getClass();
        HashMap map2 = new HashMap();
        map2.put("code", 1);
        if (map != null) {
            map2.put("data", map);
        }
        return map2;
    }
}
