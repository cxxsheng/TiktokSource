package X;

import android.media.browse.MediaBrowser;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;

/* renamed from: X.1IUE, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1IUE {
    public final IBinder LIZ = new Binder();

    public C1IUE() {
        if (Build.VERSION.SDK_INT >= 26) {
            final C1IUF c1iuf = new C1IUF(this);
            new C1IUH<T>(c1iuf) { // from class: X.1IUG
                @Override // android.media.browse.MediaBrowser.SubscriptionCallback
                public final void onError(String str, Bundle bundle) {
                    MediaSessionCompat.LIZ(bundle);
                    ((C1IUJ) this.LIZ).LIZLLL();
                }

                @Override // android.media.browse.MediaBrowser.SubscriptionCallback
                public final void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
                    MediaSessionCompat.LIZ(bundle);
                    ((C1IUJ) this.LIZ).LJ(list);
                }
            };
        } else {
            new C1IUH(new C1IUI(this));
        }
    }
}
