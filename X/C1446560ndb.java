package X;

import com.bytedance.android.live.broadcast.model.PreInitState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446560ndb {
    public final String LIZ;
    public final InterfaceC1162204Zt<PreInitState> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1446560ndb) {
            return CheckNpe.checkEqual(((C1446560ndb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreInitDataItem:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1446560ndb(String name, InterfaceC1162204Zt<PreInitState> stateFlag, Function1<? super Boolean, Unit> fetchAction, Function0<Unit> syncAction) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stateFlag, "stateFlag");
        Intrinsics.checkNotNullParameter(fetchAction, "fetchAction");
        Intrinsics.checkNotNullParameter(syncAction, "syncAction");
        this.LIZ = name;
        this.LIZIZ = stateFlag;
        this.LIZJ = fetchAction;
        this.LIZLLL = syncAction;
    }
}
