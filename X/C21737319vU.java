package X;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.vr.dynamite.client.ILoadedInstanceCreator;
import com.google.vr.dynamite.client.INativeLibraryLoader;
import com.google.vr.dynamite.client.IObjectWrapper;

/* renamed from: X.19vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737319vU extends C21737519vW implements ILoadedInstanceCreator {
    public C21737319vU(IBinder iBinder) {
        super(iBinder, "com.google.vr.dynamite.client.ILoadedInstanceCreator");
    }

    @Override // com.google.vr.dynamite.client.ILoadedInstanceCreator
    public final INativeLibraryLoader newNativeLibraryLoader(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        INativeLibraryLoader c21737419vV;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        C21737719vY.LIZ(parcelObtain, iObjectWrapper);
        C21737719vY.LIZ(parcelObtain, iObjectWrapper2);
        Parcel parcelLLJJ = LLJJ(parcelObtain, 1);
        IBinder strongBinder = parcelLLJJ.readStrongBinder();
        if (strongBinder == null) {
            c21737419vV = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.vr.dynamite.client.INativeLibraryLoader");
            if (iInterfaceQueryLocalInterface instanceof INativeLibraryLoader) {
                c21737419vV = (INativeLibraryLoader) iInterfaceQueryLocalInterface;
            } else {
                c21737419vV = new C21737419vV(strongBinder);
            }
        }
        parcelLLJJ.recycle();
        return c21737419vV;
    }
}
