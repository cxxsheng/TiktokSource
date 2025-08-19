package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214651BfI {
    public final int LIZ;
    public final String LIZIZ;
    public final byte[] LIZJ;

    public C2214651BfI(int i, String callbackId, byte[] bArr) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        this.LIZ = i;
        this.LIZIZ = callbackId;
        this.LIZJ = bArr;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Command(methodType=");
        sb.append(this.LIZ);
        sb.append(", callbackId=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
