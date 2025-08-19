package X;

import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1510540pIn {
    public final String LIZ;
    public final String LIZIZ;
    public C2321491FnE LIZJ;

    public abstract String LIZ();

    public abstract void LIZLLL(HashMap<String, Object> map, Function1<? super Map<String, ? extends Object>, Unit> function1);

    public AbstractC1510540pIn(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZIZ = LIZ();
    }

    public static void LJ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C2342311Gfi.LJIILJJIL()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 1);
            callback.invoke(linkedHashMap);
        }
    }

    public static void LIZJ(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C2342311Gfi.LJIILJJIL()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 0);
            linkedHashMap.put("message", str);
            callback.invoke(linkedHashMap);
        }
    }

    public void LIZIZ(HashMap<String, Object> map, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        C2321491FnE c2321491FnE;
        HashMap<String, Object> map2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLJFF = C513001sT.LJFF(map, "containerID");
        if (strLJFF == null) {
            strLJFF = "";
        }
        IContextProvider provider = C1509930pHo.LIZ(strLJFF).getProvider(C2321491FnE.class);
        Object obj = null;
        if (provider != null) {
            c2321491FnE = (C2321491FnE) provider.provideInstance();
        } else {
            c2321491FnE = null;
        }
        this.LIZJ = c2321491FnE;
        if (map != null) {
            obj = map.get("data");
        }
        if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null) {
            LIZLLL(map2, callback);
        } else {
            LIZJ("param is null", callback);
        }
    }
}
