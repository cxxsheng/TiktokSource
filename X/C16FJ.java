package X;

import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16FJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FJ {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ;
    public String LIZLLL;
    public Long LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public PoiSimpleUserStruct LJIIIZ;

    public final void LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        LIZIZ(this.LJFF);
    }

    public final void LIZIZ(String str) {
        String str2 = this.LIZ;
        switch (str2.hashCode()) {
            case -2087911637:
                if (!str2.equals("native_rate_list_feed_comments")) {
                    return;
                }
                this.LJIIIIZZ = str;
                return;
            case -1190441438:
                if (!str2.equals("native_poi")) {
                    return;
                }
                break;
            case 647762188:
                if (!str2.equals("native_rate_list_goods")) {
                    return;
                }
                this.LJII = str;
                return;
            case 702357888:
                if (!str2.equals("native_rate_list_poi")) {
                    return;
                }
                break;
            default:
                return;
        }
        this.LJI = str;
    }
}
