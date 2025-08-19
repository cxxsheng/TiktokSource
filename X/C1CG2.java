package X;

import X.C1CG5;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;

/* renamed from: X.1CG2, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CG2<T extends C1CG5> extends C2401091IsK<T> {
    public C1CG2(C1CG3 c1cg3) {
        super(c1cg3);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        MediaSessionCompat.LIZ(bundle);
        ((C1CG5) this.LIZ).LJIIJJI(uri, bundle);
    }
}
