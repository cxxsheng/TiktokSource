package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.0Ehr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375960Ehr {
    public final String LIZ;
    public final C375970Ehs LIZIZ;
    public final boolean LIZJ;
    public final StateFlow<List<IMContact>> LIZLLL;
    public final Function1<IMContact, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C375960Ehr)) {
            return false;
        }
        C375960Ehr c375960Ehr = (C375960Ehr) obj;
        return Intrinsics.areEqual(this.LIZ, c375960Ehr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c375960Ehr.LIZIZ) && this.LIZJ == c375960Ehr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c375960Ehr.LIZLLL) && Intrinsics.areEqual(this.LJ, c375960Ehr.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        StateFlow<List<IMContact>> stateFlow = this.LIZLLL;
        int iHashCode2 = (iHashCode + (stateFlow == null ? 0 : stateFlow.hashCode())) * 31;
        Function1<IMContact, Unit> function1 = this.LJ;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchConfig(hint=");
        sb.append(this.LIZ);
        sb.append(", listConfig=");
        sb.append(this.LIZIZ);
        sb.append(", showSearchDetail=");
        sb.append(this.LIZJ);
        sb.append(", headList=");
        sb.append(this.LIZLLL);
        sb.append(", handleHeadItemRemove=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C375960Ehr(String str, C375970Ehs c375970Ehs, boolean z, int i) {
        this((i & 1) != 0 ? "" : str, c375970Ehs, (i & 4) != 0 ? false : z, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C375960Ehr(String hint, C375970Ehs listConfig, boolean z, StateFlow<? extends List<? extends IMContact>> stateFlow, Function1<? super IMContact, Unit> function1) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.LIZ = hint;
        this.LIZIZ = listConfig;
        this.LIZJ = z;
        this.LIZLLL = stateFlow;
        this.LJ = function1;
    }
}
