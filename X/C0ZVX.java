package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZVX, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZVX extends AbstractC2271081Do7<IRoomEventHub, IECRoomEventHub> {
    public static final C0ZVX LIZIZ = new C0ZVX();

    @Override // X.AbstractC2271081Do7
    public final IECRoomEventHub LIZJ(IRoomEventHub iRoomEventHub) {
        final IRoomEventHub source = iRoomEventHub;
        Intrinsics.checkNotNullParameter(source, "source");
        return new IECRoomEventHub(source) { // from class: X.0ZNE
            public final MutableLiveData<Boolean> LIZ;
            public final MutableLiveData<Boolean> LIZIZ;
            public final MutableLiveData<Boolean> LIZJ;
            public final MutableLiveData<Pair<Integer, Integer>> LIZLLL;
            public final MutableLiveData<Boolean> LJ;
            public final MutableLiveData<String> LJFF;
            public final MutableLiveData<Boolean> LJI;
            public final MutableLiveData<Boolean> LJII;
            public final MutableLiveData<Boolean> LJIIIIZZ;
            public final MutableLiveData<Boolean> LJIIIZ;
            public final MutableLiveData<String> LJIIJ;
            public final MutableLiveData<Boolean> LJIIJJI;
            public final MutableLiveData<Boolean> LJIIL;
            public final MutableLiveData<Boolean> LJIILIIL;
            public final MutableLiveData<Boolean> LJIILJJIL;

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getFirstFrame() {
                return this.LJ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getLiveEnd() {
                return this.LJIIL;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlayComplete() {
                return this.LJI;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlayPrepared() {
                return this.LJIIIZ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlayResume() {
                return this.LJII;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlayerBlur() {
                return this.LJIILJJIL;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<String> getPlayerMediaError() {
                return this.LJIIJ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlayerMute() {
                return this.LJIIIIZZ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getPlaying() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getReleased() {
                return this.LIZJ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getReset() {
                return this.LJIILIIL;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<String> getSeiUpdate() {
                return this.LJFF;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> getStopped() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Pair<Integer, Integer>> getVideoSizeChanged() {
                return this.LIZLLL;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub
            public final MutableLiveData<Boolean> isSeiCropping() {
                return this.LJIIJJI;
            }

            {
                Intrinsics.checkNotNullParameter(source, "realHub");
                this.LIZ = source.getPlaying();
                this.LIZIZ = source.getStopped();
                this.LIZJ = source.getReleased();
                this.LIZLLL = source.getVideoSizeChanged();
                this.LJ = source.getFirstFrame();
                this.LJFF = source.getSeiUpdate();
                this.LJI = source.getPlayComplete();
                this.LJII = source.getPlayResume();
                this.LJIIIIZZ = source.getPlayerMute();
                this.LJIIIZ = source.getPlayPrepared();
                this.LJIIJ = source.getPlayerMediaError();
                this.LJIIJJI = source.isSeiCropping();
                this.LJIIL = source.getLiveEnd();
                this.LJIILIIL = source.getReset();
                this.LJIILJJIL = source.getPlayerBlur();
            }
        };
    }
}
