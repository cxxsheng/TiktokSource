package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674000QPb implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C674000QPb)) {
            return false;
        }
        C674000QPb c674000QPb = (C674000QPb) obj;
        return Intrinsics.areEqual(this.LIZ, c674000QPb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c674000QPb.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForQuestionnairePcIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", openSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C674000QPb(Context ctx, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
    }
}
