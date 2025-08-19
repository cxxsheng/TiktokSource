package X;

import android.content.Context;
import android.media.session.MediaController;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;

/* renamed from: X.1CFT, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CFT extends MediaControllerCompat.MediaControllerImplApi21 {
    @Override // android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21, X.InterfaceC2231481CFj
    public AbstractC2201651AzQ LIZ() {
        MediaController.TransportControls transportControls = ((MediaController) this.LIZ).getTransportControls();
        if (transportControls != null) {
            return new C2231461CFh(transportControls);
        }
        return null;
    }

    public C1CFT(Context context, MediaSessionCompat.Token token) {
        super(context, token);
    }
}
