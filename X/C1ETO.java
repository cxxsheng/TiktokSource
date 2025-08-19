package X;

import com.ss.ugc.aweme.RecWord;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETO, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETO implements Cloneable {
    public final String a;
    public final int b;
    public int c;
    public final RecWord d;

    public final Object clone() {
        return new C1ETO(this.a, this.b, this.c, this.d);
    }

    public C1ETO(String keyword, int i, int i2, RecWord originData) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(originData, "originData");
        this.a = keyword;
        this.b = i;
        this.c = i2;
        this.d = originData;
    }
}
