package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.AddToPlaylistFromList;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemPlayParams;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190471AhO extends C1363370lTQ {
    public String i;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4583m;
    public boolean n;
    public final MutableLiveData<List<C2189341AfZ>> c = new MutableLiveData<>();
    public final MutableLiveData<Object> d = new MutableLiveData<>();
    public final MutableLiveData<Object> e = new MutableLiveData<>();
    public final MutableLiveData<Triple<SongListInfo, List<String>, Boolean>> f = new MutableLiveData<>();
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public Boolean h = Boolean.TRUE;
    public Long j = 0L;

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        super.onCleared();
    }

    public C2190471AhO() {
        EventBusWrapper.register(this);
    }

    public final void Zk1(String playlistId, List<DspMusicItemStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(list, "list");
        if (!this.n) {
            return;
        }
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String musicId = ((DspMusicItemStruct) it.next()).getMusicId();
            if (musicId == null) {
                musicId = "";
            }
            MiniLunaLoggerUtil.LJIJ(musicId, z, playlistId, AddToPlaylistFromList.MY_FAVORITE, null, miniLunaCommonParamsLIZ);
        }
    }

    public final void Yk1(DspMusicItemStruct dspMusicItemStruct, boolean z, int i) {
        String groupPaymentType;
        String groupPlayableLevel;
        String groupDownloadLevel;
        String lyricType;
        String string;
        MiniLunaPlayParams playParams;
        String requestId;
        Integer withTranslation;
        MiniLunaPlayParams playParams2;
        MiniLunaPlayParams playParams3;
        MiniLunaPlayParams playParams4;
        if (!this.n) {
            return;
        }
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
        HashMap map = new HashMap();
        map.put("group_type", C2188451Ae8.LIZ(dspMusicItemStruct.getMediaType()));
        String musicId = dspMusicItemStruct.getMusicId();
        String str = "";
        if (musicId == null) {
            musicId = "";
        }
        map.put("group_id", musicId);
        String originalId = dspMusicItemStruct.getOriginalId();
        if (originalId == null) {
            originalId = "";
        }
        map.put("song_id", originalId);
        map.put("from_group_type", "playlist");
        String str2 = this.f4583m;
        if (str2 == null) {
            str2 = "";
        }
        map.put("from_group_id", str2);
        map.put("media_type", dspMusicItemStruct.getMediaType().getServerValue());
        map.put("status", C0IIE.LIZIZ(z));
        DspMusicItemPlayParams playEventParams = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams == null || (playParams4 = playEventParams.getPlayParams()) == null || (groupPaymentType = playParams4.getGroupPaymentType()) == null) {
            groupPaymentType = "";
        }
        map.put("group_payment_level", groupPaymentType);
        DspMusicItemPlayParams playEventParams2 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams2 == null || (playParams3 = playEventParams2.getPlayParams()) == null || (groupPlayableLevel = playParams3.getGroupPlayableLevel()) == null) {
            groupPlayableLevel = "";
        }
        map.put("group_playable_level", groupPlayableLevel);
        DspMusicItemPlayParams playEventParams3 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams3 == null || (playParams2 = playEventParams3.getPlayParams()) == null || (groupDownloadLevel = playParams2.getGroupDownloadLevel()) == null) {
            groupDownloadLevel = "";
        }
        map.put("group_download_level", groupDownloadLevel);
        DspMusicItemPlayParams playEventParams4 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams4 == null || (lyricType = playEventParams4.getLyricType()) == null) {
            lyricType = "";
        }
        map.put("lyric_type", lyricType);
        DspMusicItemPlayParams playEventParams5 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams5 == null || (withTranslation = playEventParams5.getWithTranslation()) == null || (string = withTranslation.toString()) == null) {
            string = "";
        }
        map.put("with_translation", string);
        DspMusicItemPlayParams playEventParams6 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams6 != null && (requestId = playEventParams6.getRequestId()) != null) {
            str = requestId;
        }
        map.put("request_id", str);
        DspMusicItemPlayParams playEventParams7 = dspMusicItemStruct.getPlayEventParams();
        MiniLunaPlayParams playParams5 = null;
        if (playEventParams7 != null) {
            playParams = playEventParams7.getPlayParams();
        } else {
            playParams = null;
        }
        MiniLunaLoggerUtil.LJIIJJI(miniLunaCommonParamsLIZ, playParams, i, map);
        DspMusicItemPlayParams playEventParams8 = dspMusicItemStruct.getPlayEventParams();
        if (playEventParams8 != null) {
            playParams5 = playEventParams8.getPlayParams();
        }
        MiniLunaLoggerUtil.LJIIIIZZ(miniLunaCommonParamsLIZ, playParams5, map);
    }
}
