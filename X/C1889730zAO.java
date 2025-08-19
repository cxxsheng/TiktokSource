package X;

import android.util.SparseIntArray;
import com.facebook.common.internal.Preconditions;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0zAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889730zAO {
    public final SparseIntArray bucketSizes;
    public boolean fixBucketsReinitialization;
    public final int maxBucketSize;
    public final int maxNumThreads;
    public final int maxSizeHardCap;
    public final int maxSizeSoftCap;
    public final int minBucketSize;

    public C1889730zAO(int i, int i2, SparseIntArray sparseIntArray) {
        this(i, i2, sparseIntArray, 0, UserPublishActiveness.INVALID_VALUE, -1);
    }

    public C1889730zAO(int i, int i2, SparseIntArray sparseIntArray, int i3, int i4, int i5) {
        boolean z;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        this.maxSizeSoftCap = i;
        this.maxSizeHardCap = i2;
        this.bucketSizes = sparseIntArray;
        this.minBucketSize = i3;
        this.maxBucketSize = i4;
        this.maxNumThreads = i5;
    }
}
