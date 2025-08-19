package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.shared.AccountExtraData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VE7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE7 {
    public final C0VED LIZ;
    public final String LIZIZ;
    public final AccountExtraData LIZJ;

    public C0VE7() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VE7)) {
            return false;
        }
        C0VE7 c0ve7 = (C0VE7) obj;
        return Intrinsics.areEqual(this.LIZ, c0ve7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ve7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ve7.LIZJ);
    }

    public final int hashCode() {
        C0VED c0ved = this.LIZ;
        int iHashCode = (c0ved == null ? 0 : c0ved.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AccountExtraData accountExtraData = this.LIZJ;
        return iHashCode2 + (accountExtraData != null ? accountExtraData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountShareInfoWrapper(info=");
        sb.append(this.LIZ);
        sb.append(", customErrorMessage=");
        sb.append(this.LIZIZ);
        sb.append(", accountExtraData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VE7(String str, int i) {
        this(null, (i & 2) != 0 ? null : str, null);
    }

    public C0VE7(C0VED c0ved, String str, AccountExtraData accountExtraData) {
        this.LIZ = c0ved;
        this.LIZIZ = str;
        this.LIZJ = accountExtraData;
    }
}
