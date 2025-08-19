package X;

import com.bytedance.sdk.account.log.util.IProfiler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.TypeCastException;

/* renamed from: X.0VYA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYA {
    public final List<Pair<String, Object>> LIZ = new ArrayList();
    public int LIZIZ;
    public final String LIZJ;
    public final IProfiler LIZLLL;

    public final void LIZ() {
        IProfiler iProfiler = this.LIZLLL;
        String str = this.LIZJ;
        int i = this.LIZIZ;
        Object[] array = ((ArrayList) this.LIZ).toArray(new Pair[0]);
        if (array != null) {
            Pair[] pairArr = (Pair[]) array;
            iProfiler.LIZ(str, i, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public C0VYA(String str, AbstractC803730VYa abstractC803730VYa) {
        this.LIZJ = str;
        this.LIZLLL = abstractC803730VYa;
    }
}
