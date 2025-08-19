package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DPV, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DPV {
    public final String LIZIZ;
    public final int LIZLLL;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final int LIZ = 0;
    public final boolean LIZJ = false;
    public final int LJ = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicListRequestParam(radioCursor=");
        sb.append(this.LIZ);
        sb.append(", idsArrayJson=");
        sb.append(this.LIZIZ);
        sb.append(", isCommerceMusic=");
        sb.append(this.LIZJ);
        sb.append(", veDuration=");
        sb.append(this.LIZLLL);
        sb.append(", shootMode=");
        sb.append(this.LJ);
        sb.append(", playlistId=");
        sb.append(this.LJFF);
        sb.append(", contentType=");
        sb.append(this.LJI);
        sb.append(", channelId=");
        sb.append(this.LJII);
        sb.append(", creationId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((i + iHashCode) * 31) + (this.LIZJ ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1DPV.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRequestParam");
        C1DPV c1dpv = (C1DPV) obj;
        if (this.LIZ == c1dpv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1dpv.LIZIZ) && this.LIZJ == c1dpv.LIZJ && this.LIZLLL == c1dpv.LIZLLL && this.LJ == c1dpv.LJ && Intrinsics.areEqual(this.LJFF, c1dpv.LJFF) && Intrinsics.areEqual(this.LJI, c1dpv.LJI) && Intrinsics.areEqual(this.LJII, c1dpv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1dpv.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public C1DPV(String str, int i, String str2, String str3, Integer num, String str4) {
        this.LIZIZ = str;
        this.LIZLLL = i;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num;
        this.LJIIIIZZ = str4;
    }
}
