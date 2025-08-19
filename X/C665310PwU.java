package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665310PwU extends C307220BuH {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Uri LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Function0<Unit> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleSeatAnimEvent(userId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", level=");
        sb.append(this.LIZJ);
        sb.append(", uri=");
        sb.append(this.LIZLLL);
        sb.append(", animEnd=");
        sb.append(this.LJI);
        sb.append(", stop=");
        sb.append(this.LJII);
        sb.append(", forceCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C665310PwU(String str, int i, Uri uri) {
        this(str, i, -1, uri, null, null, null);
    }

    public C665310PwU(String userId, int i, int i2, Uri uri, String str, String str2, Function0 function0) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = uri;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = function0;
    }
}
