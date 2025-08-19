package X;

import com.bytedance.android.shopping.feed.repository.api.RequestCacheStorage;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2W<CACHE> {
    public static final /* synthetic */ int LJ = 0;
    public final long LIZ;
    public final Observable<CACHE> LIZIZ;
    public final long LIZJ;
    public Long LIZLLL;

    public C0D2W() {
        throw null;
    }

    public final boolean LIZ() {
        long jLongValue;
        Long l = this.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = this.LIZ;
        }
        if (jLongValue + this.LIZJ > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public C0D2W(long j, Observable source) {
        long j2 = RequestCacheStorage.LIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = j;
        this.LIZIZ = source;
        this.LIZJ = j2;
    }
}
