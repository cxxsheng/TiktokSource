package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537480q0F {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final Map<String, Object> LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LatchResult(statusCode=");
        sb.append(this.LIZ);
        sb.append(", transferType='");
        sb.append(this.LIZJ);
        sb.append("', cached=");
        sb.append(this.LIZIZ);
        sb.append(", errMsg='");
        sb.append(this.LIZLLL);
        sb.append("', timeout=");
        sb.append(this.LJ);
        sb.append(", engineType=");
        sb.append(this.LJFF);
        sb.append(", extras=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1537480q0F(int i, int i2, String transferType, String errMsg, int i3, String engineType) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(transferType, "transferType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = transferType;
        this.LIZLLL = errMsg;
        this.LJ = i3;
        this.LJFF = engineType;
        this.LJI = linkedHashMap;
    }
}
