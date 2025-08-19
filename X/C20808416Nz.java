package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20808416Nz {
    public final Integer LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C20808416Nz() {
        this((Integer) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageManageInfo(pageType=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZJ);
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
        if (this != obj && (obj instanceof C20808416Nz)) {
            C20808416Nz c20808416Nz = (C20808416Nz) obj;
            if (!Intrinsics.areEqual(this.LIZ, c20808416Nz.LIZ) || !TextUtils.equals(this.LIZIZ, c20808416Nz.LIZIZ)) {
                return false;
            }
        }
        return true;
    }

    public C20808416Nz(long j, Integer num, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = num;
        this.LIZIZ = scene;
        this.LIZJ = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20808416Nz(Integer num, String str, int i) {
        long j;
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? "any" : str;
        if ((i & 4) != 0) {
            j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        } else {
            j = 0;
        }
        this(j, num, str);
    }
}
