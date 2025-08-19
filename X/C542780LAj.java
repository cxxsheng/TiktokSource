package X;

import com.ixigua.xgmediachooser.other.BucketType;

/* renamed from: X.0LAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C542780LAj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BucketType.values().length];
        try {
            iArr[BucketType.MEDIA_ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BucketType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BucketType.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        LIZ = iArr;
    }
}
