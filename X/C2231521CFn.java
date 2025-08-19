package X;

import android.app.PendingIntent;
import android.content.Context;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.1CFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231521CFn implements InterfaceC2231591CFu {
    public final Object LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public boolean LIZJ;
    public final RemoteCallbackList<InterfaceC2231431CFe> LIZLLL = new RemoteCallbackList<>();
    public PlaybackStateCompat LJ;
    public MediaMetadataCompat LJFF;

    @Override // X.InterfaceC2231591CFu
    public void LIZ(C1CF6 c1cf6) {
    }

    @Override // X.InterfaceC2231591CFu
    public C1CF6 LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC2231591CFu
    public final PlaybackStateCompat getPlaybackState() {
        return this.LJ;
    }

    public C2231521CFn(Context context, String str) {
        MediaSession mediaSession = new MediaSession(context, str);
        this.LIZ = mediaSession;
        this.LIZIZ = new MediaSessionCompat.Token(mediaSession.getSessionToken(), new AbstractBinderC2231621CFx() { // from class: X.1CFm
            @Override // X.InterfaceC2231631CFy
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJJZ() {
            }

            @Override // X.InterfaceC2231631CFy
            public final void getQueue() {
            }

            @Override // X.InterfaceC2231631CFy
            public final CharSequence LJIJI() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJ() {
                this.a.getClass();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJJJL() {
                this.a.getClass();
            }

            @Override // X.InterfaceC2231631CFy
            public final boolean LJJJJLL() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final ParcelableVolumeInfo LJJJJZI() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJL() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLLLLLL() {
                this.a.getClass();
            }

            @Override // X.InterfaceC2231631CFy
            public final PendingIntent LLD() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final long getFlags() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final String getPackageName() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void getRepeatMode() {
                this.a.getClass();
            }

            @Override // X.InterfaceC2231631CFy
            public final String getTag() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void next() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void pause() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void play() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void prepare() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void previous() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void rewind() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void stop() {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final PlaybackStateCompat getPlaybackState() {
                C2231521CFn c2231521CFn = this.a;
                return MediaSessionCompat.LIZIZ(c2231521CFn.LJ, c2231521CFn.LJFF);
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJIIJ(int i) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJZ(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLJLJ(boolean z) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLIFFJFJJ(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLIIIILZ(int i) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final boolean LLIIIZ(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLIILII(long j) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLIL(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLILZLL(InterfaceC2231431CFe interfaceC2231431CFe) {
                this.a.LIZLLL.unregister(interfaceC2231431CFe);
            }

            @Override // X.InterfaceC2231631CFy
            public final void seekTo(long j) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void setRepeatMode(int i) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLF(InterfaceC2231431CFe interfaceC2231431CFe) {
                C2231521CFn c2231521CFn = this.a;
                if (!c2231521CFn.LIZJ) {
                    String str2 = null;
                    if (Build.VERSION.SDK_INT < 24) {
                        c2231521CFn.getClass();
                    } else {
                        Object obj = c2231521CFn.LIZ;
                        try {
                            str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getCallingPackage", new Class[0]), obj, new Object[0]);
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        }
                        if (str2 == null) {
                        }
                        this.a.LIZLLL.register(interfaceC2231431CFe, new C1CF6(str2, Binder.getCallingPid(), Binder.getCallingUid()));
                    }
                    str2 = "android.media.session.MediaController";
                    this.a.LIZLLL.register(interfaceC2231431CFe, new C1CF6(str2, Binder.getCallingPid(), Binder.getCallingUid()));
                }
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJLIIIJL(Bundle bundle, String str2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJZZIII(int i, int i2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLIIL(Bundle bundle, String str2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLLI(Bundle bundle, String str2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLLL(MediaDescriptionCompat mediaDescriptionCompat, int i) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJLZ(Bundle bundle, String str2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLFF(int i, int i2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLII(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLILZ(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLJ(Bundle bundle, String str2) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LLJI(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // X.InterfaceC2231631CFy
            public final void LJJLIIIJ(String str2, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }
        });
    }
}
