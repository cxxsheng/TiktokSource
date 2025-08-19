package X;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.squirtle.security.inlet.entry.ComposeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iA9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236100iA9 {
    public final ComposeType LIZ;
    public final String LIZIZ;
    public final Intent LIZJ;
    public final Uri LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, Object> LJI;
    public String LJII;
    public Boolean LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final long LJIIJ;
    public final boolean LJIIJJI;

    public C1236100iA9() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, Long.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236100iA9) {
            return CheckNpe.checkEqual(((C1236100iA9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InletEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1236100iA9(ComposeType composeType, String str, Intent intent, Uri uri, String str2, String str3, String str4, int i) {
        Map<String, Object> mapEmptyMap;
        long jCurrentTimeMillis;
        boolean zIsAppBackground;
        intent = (i & 4) != 0 ? null : intent;
        uri = (i & 8) != 0 ? null : uri;
        str2 = (i & 16) != 0 ? null : str2;
        str3 = (i & 32) != 0 ? null : str3;
        if ((i & 64) != 0) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = null;
        }
        str4 = (i & 128) != 0 ? null : str4;
        if ((i & 1024) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i & 2048) != 0) {
            zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        } else {
            zIsAppBackground = false;
        }
        this.LIZ = composeType;
        this.LIZIZ = str;
        this.LIZJ = intent;
        this.LIZLLL = uri;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = mapEmptyMap;
        this.LJII = str4;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = jCurrentTimeMillis;
        this.LJIIJJI = zIsAppBackground;
    }
}
