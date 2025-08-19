package X;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.1CFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class BinderC2231391CFa extends AbstractBinderC2231401CFb {
    public final WeakReference<C1CFV> a;

    public void LJIILJJIL() {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(null, 8, null);
        }
    }

    public BinderC2231391CFa(C1CFV c1cfv) {
        this.a = new WeakReference<>(c1cfv);
    }

    public void LJIILIIL(List<MediaSessionCompat.QueueItem> list) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(list, 5, null);
        }
    }

    public void LJJIIZI(Bundle bundle) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(bundle, 7, null);
        }
    }

    public void LJLI(CharSequence charSequence) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(charSequence, 6, null);
        }
    }

    public void LJLLLL(MediaMetadataCompat mediaMetadataCompat) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(mediaMetadataCompat, 3, null);
        }
    }

    @Override // X.InterfaceC2231431CFe
    public final void LLILLIZIL(PlaybackStateCompat playbackStateCompat) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(playbackStateCompat, 2, null);
        }
    }

    public void LLIIZ(ParcelableVolumeInfo parcelableVolumeInfo) {
        Object obj;
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            if (parcelableVolumeInfo != null) {
                obj = new Object() { // from class: X.1CFk
                };
            } else {
                obj = null;
            }
            c1cfv.LIZJ(obj, 4, null);
        }
    }

    @Override // X.AbstractBinderC2231401CFb, X.InterfaceC2231431CFe
    public void onEvent(String str, Bundle bundle) {
        C1CFV c1cfv = this.a.get();
        if (c1cfv != null) {
            c1cfv.LIZJ(str, 1, bundle);
        }
    }
}
