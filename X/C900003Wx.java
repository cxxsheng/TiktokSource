package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C900003Wx {
    public final int LIZ;
    public String LIZIZ;
    public Map<String, Object> LIZJ;

    public C900003Wx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C900003Wx)) {
            return false;
        }
        C900003Wx c900003Wx = (C900003Wx) obj;
        return this.LIZ == c900003Wx.LIZ && Intrinsics.areEqual(this.LIZIZ, c900003Wx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c900003Wx.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Business(webviewToken=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", bizInfos=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C900003Wx(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = null;
    }
}
