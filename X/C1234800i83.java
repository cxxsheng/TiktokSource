package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234800i83 {
    public final ArrayList<C1362540lS5> LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("list size: ");
        ArrayList<C1362540lS5> arrayList = this.LIZ;
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append("     mediaStructId: ");
        sb2.append(this.LIZIZ);
        sb2.append("     request view HashCode: ");
        sb2.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb2));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1234800i83(String str, int i, ArrayList arrayList) {
        this.LIZ = arrayList;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
