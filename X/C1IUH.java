package X;

import X.C1IUK;
import android.media.browse.MediaBrowser;
import java.util.List;

/* renamed from: X.1IUH, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IUH<T extends C1IUK> extends MediaBrowser.SubscriptionCallback {
    public final T LIZ;

    public C1IUH(C1IUI c1iui) {
        this.LIZ = c1iui;
    }

    @Override // android.media.browse.MediaBrowser.SubscriptionCallback
    public final void onError(String str) {
        this.LIZ.onError();
    }

    @Override // android.media.browse.MediaBrowser.SubscriptionCallback
    public final void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
        this.LIZ.LIZ(list);
    }
}
