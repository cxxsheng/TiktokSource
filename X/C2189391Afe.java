package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Afe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189391Afe extends BaseUserPlaylistViewModel implements InterfaceC2199061AvF, IMusicQueueListener {
    public MDPageKey l;
    public final C2190531AhU j = new C2190531AhU(true);
    public final MutableLiveData<Pair<String, Boolean>> k = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4581m = true;
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel
    public final boolean Zk1() {
        return this.f4581m;
    }

    public final AbstractC2194381Anh dl1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.l;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel, X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        AbstractC2194381Anh abstractC2194381AnhDl1 = dl1();
        if (abstractC2194381AnhDl1 != null) {
            abstractC2194381AnhDl1.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381AnhDl12 = dl1();
        if (abstractC2194381AnhDl12 != null) {
            abstractC2194381AnhDl12.removeMusicQueueListener(this);
        }
        super.onCleared();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel
    public final void al1(MDPageKey mDPageKey) {
        super.al1(mDPageKey);
        this.l = mDPageKey;
        AbstractC2194381Anh abstractC2194381AnhDl1 = dl1();
        if (abstractC2194381AnhDl1 != null) {
            abstractC2194381AnhDl1.LJIJ(this);
        }
        AbstractC2194381Anh abstractC2194381AnhDl12 = dl1();
        if (abstractC2194381AnhDl12 != null) {
            abstractC2194381AnhDl12.addMusicQueueListener(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        boolean z;
        String first;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_PLAYING) {
            z = true;
        } else {
            z = false;
        }
        Pair<String, Boolean> value = this.k.getValue();
        if (value == null || (first = value.getFirst()) == null) {
            first = "";
        }
        this.k.setValue(new Pair<>(first, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
        boolean zBooleanValue;
        String id;
        Pair<String, Boolean> value = this.k.getValue();
        if (value != null) {
            zBooleanValue = value.getSecond().booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (interfaceC2195061Aon == null || (id = interfaceC2195061Aon.getId()) == null) {
            id = "";
        }
        this.k.setValue(new Pair<>(id, Boolean.valueOf(zBooleanValue)));
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel
    public final void bl1(SongListInfo songListInfo, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        if (C2189441Afj.LIZIZ(songListInfo)) {
            return;
        }
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
        HashMap map = new HashMap();
        map.put("group_type", "playlist");
        String id = songListInfo.getId();
        if (id == null) {
            id = "";
        }
        map.put("group_id", id);
        map.put("from_group_type", "user");
        map.put("from_group_id", AccountProxyService.userService().getCurUserId());
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        map.put("status", C0IIE.LIZIZ(z));
        MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParamsLIZ, null, i, map);
    }
}
