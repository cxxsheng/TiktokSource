package X;

import android.os.IBinder;
import android.os.Parcel;
import com.google.vr.dynamite.client.INativeLibraryLoader;

/* renamed from: X.19vV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737419vV extends C21737519vW implements INativeLibraryLoader {
    public C21737419vV(IBinder iBinder) {
        super(iBinder, "com.google.vr.dynamite.client.INativeLibraryLoader");
    }

    @Override // com.google.vr.dynamite.client.INativeLibraryLoader
    public final int checkVersion(String str) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        parcelObtain.writeString(str);
        Parcel parcelLLJJ = LLJJ(parcelObtain, 2);
        int i = parcelLLJJ.readInt();
        parcelLLJJ.recycle();
        return i;
    }

    @Override // com.google.vr.dynamite.client.INativeLibraryLoader
    public final long initializeAndLoadNativeLibrary(String str) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        parcelObtain.writeString(str);
        Parcel parcelLLJJ = LLJJ(parcelObtain, 1);
        long j = parcelLLJJ.readLong();
        parcelLLJJ.recycle();
        return j;
    }
}
