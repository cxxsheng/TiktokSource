package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.random.Random;

/* renamed from: X.0cYX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1020580cYX implements InterfaceC1020390cYE {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public int LJFF;
    public final String LJI;
    public Bundle LJII;
    public final String LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public final Integer LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;

    public AbstractC1020580cYX() {
        throw null;
    }

    @Override // X.InterfaceC1020390cYE
    public final int LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRequestParams(_queryType=");
        sb.append(this.LIZ);
        sb.append(", feedType=");
        sb.append(this.LIZIZ);
        sb.append(", pullType=");
        sb.append(this.LIZJ);
        sb.append(", smartClientType=");
        sb.append(this.LJFF);
        sb.append(", mAwemeId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", feedStyle=");
        sb.append(this.LJIILIIL);
        sb.append(", secID=");
        sb.append(this.LJIILL);
        sb.append(", queryType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC1020580cYX(int i, int i2, String str, String str2, int i3, String str3, String str4, Map map, int i4) {
        String str5;
        int iNextInt;
        str = (i4 & 8) != 0 ? null : str;
        str2 = (i4 & 16) != 0 ? null : str2;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        str3 = (i4 & 64) != 0 ? null : str3;
        str4 = (i4 & 256) != 0 ? null : str4;
        map = (i4 & 512) != 0 ? null : map;
        if ((i4 & 16384) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        if ((i4 & 32768) != 0) {
            iNextInt = Random.Default.nextInt(10000);
        } else {
            iNextInt = 0;
        }
        this.LIZ = i;
        this.LIZIZ = 0;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i3;
        this.LJI = str3;
        this.LJII = null;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = map;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
        this.LJIIL = 0;
        this.LJIILIIL = null;
        this.LJIILJJIL = str5;
        this.LJIILL = iNextInt;
    }
}
