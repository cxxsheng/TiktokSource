package X;

import android.os.Parcel;
import com.google.gson.JsonElement;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283801EKp {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final JsonElement LIZ(Parcel parcel) {
        int i = parcel.readInt();
        if (i == 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        parcel.readByteArray(bArr);
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        try {
            parcelObtain.unmarshall(bArr, 0, i);
            parcelObtain.setDataPosition(0);
            int i2 = parcelObtain.readInt();
            if (i2 < 6) {
                InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[i2];
                if (interfaceC2283791EKo != null) {
                    JsonElement jsonElementLIZ = interfaceC2283791EKo.LIZ(parcelObtain);
                    if (jsonElementLIZ != null) {
                        return jsonElementLIZ;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonElement");
        } finally {
            parcelObtain.recycle();
        }
    }

    @JvmStatic
    public static final void LIZIZ(Parcel parcel, JsonElement jsonElement) {
        if (jsonElement == null) {
            parcel.writeInt(0);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
        try {
            int iLIZ = C2283831EKs.LIZ(jsonElement);
            parcelObtain.writeInt(iLIZ);
            if (iLIZ < 6) {
                InterfaceC2283791EKo<?> interfaceC2283791EKo = C2283831EKs.LIZ[iLIZ];
                if (interfaceC2283791EKo != null) {
                    interfaceC2283791EKo.LIZIZ(parcelObtain, jsonElement);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.IParcelAdapter<com.google.gson.JsonElement>");
                }
            }
            byte[] bArrMarshall = parcelObtain.marshall();
            Intrinsics.checkExpressionValueIsNotNull(bArrMarshall, "parcel.marshall()");
            parcelObtain.recycle();
            parcel.writeInt(bArrMarshall.length);
            parcel.writeByteArray(bArrMarshall);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
