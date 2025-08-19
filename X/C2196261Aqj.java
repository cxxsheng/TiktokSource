package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;

/* renamed from: X.1Aqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196261Aqj extends C1363370lTQ {
    public final MutableLiveData<C2196821Ard> c = new MutableLiveData<>();

    public final void Yk1(Track track) {
        String formatUri;
        CharSequence charSequenceLJI = C2194571Ao0.LJI(track);
        String allArtistName = track.getAllArtistName(" / ");
        C2370051HjM c2370051HjM = new C2370051HjM();
        UrlInfo urlCover = track.getAlbum().getUrlCover();
        if (urlCover == null || (formatUri = urlCover.getFormatUri(c2370051HjM)) == null) {
            formatUri = "";
        }
        this.c.postValue(new C2196821Ard(charSequenceLJI, allArtistName, formatUri));
    }
}
