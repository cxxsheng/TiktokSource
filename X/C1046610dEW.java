package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046610dEW extends AbstractC1064280dh1 {
    public final String LIZLLL;
    public String LJ;

    @Override // X.AbstractC1064280dh1
    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("desc", this.LIZLLL), TuplesKt.to("aid", this.LJ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1046610dEW(String dec, String str) {
        super(dec);
        Intrinsics.checkNotNullParameter(dec, "dec");
        this.LIZLLL = dec;
        this.LJ = str;
    }
}
