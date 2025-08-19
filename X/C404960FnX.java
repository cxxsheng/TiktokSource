package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404960FnX {
    public final String LIZ;
    public final List<User> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404960FnX)) {
            return false;
        }
        C404960FnX c404960FnX = (C404960FnX) obj;
        return Intrinsics.areEqual(this.LIZ, c404960FnX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404960FnX.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<User> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMLastPublishRecord(awemeId=");
        sb.append(this.LIZ);
        sb.append(", excludeUserList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C404960FnX(String str, List<? extends User> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
