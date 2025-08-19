package X;

import androidx.collection.ArrayMapKt;
import androidx.collection.RenamedArrayMap;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201090hFg {
    public final String LIZ;
    public final String LIZIZ;

    public final RenamedArrayMap<String, String> LIZ() {
        return ArrayMapKt.arrayMapOf(TuplesKt.to("enter_from", this.LIZ), TuplesKt.to("enter_from_second", this.LIZIZ));
    }

    public C1201090hFg(String enterFrom, String enterFromSecond) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        this.LIZ = enterFrom;
        this.LIZIZ = enterFromSecond;
    }
}
