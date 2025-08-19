package X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X.19vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractBinderC21738619vh extends BinderC1291000jah implements InterfaceC21738719vi {
    public AbstractBinderC21738619vh() {
        super("com.google.android.play.core.install.protocol.IInstallServiceCallback");
    }

    @Override // X.BinderC1291000jah
    public final boolean LLJJ(Parcel parcel, int i) {
        Parcelable parcelable = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                }
                return true;
            }
            Parcelable.Creator creator2 = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                parcelable = (Parcelable) creator2.createFromParcel(parcel);
            }
            LJIIIIZZ((Bundle) parcelable);
            return true;
        }
        Parcelable.Creator creator3 = Bundle.CREATOR;
        if (parcel.readInt() != 0) {
            parcelable = (Parcelable) creator3.createFromParcel(parcel);
        }
        LJIIIZ((Bundle) parcelable);
        return true;
    }
}
