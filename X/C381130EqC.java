package X;

import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381130EqC implements InterfaceC381160EqF<C380480Ep9> {
    public final ApiTable LIZ;
    public final Function0<C114J> LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC381160EqF
    public final String getDataType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC381160EqF
    public final C381150EqE<C380480Ep9> LIZ(C381170EqG param) {
        C381150EqE<C380480Ep9> c381150EqELIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        C379610Enk c379610EnkLJJI = C381700Er7.LIZIZ.LJJI(this.LIZ);
        Map<String, List<String>> mapLIZ = C114I.LIZIZ.LIZ(param.LIZ, this.LIZIZ.invoke());
        if (mapLIZ.isEmpty() && !c379610EnkLJJI.LIZ) {
            c381150EqELIZIZ = C381140EqD.LIZ("memory load failed");
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                linkedHashMap.put(((Map.Entry) it.next()).getKey(), new C380480Ep9(true));
            }
            c381150EqELIZIZ = C381140EqD.LIZIZ(linkedHashMap);
        }
        c381150EqELIZIZ.LIZJ.LIZJ = c379610EnkLJJI.LIZIZ;
        return c381150EqELIZIZ;
    }

    public C381130EqC(ApiTable table, String loaderDataType, Function0<C114J> inputBlock) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(loaderDataType, "loaderDataType");
        Intrinsics.checkNotNullParameter(inputBlock, "inputBlock");
        this.LIZ = table;
        this.LIZIZ = inputBlock;
        this.LIZJ = loaderDataType;
    }
}
