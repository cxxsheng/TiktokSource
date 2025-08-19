package X;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;

/* renamed from: X.1CFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public interface InterfaceC2231631CFy extends IInterface {
    CharSequence LJIJI();

    void LJJ();

    void LJJIIJ(int i);

    void LJJIJL();

    void LJJJJL();

    boolean LJJJJLL();

    ParcelableVolumeInfo LJJJJZI();

    void LJJJZ();

    void LJJLIIIJ(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper);

    void LJJLIIIJL(Bundle bundle, String str);

    void LJJZ(MediaDescriptionCompat mediaDescriptionCompat);

    void LJJZZIII(int i, int i2);

    void LJL();

    void LJLIIL(Bundle bundle, String str);

    void LJLJLJ(boolean z);

    void LJLLI(Bundle bundle, String str);

    void LJLLL(MediaDescriptionCompat mediaDescriptionCompat, int i);

    void LJLLLLLL();

    void LJLZ(Bundle bundle, String str);

    PendingIntent LLD();

    void LLF(InterfaceC2231431CFe interfaceC2231431CFe);

    void LLFF(int i, int i2);

    void LLIFFJFJJ(MediaDescriptionCompat mediaDescriptionCompat);

    void LLII(Uri uri, Bundle bundle);

    void LLIIIILZ(int i);

    boolean LLIIIZ(KeyEvent keyEvent);

    void LLIILII(long j);

    void LLIL(RatingCompat ratingCompat);

    void LLILZ(RatingCompat ratingCompat, Bundle bundle);

    void LLILZLL(InterfaceC2231431CFe interfaceC2231431CFe);

    void LLJ(Bundle bundle, String str);

    void LLJI(Uri uri, Bundle bundle);

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    PlaybackStateCompat getPlaybackState();

    void getQueue();

    void getRepeatMode();

    String getTag();

    void next();

    void pause();

    void play();

    void prepare();

    void previous();

    void rewind();

    void seekTo(long j);

    void setRepeatMode(int i);

    void stop();
}
