package X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.core.util.Pair;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1CEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231201CEh implements C1CF4, InterfaceC2231371CEy {
    public final List<Bundle> LIZ = new ArrayList();
    public C2231291CEq LIZIZ;
    public Messenger LIZJ;
    public final /* synthetic */ MediaBrowserServiceCompat LIZLLL;

    @Override // X.C1CF4
    public C1CF6 LIZ() {
        C2231181CEf c2231181CEf = this.LIZLLL.c;
        if (c2231181CEf != null) {
            return c2231181CEf.b;
        }
        throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
    }

    @Override // X.C1CF4
    public Bundle LJ() {
        if (this.LIZJ == null) {
            return null;
        }
        C2231181CEf c2231181CEf = this.LIZLLL.c;
        if (c2231181CEf != null) {
            if (c2231181CEf.c == null) {
                return null;
            }
            return new Bundle(this.LIZLLL.c.c);
        }
        throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
    }

    public C2231201CEh(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.LIZLLL = mediaBrowserServiceCompat;
    }

    public void LJII(Bundle bundle, String str) {
        this.LIZIZ.notifyChildrenChanged(str);
    }

    @Override // X.InterfaceC2231371CEy
    public final void LIZIZ(final String str, final C2231261CEn<List<Parcel>> c2231261CEn) {
        this.LIZLLL.onLoadChildren(str, new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: X.1CEk
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                List<MediaBrowserCompat.MediaItem> list2 = list;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list2) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                c2231261CEn.LIZ(arrayList);
            }
        });
    }

    public final void LJI(C2231181CEf c2231181CEf, String str, Bundle bundle) {
        List<Pair<IBinder, Bundle>> list = c2231181CEf.e.get(str);
        if (list != null) {
            for (Pair<IBinder, Bundle> pair : list) {
                if (C1CAM.LIZIZ(bundle, pair.second)) {
                    this.LIZLLL.performLoadChildren(str, c2231181CEf, pair.second, bundle);
                }
            }
        }
    }

    @Override // X.InterfaceC2231371CEy
    public final C1CF5 LIZLLL(int i, String str, Bundle bundle) {
        Bundle bundle2;
        IBinder iBinderAsBinder;
        Bundle bundle3 = null;
        if (bundle != null && bundle.getInt("extra_client_version", 0) != 0) {
            bundle.remove("extra_client_version");
            this.LIZJ = new Messenger(this.LIZLLL.d);
            bundle2 = new Bundle();
            bundle2.putInt("extra_service_version", 2);
            C445490HSe.LIZIZ(bundle2, "extra_messenger", this.LIZJ.getBinder());
            MediaSessionCompat.Token token = this.LIZLLL.e;
            if (token != null) {
                InterfaceC2231631CFy interfaceC2231631CFy = token.b;
                if (interfaceC2231631CFy == null) {
                    iBinderAsBinder = null;
                } else {
                    iBinderAsBinder = interfaceC2231631CFy.asBinder();
                }
                C445490HSe.LIZIZ(bundle2, "extra_session_binder", iBinderAsBinder);
            } else {
                ((ArrayList) this.LIZ).add(bundle2);
            }
        } else {
            bundle2 = null;
        }
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.LIZLLL;
        mediaBrowserServiceCompat.c = new C2231181CEf(mediaBrowserServiceCompat, str, -1, i, bundle, null);
        MediaBrowserServiceCompat.BrowserRoot browserRootOnGetRoot = this.LIZLLL.onGetRoot(str, i, bundle);
        this.LIZLLL.c = null;
        if (browserRootOnGetRoot == null) {
            return null;
        }
        if (bundle2 != null) {
            bundle3 = bundle2;
        }
        return new C1CF5(bundle3);
    }
}
