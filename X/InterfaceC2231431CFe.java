package X;

import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.List;

/* renamed from: X.1CFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public interface InterfaceC2231431CFe extends IInterface {
    void LJIILIIL(List<MediaSessionCompat.QueueItem> list);

    void LJIILJJIL();

    void LJJIIZI(Bundle bundle);

    void LJLI(CharSequence charSequence);

    void LJLLLL(MediaMetadataCompat mediaMetadataCompat);

    void LLIIZ(ParcelableVolumeInfo parcelableVolumeInfo);

    void LLILLIZIL(PlaybackStateCompat playbackStateCompat);

    void onEvent(String str, Bundle bundle);
}
