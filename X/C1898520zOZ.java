package X;

import android.os.Bundle;
import android.os.Parcel;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898520zOZ {
    public static final byte[] LIZIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        Intrinsics.checkNotNull(bArrMarshall);
        return bArrMarshall;
    }

    public static final Bundle LIZ(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bytes, 0, bytes.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(LargeTransaction.class.getClassLoader());
        parcelObtain.recycle();
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }
}
