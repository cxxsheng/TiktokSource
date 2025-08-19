package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.185G, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C185G<E> {
    public static int LIZ(int i, int i2) {
        if (i2 >= 0) {
            int i3 = i + (i >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
                if (iHighestOneBit < 0) {
                    return UserPublishActiveness.INVALID_VALUE;
                }
                return iHighestOneBit;
            }
            return i3;
        }
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }
}
