package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279330jHs {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("session_id")
    public final String LIZ;

    @SerializedName("access_time")
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionAccessHistory(sessionId=");
        sb.append(this.LIZ);
        sb.append(", accessTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1279330jHs() {
        this("", System.currentTimeMillis());
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1279330jHs.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.session.cleaner.SessionHistory.SessionAccessHistory");
        if (Intrinsics.areEqual(this.LIZ, ((C1279330jHs) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C1279330jHs(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
