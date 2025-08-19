package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0bPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976400bPH {
    public static final String LIZIZ() {
        if (!C976420bPJ.LIZ()) {
            return "";
        }
        return LIZ(C10K4.LIZ(99));
    }

    public static final String LIZJ() {
        if (!C976420bPJ.LIZ()) {
            return "";
        }
        return LIZ(C10K4.LIZ(201));
    }

    public static final String LIZ(int[] iArr) {
        if (iArr == null || iArr.length != 2) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArr[0]);
        sb.append('_');
        sb.append(iArr[1]);
        return StringBuilderCache.release(sb);
    }
}
