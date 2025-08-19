package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21379118eo implements InterfaceC21380718f4 {
    public final String LIZ;
    public long LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Long LJ;

    @Override // X.InterfaceC21380718f4
    public final boolean isValid() {
        if (this.LIZIZ > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21380718f4
    public final Map<? extends String, ? extends String> LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid=");
        sb.append(this.LIZIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZJ);
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("last_ad_info", StringBuilderCache.release(sb)));
    }

    @Override // X.InterfaceC21380718f4
    public final Map<? extends String, ? extends String> LIZ() {
        String string;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("last_creative_id", String.valueOf(this.LIZIZ));
        Long l = this.LJ;
        String str = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("last_topview_cid", string);
        pairArr[2] = TuplesKt.to("is_ad_showing", String.valueOf(this.LIZLLL));
        String str2 = this.LIZ;
        if (this.LIZLLL) {
            str = str2;
        }
        pairArr[3] = TuplesKt.to("ad_from", str);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public C21379118eo(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = -1L;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = -1L;
    }
}
