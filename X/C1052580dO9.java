package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0dO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052580dO9 extends AbstractC1064280dh1 {
    public final String LIZLLL;
    public final String LJ;

    @Override // X.AbstractC1064280dh1
    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("desc", this.LIZLLL), TuplesKt.to("aid", this.LJ));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1052580dO9(String str, String str2) {
        String str3;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        super(str3);
        this.LIZLLL = str;
        this.LJ = str2;
    }

    public final void LIZLLL(Boolean bool, String str) {
        if (bool != null) {
            this.LIZ.put(str, bool.toString());
        }
    }

    public final void LJ(Integer num, String str) {
        this.LIZ.put(str, String.valueOf(num));
    }

    public final void LJFF(String str, String str2) {
        this.LIZ.put(str, String.valueOf(str2));
    }
}
