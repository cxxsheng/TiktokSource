package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466110o98 extends C1466100o97 {
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{appId:");
        sb.append(this.LIZ);
        sb.append(", roomId:");
        sb.append(this.LIZIZ);
        sb.append(", seqNum:");
        sb.append(this.LIZLLL);
        sb.append(", connId:");
        sb.append(this.LIZJ);
        sb.append(", sendType:");
        sb.append(this.LJ);
        sb.append(", data:");
        sb.append(this.LJFF);
        sb.append(", audienceOpenId:");
        String str = this.LJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", extra:");
        String str3 = this.LJII;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466110o98(long j, long j2, String appId, String data, String str, long j3, long j4) {
        super(appId, j, j2, j3, j4);
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJFF = data;
        this.LJI = str;
        this.LJII = null;
    }
}
