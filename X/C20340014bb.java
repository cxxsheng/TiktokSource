package X;

import com.bytedance.sync.v4.protocal.Bucket;

/* renamed from: X.14bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20340014bb {
    public static int LIZ(Bucket bucket) {
        if (bucket == null) {
            return Bucket.Device.getValue();
        }
        return bucket.getValue();
    }

    public static Bucket LIZIZ(int i) {
        Bucket bucketFromValue = Bucket.fromValue(i);
        if (bucketFromValue == null) {
            return Bucket.Device;
        }
        return bucketFromValue;
    }
}
