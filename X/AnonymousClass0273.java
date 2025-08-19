package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0273, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0273 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, int i, StringBuffer stringBuffer) {
        StringBuilder sb = StringBuilderCache.get();
        if (i < 10) {
            sb.append('0');
        }
        sb.append(i);
        sb.append(':');
        stringBuffer.append(StringBuilderCache.release(sb));
        int i2 = (int) ((j % 3600) % 60);
        StringBuilder sb2 = StringBuilderCache.get();
        if (i2 < 10) {
            sb2.append('0');
        } else {
            sb2.append("");
        }
        sb2.append(i2);
        stringBuffer.append(StringBuilderCache.release(sb2));
    }
}
