package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.0wgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractBinderC1794330wgW extends Binder implements InterfaceC1794380wgb {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1794330wgW() {
        attachInterface(this, "com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC1794370wga interfaceC1794370wga = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
                return true;
            }
            parcel.enforceInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
            final IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1794370wga)) {
                    interfaceC1794370wga = (InterfaceC1794370wga) iInterfaceQueryLocalInterface;
                } else {
                    interfaceC1794370wga = new InterfaceC1794370wga(strongBinder) { // from class: X.0wgZ
                        public final IBinder a;

                        @Override // android.os.IInterface
                        public final IBinder asBinder() {
                            return this.a;
                        }

                        {
                            this.a = strongBinder;
                        }

                        @Override // X.InterfaceC1794370wga
                        public final void onFail(String str) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                                parcelObtain.writeString(str);
                                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }

                        @Override // X.InterfaceC1794370wga
                        public final void onSuccess(String str) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                                parcelObtain.writeString(str);
                                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }
                    };
                }
            }
            ((BinderC1794320wgV) this).LJJJJI(interfaceC1794370wga);
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
        final IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
            if (iInterfaceQueryLocalInterface2 != null && (iInterfaceQueryLocalInterface2 instanceof InterfaceC1794370wga)) {
                interfaceC1794370wga = (InterfaceC1794370wga) iInterfaceQueryLocalInterface2;
            } else {
                interfaceC1794370wga = new InterfaceC1794370wga(strongBinder2) { // from class: X.0wgZ
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = strongBinder2;
                    }

                    @Override // X.InterfaceC1794370wga
                    public final void onFail(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                            parcelObtain.writeString(str);
                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC1794370wga
                    public final void onSuccess(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                            parcelObtain.writeString(str);
                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        ((BinderC1794320wgV) this).LJLILLLLZI(interfaceC1794370wga);
        parcel2.writeNoException();
        return true;
    }
}
