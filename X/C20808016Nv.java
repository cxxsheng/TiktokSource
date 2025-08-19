package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20808016Nv {
    public final Integer LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C20808016Nv() {
        this((Integer) null, (String) (0 == true ? 1 : 0), 0L, 15);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageManageInfo(pageType=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZJ);
        sb.append(", cachePageSecondarySource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZIZ.hashCode() * 31;
        Integer num = this.LIZ;
        if (num != null) {
            iHashCode = num.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this != obj && (obj instanceof C20808016Nv)) {
            C20808016Nv c20808016Nv = (C20808016Nv) obj;
            if (!Intrinsics.areEqual(this.LIZ, c20808016Nv.LIZ) || !TextUtils.equals(this.LIZIZ, c20808016Nv.LIZIZ)) {
                return false;
            }
        }
        return true;
    }

    public C20808016Nv(long j, String scene, Integer num, String cachePageSecondarySource) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cachePageSecondarySource, "cachePageSecondarySource");
        this.LIZ = num;
        this.LIZIZ = scene;
        this.LIZJ = j;
        this.LIZLLL = cachePageSecondarySource;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20808016Nv(Integer num, String str, long j, int i) {
        long j2 = j;
        String str2 = str;
        Integer num2 = (i & 1) != 0 ? null : num;
        this((i & 4) != 0 ? Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : j2, (i & 2) != 0 ? "any" : str2, num2, (i & 8) != 0 ? "" : null);
    }
}
