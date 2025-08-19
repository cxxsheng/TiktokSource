package X;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418600GMt {
    public static final <T extends Parcelable> T LIZ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.writeValue(t2);
        parcelObtain.setDataPosition(0);
        Object value = parcelObtain.readValue(t2.getClass().getClassLoader());
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of com.bytedance.creativex.model.ModelExtensionsKt.cloneFromParcel");
        T t3 = (T) value;
        parcelObtain.recycle();
        return t3;
    }
}
