package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573880qwx {
    public final String LIZ;
    public final Context LIZIZ;
    public final String LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final HashMap<String, String> LJ;
    public final Aweme LJFF;
    public final AbsOpenResultCallback LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1573880qwx)) {
            return false;
        }
        C1573880qwx c1573880qwx = (C1573880qwx) obj;
        return Intrinsics.areEqual(this.LIZ, c1573880qwx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1573880qwx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1573880qwx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1573880qwx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1573880qwx.LJ) && Intrinsics.areEqual(this.LJFF, c1573880qwx.LJFF) && Intrinsics.areEqual(this.LJI, c1573880qwx.LJI) && Intrinsics.areEqual(this.LJII, c1573880qwx.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Context context = this.LIZIZ;
        int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, String> map = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        Aweme aweme = this.LJFF;
        int iHashCode5 = (iHashCode4 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        AbsOpenResultCallback absOpenResultCallback = this.LJI;
        int iHashCode6 = (iHashCode5 + (absOpenResultCallback == null ? 0 : absOpenResultCallback.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAnnieXCardData(finalSchema=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", buySchema=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", monitorExtra=");
        sb.append(this.LJ);
        sb.append(", aweme=");
        sb.append(this.LJFF);
        sb.append(", callback=");
        sb.append(this.LJI);
        sb.append(", clientSessionId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1573880qwx(String finalSchema, Context context, String str, HashMap<String, String> map, HashMap<String, String> monitorExtra, Aweme aweme, AbsOpenResultCallback absOpenResultCallback, String str2) {
        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        this.LIZ = finalSchema;
        this.LIZIZ = context;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = monitorExtra;
        this.LJFF = aweme;
        this.LJI = absOpenResultCallback;
        this.LJII = str2;
    }
}
