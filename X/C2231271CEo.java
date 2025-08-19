package X;

import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat;
import androidx.media.MediaBrowserServiceCompat;

/* renamed from: X.1CEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231271CEo extends C2231201CEh implements C1CF1 {
    public final /* synthetic */ MediaBrowserServiceCompat LJ;

    @Override // X.C1CF4
    public void onCreate() {
        C2231301CEr c2231301CEr = new C2231301CEr(this.LJ, this);
        this.LIZIZ = c2231301CEr;
        c2231301CEr.onCreate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2231271CEo(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.LJ = mediaBrowserServiceCompat;
    }

    @Override // X.C1CF1
    public final void LJFF(final String str, final C2231261CEn<Parcel> c2231261CEn) {
        this.LJ.onLoadItem(str, new MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem>(str) { // from class: X.1CEx
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(MediaBrowserCompat.MediaItem mediaItem) {
                MediaBrowserCompat.MediaItem mediaItem2 = mediaItem;
                if (mediaItem2 == null) {
                    c2231261CEn.LIZ(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem2.writeToParcel(parcelObtain, 0);
                c2231261CEn.LIZ(parcelObtain);
            }
        });
    }
}
