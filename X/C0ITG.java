package X;

import com.bytedance.timon.pipeline.TimonEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ITG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITG {
    public static final void LIZ(TimonEntity timonEntity, Function0<Unit> function0) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C0ITE.class);
        if (!(c0itfLIZIZ instanceof C0ITE)) {
            c0itfLIZIZ = null;
        }
        C0ITE c0ite = (C0ITE) c0itfLIZIZ;
        if (c0ite == null) {
            c0ite = new C0ITE();
            timonEntity.LIZ(C0ITE.class, c0ite);
        }
        List<Function0<Unit>> list = c0ite.a;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(function0);
            c0ite.a = arrayList;
            return;
        }
        list.add(function0);
    }
}
