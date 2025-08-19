package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19251410Dd {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Function0<String> LJ;
    public final String LJFF;
    public final boolean LJI;
    public final Class<? extends View> LJII;
    public final Pair<Integer, Integer> LJIIIIZZ;

    public C19251410Dd() {
        this(null, null, null, null, null, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19251410Dd)) {
            return false;
        }
        C19251410Dd c19251410Dd = (C19251410Dd) obj;
        return Intrinsics.areEqual(this.LIZ, c19251410Dd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19251410Dd.LIZIZ) && this.LIZJ == c19251410Dd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19251410Dd.LIZLLL) && Intrinsics.areEqual(this.LJ, c19251410Dd.LJ) && Intrinsics.areEqual(this.LJFF, c19251410Dd.LJFF) && this.LJI == c19251410Dd.LJI && Intrinsics.areEqual(this.LJII, c19251410Dd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19251410Dd.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Function0<String> function0 = this.LJ;
        int iHashCode2 = (((((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Class<? extends View> cls = this.LJII;
        int iHashCode3 = (iHashCode2 + (cls == null ? 0 : cls.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LJIIIIZZ;
        return iHashCode3 + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadSkyLightConfig(tabId=");
        sb.append(this.LIZ);
        sb.append(", sourcePath=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundRes=");
        sb.append(this.LIZJ);
        sb.append(", backgroundResName=");
        sb.append(this.LIZLLL);
        sb.append(", getTextCallBack=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", isSkyLightShow=");
        sb.append(this.LJI);
        sb.append(", skylightView=");
        sb.append(this.LJII);
        sb.append(", skyLightSize=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19251410Dd(String tabId, String sourcePath, String backgroundResName, Function0 function0, String enterFrom, boolean z, Class cls, Pair pair, int i) {
        int i2;
        tabId = (i & 1) != 0 ? "" : tabId;
        sourcePath = (i & 2) != 0 ? "" : sourcePath;
        if ((i & 4) != 0) {
            i2 = R.drawable.__res_0x7f084b46;
        } else {
            i2 = 0;
        }
        backgroundResName = (i & 8) != 0 ? "" : backgroundResName;
        function0 = (i & 16) != 0 ? null : function0;
        enterFrom = (i & 32) != 0 ? "" : enterFrom;
        z = (i & 64) != 0 ? true : z;
        cls = (i & 128) != 0 ? null : cls;
        pair = (i & 256) != 0 ? null : pair;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(backgroundResName, "backgroundResName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = tabId;
        this.LIZIZ = sourcePath;
        this.LIZJ = i2;
        this.LIZLLL = backgroundResName;
        this.LJ = function0;
        this.LJFF = enterFrom;
        this.LJI = z;
        this.LJII = cls;
        this.LJIIIIZZ = pair;
    }
}
