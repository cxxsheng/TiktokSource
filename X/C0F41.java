package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0F41, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F41 {
    public static int LIZ(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        if (i < 262143) {
            return 18;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't represent a size of ");
        sb.append(i);
        sb.append(" in Constraints");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static long LIZLLL(int i) {
        if (i >= 0) {
            return LIZIZ(0, UserPublishActiveness.INVALID_VALUE, i, i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("height(");
        sb.append(i);
        sb.append(") must be >= 0");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static long LJ(int i) {
        if (i >= 0) {
            return LIZIZ(i, i, 0, UserPublishActiveness.INVALID_VALUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width(");
        sb.append(i);
        sb.append(") must be >= 0");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static long LIZJ(int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            return LIZIZ(i, i, i2, i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width(");
        sb.append(i);
        sb.append(") and height(");
        sb.append(i2);
        sb.append(") must be >= 0");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static long LIZIZ(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        long j;
        int i7;
        if (i4 == Integer.MAX_VALUE) {
            i5 = i3;
        } else {
            i5 = i4;
        }
        int iLIZ = LIZ(i5);
        if (i2 == Integer.MAX_VALUE) {
            i6 = i;
        } else {
            i6 = i2;
        }
        int iLIZ2 = LIZ(i6);
        if (iLIZ + iLIZ2 <= 31) {
            if (iLIZ2 != 13) {
                if (iLIZ2 != 18) {
                    if (iLIZ2 != 15) {
                        if (iLIZ2 == 16) {
                            j = 0;
                        } else {
                            throw new IllegalStateException("Should only have the provided constants.");
                        }
                    } else {
                        j = 2;
                    }
                } else {
                    j = 1;
                }
            } else {
                j = 3;
            }
            int i8 = 0;
            if (i2 == Integer.MAX_VALUE) {
                i7 = 0;
            } else {
                i7 = i2 + 1;
            }
            if (i4 != Integer.MAX_VALUE) {
                i8 = i4 + 1;
            }
            int i9 = C0F43.LIZIZ[(int) j];
            return (i7 << 33) | j | (i << 2) | (i3 << i9) | (i8 << (i9 + 31));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't represent a width of ");
        sb.append(i6);
        sb.append(" and height of ");
        sb.append(i5);
        sb.append(" in Constraints");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
