package X;

import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608060rq5 {
    public final String LIZ;
    public final Map<String, ITextPiece> LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<Throwable, Unit> LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1608060rq5)) {
            return false;
        }
        C1608060rq5 c1608060rq5 = (C1608060rq5) obj;
        return Intrinsics.areEqual(this.LIZ, c1608060rq5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1608060rq5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1608060rq5.LIZJ) && Float.compare(this.LIZLLL, c1608060rq5.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c1608060rq5.LJ) && Intrinsics.areEqual(this.LJFF, c1608060rq5.LJFF) && Intrinsics.areEqual(this.LJI, c1608060rq5.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, ITextPiece> map = this.LIZIZ;
        return ((((((((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DressPlayData { playId=");
        sb.append(this.LJII);
        sb.append(", dressId=");
        sb.append(this.LIZ);
        sb.append(", centerY=");
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1608060rq5(String dressId, Map<String, ? extends ITextPiece> map, String userAvatar, float f, Function0<Unit> onClick, Function0<Unit> onFinish, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(userAvatar, "userAvatar");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.LIZ = dressId;
        this.LIZIZ = map;
        this.LIZJ = userAvatar;
        this.LIZLLL = f;
        this.LJ = onClick;
        this.LJFF = onFinish;
        this.LJI = onError;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(':');
        sb.append(System.nanoTime());
        this.LJII = StringBuilderCache.release(sb);
    }
}
