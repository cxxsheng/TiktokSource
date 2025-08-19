package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20065113Wc {
    public final String LIZ;

    public String LIZ() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerCallbackEvent(");
        sb.append(LIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20065113Wc(String sourceID) {
        Intrinsics.checkNotNullParameter(sourceID, "sourceID");
        this.LIZ = sourceID;
    }
}
