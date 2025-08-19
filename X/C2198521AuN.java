package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198521AuN extends C1363370lTQ {
    public AbstractC2194381Anh e;
    public final MutableLiveData<Object> c = new MutableLiveData<>();
    public final MutableLiveData<TrackPlayable> d = new MutableLiveData<>();
    public final C2198501AuL f = new InterfaceC2199061AvF() { // from class: X.1AuL
        @Override // X.InterfaceC2199061AvF
        public final void onBufferingUpdate(float f) {
        }

        @Override // X.InterfaceC2199061AvF
        public final void onCompletion() {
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

        @Override // X.InterfaceC2199061AvF
        public final void onError(C2195581Apd errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        }

        @Override // X.InterfaceC2199061AvF
        public final void onLoadStateChanged(LoadingState loadingState) {
            Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        }

        @Override // X.InterfaceC2199061AvF
        public final void onPlaybackStateChanged(PlaybackState currentState) {
            Intrinsics.checkNotNullParameter(currentState, "currentState");
        }

        @Override // X.InterfaceC2199061AvF
        public final void onPlayerInfoSet(IPlayable playable) {
            Intrinsics.checkNotNullParameter(playable, "playable");
        }

        @Override // X.InterfaceC2199061AvF
        public final void onSeekStateChanged(SeekState seekState) {
            Intrinsics.checkNotNullParameter(seekState, "seekState");
        }

        @Override // X.InterfaceC2199061AvF
        public final void onPlayableChanged(C2194581Ao1 playable) {
            Intrinsics.checkNotNullParameter(playable, "playable");
            C2198521AuN c2198521AuN = this.a;
            c2198521AuN.getClass();
            TrackPlayable trackPlayableLIZIZ = C2194621Ao5.LIZIZ(playable);
            if (trackPlayableLIZIZ != null) {
                c2198521AuN.d.postValue(trackPlayableLIZIZ);
            } else {
                c2198521AuN.c.postValue(new Object());
            }
        }
    };

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        AbstractC2194381Anh abstractC2194381Anh = this.e;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this.f);
        }
        super.onCleared();
    }
}
