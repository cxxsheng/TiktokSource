package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.storage.model.LocalBasicUserFetchResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968100bBt {
    public final LocalBasicUserFetchResponse LIZ;
    public final boolean LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968100bBt)) {
            return false;
        }
        C968100bBt c968100bBt = (C968100bBt) obj;
        return Intrinsics.areEqual(this.LIZ, c968100bBt.LIZ) && this.LIZIZ == c968100bBt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c968100bBt.LIZJ);
    }

    public final int hashCode() {
        LocalBasicUserFetchResponse localBasicUserFetchResponse = this.LIZ;
        int iHashCode = (((localBasicUserFetchResponse == null ? 0 : localBasicUserFetchResponse.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Throwable th = this.LIZJ;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RealNetworkFetchResponse(response=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", throwable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968100bBt(LocalBasicUserFetchResponse localBasicUserFetchResponse, boolean z, Throwable th) {
        this.LIZ = localBasicUserFetchResponse;
        this.LIZIZ = z;
        this.LIZJ = th;
    }
}
