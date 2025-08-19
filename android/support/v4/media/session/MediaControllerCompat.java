package android.support.v4.media.session;

import X.AbstractBinderC2231621CFx;
import X.AbstractC2201651AzQ;
import X.C1CFT;
import X.C1CFV;
import X.C1CFZ;
import X.C2231451CFg;
import X.C445490HSe;
import X.InterfaceC2231481CFj;
import X.InterfaceC2231631CFy;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.session.MediaSessionCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public final class MediaControllerCompat {
    public final C1CFT LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public final HashSet<C1CFV> LIZJ = new HashSet<>();

    public final AbstractC2201651AzQ LIZIZ() {
        return this.LIZ.LIZ();
    }

    public static class MediaControllerImplApi21 implements InterfaceC2231481CFj {
        public final Object LIZ;
        public final Object LIZIZ = new Object();
        public final List<C1CFV> LIZJ = new ArrayList();
        public final HashMap<C1CFV, C1CFZ> LIZLLL = new HashMap<>();
        public final MediaSessionCompat.Token LJ;

        @Override // X.InterfaceC2231481CFj
        public AbstractC2201651AzQ LIZ() {
            MediaController.TransportControls transportControls = ((MediaController) this.LIZ).getTransportControls();
            if (transportControls != null) {
                return new C2231451CFg(transportControls);
            }
            return null;
        }

        public final void LIZIZ() {
            if (this.LJ.b == null) {
                return;
            }
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                C1CFV c1cfv = (C1CFV) it.next();
                C1CFZ c1cfz = new C1CFZ(c1cfv);
                this.LIZLLL.put(c1cfv, c1cfz);
                c1cfv.c = c1cfz;
                try {
                    this.LJ.b.LLF(c1cfz);
                    c1cfv.LIZJ(null, 13, null);
                } catch (RemoteException unused) {
                }
            }
            ((ArrayList) this.LIZJ).clear();
        }

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            public final WeakReference<MediaControllerImplApi21> a;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.a = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.a.get();
                if (mediaControllerImplApi21 != null && bundle != null) {
                    synchronized (mediaControllerImplApi21.LIZIZ) {
                        mediaControllerImplApi21.LJ.b = AbstractBinderC2231621CFx.LLJJ(C445490HSe.LIZ(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
                        mediaControllerImplApi21.LJ.c = bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE");
                        mediaControllerImplApi21.LIZIZ();
                    }
                }
            }
        }

        public final void LIZLLL(C1CFV c1cfv) {
            ((MediaController) this.LIZ).unregisterCallback(c1cfv.a);
            synchronized (this.LIZIZ) {
                if (this.LJ.b != null) {
                    try {
                        C1CFZ c1cfzRemove = this.LIZLLL.remove(c1cfv);
                        if (c1cfzRemove != null) {
                            c1cfv.c = null;
                            this.LJ.b.LLILZLL(c1cfzRemove);
                        }
                    } catch (RemoteException unused) {
                    }
                } else {
                    ((ArrayList) this.LIZJ).remove(c1cfv);
                }
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.LJ = token;
            MediaController mediaController = new MediaController(context, (MediaSession.Token) token.a);
            this.LIZ = mediaController;
            if (token.b == null) {
                mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
            }
        }

        public final void LIZJ(C1CFV c1cfv, Handler handler) {
            ((MediaController) this.LIZ).registerCallback(c1cfv.a, handler);
            synchronized (this.LIZIZ) {
                if (this.LJ.b != null) {
                    C1CFZ c1cfz = new C1CFZ(c1cfv);
                    this.LIZLLL.put(c1cfv, c1cfz);
                    c1cfv.c = c1cfz;
                    try {
                        this.LJ.b.LLF(c1cfz);
                        c1cfv.LIZJ(null, 13, null);
                    } catch (RemoteException unused) {
                    }
                } else {
                    c1cfv.c = null;
                    ((ArrayList) this.LIZJ).add(c1cfv);
                }
            }
        }
    }

    public final PlaybackStateCompat LIZ() {
        C1CFT c1cft = this.LIZ;
        InterfaceC2231631CFy interfaceC2231631CFy = c1cft.LJ.b;
        if (interfaceC2231631CFy != null) {
            try {
                return interfaceC2231631CFy.getPlaybackState();
            } catch (RemoteException unused) {
            }
        }
        PlaybackState playbackState = ((MediaController) c1cft.LIZ).getPlaybackState();
        if (playbackState != null) {
            return PlaybackStateCompat.LIZ(playbackState);
        }
        return null;
    }

    public MediaControllerCompat(final Context context, final MediaSessionCompat.Token token) {
        if (token != null) {
            this.LIZIZ = token;
            if (Build.VERSION.SDK_INT >= 24) {
                this.LIZ = new C1CFT(context, token) { // from class: X.1CFY
                    @Override // X.C1CFT, android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21, X.InterfaceC2231481CFj
                    public final AbstractC2201651AzQ LIZ() {
                        final MediaController.TransportControls transportControls = ((MediaController) this.LIZ).getTransportControls();
                        if (transportControls != null) {
                            return new C2231461CFh(transportControls) { // from class: X.1CFi
                            };
                        }
                        return null;
                    }
                };
                return;
            } else {
                this.LIZ = new C1CFT(context, token);
                return;
            }
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public MediaControllerCompat(final Context context, MediaSessionCompat mediaSessionCompat) {
        C1CFT c1cft;
        if (mediaSessionCompat != null) {
            final MediaSessionCompat.Token sessionToken = mediaSessionCompat.getSessionToken();
            this.LIZIZ = sessionToken;
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    c1cft = new C1CFT(context, sessionToken) { // from class: X.1CFY
                        @Override // X.C1CFT, android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21, X.InterfaceC2231481CFj
                        public final AbstractC2201651AzQ LIZ() {
                            final Object transportControls = ((MediaController) this.LIZ).getTransportControls();
                            if (transportControls != null) {
                                return new C2231461CFh(transportControls) { // from class: X.1CFi
                                };
                            }
                            return null;
                        }
                    };
                } else {
                    c1cft = new C1CFT(context, sessionToken);
                }
            } catch (RemoteException unused) {
                c1cft = null;
            }
            this.LIZ = c1cft;
            return;
        }
        throw new IllegalArgumentException("session must not be null");
    }
}
