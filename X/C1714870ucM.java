package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714870ucM {
    public final AwemePreloadHandler LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1714870ucM)) {
            return false;
        }
        C1714870ucM c1714870ucM = (C1714870ucM) obj;
        return Intrinsics.areEqual(this.LIZ, c1714870ucM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1714870ucM.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeStatusPreloadResult(handler=");
        sb.append(this.LIZ);
        sb.append(", lastUUID=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1714870ucM(AwemePreloadHandler handler, String str) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZIZ = str;
    }
}
