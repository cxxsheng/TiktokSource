package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ISD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISD extends C0ISC {
    public static final C0ISD LIZIZ = new C0ISD();

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrowdType(enable=");
        sb.append(false);
        sb.append(" featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
