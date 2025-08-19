package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404060Fm5 {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("limit_app_groups")
    public final List<C404050Fm4> LIZ;

    @SerializedName("remember_choice")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404060Fm5)) {
            return false;
        }
        C404060Fm5 c404060Fm5 = (C404060Fm5) obj;
        return Intrinsics.areEqual(this.LIZ, c404060Fm5.LIZ) && this.LIZIZ == c404060Fm5.LIZIZ;
    }

    public final int hashCode() {
        List<C404050Fm4> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateAuthRequest(limitAppGroups=");
        sb.append(this.LIZ);
        sb.append(", rememberChoice=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404060Fm5() {
        this(null, false);
    }

    public C404060Fm5(List<C404050Fm4> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
