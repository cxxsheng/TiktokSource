package X;

import com.bytedance.keva.Keva;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1034720cvL {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public boolean LIZ() {
        if (this.LIZJ < 0) {
            return false;
        }
        Keva keva = C1033120csl.LIZ;
        String str = this.LIZ;
        if (str == null || str.length() == 0) {
            return false;
        }
        String strLIZ = C1033120csl.LIZ(str);
        Keva keva2 = C1033120csl.LIZ;
        Set<String> stringSet = keva2.getStringSet(strLIZ, SetsKt__SetsKt.emptySet());
        stringSet.add(String.valueOf(C1033120csl.LIZIZ()));
        keva2.storeStringSet(strLIZ, stringSet);
        return true;
    }

    public AbstractC1034720cvL(String event, long j, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
