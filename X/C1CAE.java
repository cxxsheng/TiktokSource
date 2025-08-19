package X;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;

/* renamed from: X.1CAE, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAE {
    public final C1CAC LIZ;
    public C1CAH LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CAC] */
    public C1CAE() {
        final C1CAG c1cag = new C1CAG(this);
        this.LIZ = new MediaBrowser.ConnectionCallback(c1cag) { // from class: X.1CAC
            public final T LIZ;

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                ((C1CA9) ((C1CAG) this.LIZ).LIZ).LIZ();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                C1CAG c1cag2 = (C1CAG) this.LIZ;
                C1CAH c1cah = c1cag2.LIZ.LIZIZ;
                if (c1cah != null) {
                    C1CAD c1cad = (C1CAD) c1cah;
                    c1cad.LJFF = null;
                    c1cad.LJI = null;
                    c1cad.LJII = null;
                    C1CAJ c1caj = c1cad.LIZLLL;
                    c1caj.getClass();
                    c1caj.s = new WeakReference<>(null);
                }
                ((C1CA9) c1cag2.LIZ).LIZ();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                MediaControllerCompat mediaControllerCompat;
                KeyEvent keyEvent;
                MediaSessionCompat.Token token;
                C1CAG c1cag2 = (C1CAG) this.LIZ;
                C1CAH c1cah = c1cag2.LIZ.LIZIZ;
                MediaSessionCompat.Token token2 = null;
                if (c1cah != null) {
                    C1CAD c1cad = (C1CAD) c1cah;
                    Bundle extras = ((MediaBrowser) c1cad.LIZIZ).getExtras();
                    if (extras != null) {
                        extras.getInt("extra_service_version", 0);
                        IBinder iBinderLIZ = C445490HSe.LIZ(extras, "extra_messenger");
                        if (iBinderLIZ != null) {
                            c1cad.LJFF = new C21756619yb(iBinderLIZ, c1cad.LIZJ);
                            c1cad.LJI = new Messenger(c1cad.LIZLLL);
                            C1CAJ c1caj = c1cad.LIZLLL;
                            Messenger messenger = c1cad.LJI;
                            c1caj.getClass();
                            c1caj.s = new WeakReference<>(messenger);
                            try {
                                C21756619yb c21756619yb = c1cad.LJFF;
                                Context context = c1cad.LIZ;
                                Messenger messenger2 = c1cad.LJI;
                                c21756619yb.getClass();
                                Bundle bundle = new Bundle();
                                bundle.putString("data_package_name", context.getPackageName());
                                bundle.putBundle("data_root_hints", c21756619yb.LIZIZ);
                                c21756619yb.LIZ(messenger2, 6, bundle);
                            } catch (RemoteException unused) {
                            }
                        }
                        InterfaceC2231631CFy interfaceC2231631CFyLLJJ = AbstractBinderC2231621CFx.LLJJ(C445490HSe.LIZ(extras, "extra_session_binder"));
                        if (interfaceC2231631CFyLLJJ != null) {
                            MediaSession.Token sessionToken = ((MediaBrowser) c1cad.LIZIZ).getSessionToken();
                            if (sessionToken != null) {
                                token = new MediaSessionCompat.Token(sessionToken, interfaceC2231631CFyLLJJ);
                            } else {
                                token = null;
                            }
                            c1cad.LJII = token;
                        }
                    }
                }
                C1CA9 c1ca9 = (C1CA9) c1cag2.LIZ;
                c1ca9.getClass();
                try {
                    Context context2 = c1ca9.LIZJ;
                    C1CAA c1caa = c1ca9.LJFF.LIZ;
                    if (c1caa.LJII == null) {
                        MediaSession.Token sessionToken2 = ((MediaBrowser) c1caa.LIZIZ).getSessionToken();
                        if (sessionToken2 != null) {
                            token2 = new MediaSessionCompat.Token(sessionToken2, null);
                        }
                        c1caa.LJII = token2;
                    }
                    mediaControllerCompat = new MediaControllerCompat(context2, c1caa.LJII);
                    keyEvent = (KeyEvent) c1ca9.LIZLLL.getParcelableExtra("android.intent.extra.KEY_EVENT");
                } catch (RemoteException unused2) {
                }
                if (keyEvent != null) {
                    ((MediaController) mediaControllerCompat.LIZ.LIZ).dispatchMediaButtonEvent(keyEvent);
                    c1ca9.LIZ();
                    return;
                }
                throw new IllegalArgumentException("KeyEvent may not be null");
            }

            {
                this.LIZ = c1cag;
            }
        };
    }
}
