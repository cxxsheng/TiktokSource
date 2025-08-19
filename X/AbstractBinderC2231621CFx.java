package X;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.1CFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractBinderC2231621CFx extends Binder implements InterfaceC2231631CFy {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2231621CFx() {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
    }

    public static InterfaceC2231631CFy LLJJ(final IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2231631CFy)) {
            return (InterfaceC2231631CFy) iInterfaceQueryLocalInterface;
        }
        return new InterfaceC2231631CFy(iBinder) { // from class: X.1CFc
            public final IBinder a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // X.InterfaceC2231631CFy
            public final MediaMetadataCompat getMetadata() {
                MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        mediaMetadataCompatCreateFromParcel = null;
                    }
                    return mediaMetadataCompatCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final PlaybackStateCompat getPlaybackState() {
                PlaybackStateCompat playbackStateCompatCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        playbackStateCompatCreateFromParcel = PlaybackStateCompat.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        playbackStateCompatCreateFromParcel = null;
                    }
                    return playbackStateCompatCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void next() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void pause() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void play() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void previous() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    this.a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            {
                this.a = iBinder;
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLF(InterfaceC2231431CFe interfaceC2231431CFe) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (interfaceC2231431CFe == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = interfaceC2231431CFe.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final boolean LLIIIZ(KeyEvent keyEvent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    boolean z = true;
                    if (keyEvent != null) {
                        parcelObtain.writeInt(1);
                        keyEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLILZLL(InterfaceC2231431CFe interfaceC2231431CFe) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (interfaceC2231431CFe == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = interfaceC2231431CFe.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        };
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        RatingCompat ratingCompatCreateFromParcel;
        Bundle bundle;
        Uri uri;
        Uri uri2;
        Bundle bundle2 = null;
        MediaDescriptionCompat mediaDescriptionCompatCreateFromParcel = null;
        MediaDescriptionCompat mediaDescriptionCompatCreateFromParcel2 = null;
        MediaDescriptionCompat mediaDescriptionCompatCreateFromParcel3 = null;
        Bundle bundle3 = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        Bundle bundle6 = null;
        RatingCompat ratingCompatCreateFromParcel2 = null;
        Bundle bundle7 = null;
        Bundle bundle8 = null;
        Bundle bundle9 = null;
        InterfaceC2231431CFe interfaceC2231431CFe = null;
        InterfaceC2231431CFe interfaceC2231431CFe2 = null;
        KeyEvent keyEvent = null;
        MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapperCreateFromParcel = null;
        if (i != 51) {
            if (i != 1598968902) {
                boolean z = false;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        } else {
                            bundle = null;
                        }
                        if (parcel.readInt() != 0) {
                            resultReceiverWrapperCreateFromParcel = MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(parcel);
                        }
                        LJJLIIIJ(string, bundle, resultReceiverWrapperCreateFromParcel);
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            keyEvent = (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel);
                        }
                        boolean zLLIIIZ = LLIIIZ(keyEvent);
                        parcel2.writeNoException();
                        parcel2.writeInt(zLLIIIZ ? 1 : 0);
                        return true;
                    case 3:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        final IBinder strongBinder = parcel.readStrongBinder();
                        if (strongBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2231431CFe)) {
                                interfaceC2231431CFe2 = (InterfaceC2231431CFe) iInterfaceQueryLocalInterface;
                            } else {
                                interfaceC2231431CFe2 = new InterfaceC2231431CFe(strongBinder) { // from class: X.1CFd
                                    public final IBinder a;

                                    @Override // android.os.IInterface
                                    public final IBinder asBinder() {
                                        return this.a;
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LJIILJJIL() {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            this.a.transact(2, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    {
                                        this.a = strongBinder;
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LJLLLL(MediaMetadataCompat mediaMetadataCompat) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            if (mediaMetadataCompat == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                parcelObtain.writeBundle(mediaMetadataCompat.a);
                                            }
                                            this.a.transact(4, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LLILLIZIL(PlaybackStateCompat playbackStateCompat) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            if (playbackStateCompat == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                playbackStateCompat.writeToParcel(parcelObtain, 0);
                                            }
                                            this.a.transact(3, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public void onEvent(String str, Bundle bundle10) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            parcelObtain.writeString(str);
                                            if (bundle10 == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                bundle10.writeToParcel(parcelObtain, 0);
                                            }
                                            this.a.transact(1, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }
                                };
                            }
                        }
                        LLF(interfaceC2231431CFe2);
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        final IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                            if (iInterfaceQueryLocalInterface2 != null && (iInterfaceQueryLocalInterface2 instanceof InterfaceC2231431CFe)) {
                                interfaceC2231431CFe = (InterfaceC2231431CFe) iInterfaceQueryLocalInterface2;
                            } else {
                                interfaceC2231431CFe = new InterfaceC2231431CFe(strongBinder2) { // from class: X.1CFd
                                    public final IBinder a;

                                    @Override // android.os.IInterface
                                    public final IBinder asBinder() {
                                        return this.a;
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LJIILJJIL() {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            this.a.transact(2, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    {
                                        this.a = strongBinder2;
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LJLLLL(MediaMetadataCompat mediaMetadataCompat) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            if (mediaMetadataCompat == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                parcelObtain.writeBundle(mediaMetadataCompat.a);
                                            }
                                            this.a.transact(4, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public final void LLILLIZIL(PlaybackStateCompat playbackStateCompat) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            if (playbackStateCompat == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                playbackStateCompat.writeToParcel(parcelObtain, 0);
                                            }
                                            this.a.transact(3, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }

                                    @Override // X.InterfaceC2231431CFe
                                    public void onEvent(String str, Bundle bundle10) {
                                        Parcel parcelObtain = Parcel.obtain();
                                        try {
                                            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                                            parcelObtain.writeString(str);
                                            if (bundle10 == null) {
                                                parcelObtain.writeInt(0);
                                            } else {
                                                parcelObtain.writeInt(1);
                                                bundle10.writeToParcel(parcelObtain, 0);
                                            }
                                            this.a.transact(1, parcelObtain, null, 1);
                                        } finally {
                                            parcelObtain.recycle();
                                        }
                                    }
                                };
                            }
                        }
                        LLILZLL(interfaceC2231431CFe);
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        boolean zLJJJJLL = LJJJJLL();
                        parcel2.writeNoException();
                        parcel2.writeInt(zLJJJJLL ? 1 : 0);
                        return true;
                    case 6:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String packageName = getPackageName();
                        parcel2.writeNoException();
                        parcel2.writeString(packageName);
                        return true;
                    case 7:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String tag = getTag();
                        parcel2.writeNoException();
                        parcel2.writeString(tag);
                        return true;
                    case 8:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        PendingIntent pendingIntentLLD = LLD();
                        parcel2.writeNoException();
                        if (pendingIntentLLD != null) {
                            parcel2.writeInt(1);
                            pendingIntentLLD.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 9:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        long flags = getFlags();
                        parcel2.writeNoException();
                        parcel2.writeLong(flags);
                        return true;
                    case 10:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        ParcelableVolumeInfo parcelableVolumeInfoLJJJJZI = LJJJJZI();
                        parcel2.writeNoException();
                        if (parcelableVolumeInfoLJJJJZI != null) {
                            parcel2.writeInt(1);
                            parcelableVolumeInfoLJJJJZI.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 11:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        int i3 = parcel.readInt();
                        int i4 = parcel.readInt();
                        parcel.readString();
                        LJJZZIII(i3, i4);
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        int i5 = parcel.readInt();
                        int i6 = parcel.readInt();
                        parcel.readString();
                        LLFF(i5, i6);
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        play();
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle9 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LJJLIIIJL(bundle9, string2);
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string3 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle8 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LJLIIL(bundle8, string3);
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            uri = (Uri) Uri.CREATOR.createFromParcel(parcel);
                        } else {
                            uri = null;
                        }
                        if (parcel.readInt() != 0) {
                            bundle7 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LLJI(uri, bundle7);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LLIILII(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        pause();
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        stop();
                        parcel2.writeNoException();
                        return true;
                    case 20:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        next();
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        previous();
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJL();
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        rewind();
                        parcel2.writeNoException();
                        return true;
                    case 24:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        seekTo(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            ratingCompatCreateFromParcel2 = RatingCompat.CREATOR.createFromParcel(parcel);
                        }
                        LLIL(ratingCompatCreateFromParcel2);
                        parcel2.writeNoException();
                        return true;
                    case 26:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string4 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle6 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LJLLI(bundle6, string4);
                        parcel2.writeNoException();
                        return true;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        MediaMetadataCompat metadata = getMetadata();
                        parcel2.writeNoException();
                        if (metadata != null) {
                            parcel2.writeInt(1);
                            parcel2.writeBundle(metadata.a);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 28:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        PlaybackStateCompat playbackState = getPlaybackState();
                        parcel2.writeNoException();
                        if (playbackState != null) {
                            parcel2.writeInt(1);
                            playbackState.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 29:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        getQueue();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(null);
                        return true;
                    case 30:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        CharSequence charSequenceLJIJI = LJIJI();
                        parcel2.writeNoException();
                        if (charSequenceLJIJI != null) {
                            parcel2.writeInt(1);
                            TextUtils.writeToParcel(charSequenceLJIJI, parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 31:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        Bundle extras = getExtras();
                        parcel2.writeNoException();
                        if (extras != null) {
                            parcel2.writeInt(1);
                            extras.writeToParcel(parcel2, 1);
                            return true;
                        }
                        parcel2.writeInt(0);
                        return true;
                    case 32:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJJ();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        prepare();
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string5 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle5 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LJLZ(bundle5, string5);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        String string6 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle4 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LLJ(bundle4, string6);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            uri2 = (Uri) Uri.CREATOR.createFromParcel(parcel);
                        } else {
                            uri2 = null;
                        }
                        if (parcel.readInt() != 0) {
                            bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        LLII(uri2, bundle3);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        getRepeatMode();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJJJZ();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        setRepeatMode(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 40:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        parcel.readInt();
                        LJJIJL();
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            mediaDescriptionCompatCreateFromParcel3 = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        }
                        LJJZ(mediaDescriptionCompatCreateFromParcel3);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            mediaDescriptionCompatCreateFromParcel2 = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        }
                        LJLLL(mediaDescriptionCompatCreateFromParcel2, parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            mediaDescriptionCompatCreateFromParcel = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        }
                        LLIFFJFJJ(mediaDescriptionCompatCreateFromParcel);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LLIIIILZ(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJJJJL();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        LJLJLJ(z);
                        parcel2.writeNoException();
                        return true;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJLLLLLL();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    case 48:
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        LJJIIJ(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        if (parcel.readInt() != 0) {
            ratingCompatCreateFromParcel = RatingCompat.CREATOR.createFromParcel(parcel);
        } else {
            ratingCompatCreateFromParcel = null;
        }
        if (parcel.readInt() != 0) {
            bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
        }
        LLILZ(ratingCompatCreateFromParcel, bundle2);
        parcel2.writeNoException();
        return true;
    }
}
