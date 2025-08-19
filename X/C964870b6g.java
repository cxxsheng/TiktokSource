package X;

import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964870b6g {
    public final UrlModel LIZ;
    public final Function1<? super MotionEvent, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964870b6g)) {
            return false;
        }
        C964870b6g c964870b6g = (C964870b6g) obj;
        return Intrinsics.areEqual(this.LIZ, c964870b6g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964870b6g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964870b6g.LIZJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        Function1<? super MotionEvent, Unit> function1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZJ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoScrollVPItem(urlModel=");
        sb.append(this.LIZ);
        sb.append(", doubleClickLS=");
        sb.append(this.LIZIZ);
        sb.append(", longPressLS=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964870b6g() {
        this(null, null, null);
    }

    public C964870b6g(UrlModel urlModel, Function1<? super MotionEvent, Unit> function1, Function0<Unit> function0) {
        this.LIZ = urlModel;
        this.LIZIZ = function1;
        this.LIZJ = function0;
    }
}
