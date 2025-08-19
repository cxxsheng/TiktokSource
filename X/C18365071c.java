package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics;
import com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.071c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18365071c implements IVideoEventHub, InterfaceC18369071g {
    public final NextLiveData<Boolean> LIZ = new NextLiveData<>();
    public final NextLiveData<Boolean> LIZIZ = new NextLiveData<>();
    public final C18367071e LIZJ = new NextLiveData<Pair<? extends Boolean, ? extends Long>>() { // from class: X.071e
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        @Override // com.bytedance.ies.sdk.widgets.NextLiveData, androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setValue(java.lang.Object r4) {
            /*
                r3 = this;
                kotlin.Pair r4 = (kotlin.Pair) r4
                super.setValue(r4)
                X.071c r0 = r3.a
                com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Boolean> r2 = r0.LIZIZ
                if (r4 == 0) goto L20
                java.lang.Object r0 = r4.getFirst()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r1 = r0.booleanValue()
                r0 = 1
                if (r1 != r0) goto L20
            L18:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                r2.setValue(r0)
                return
            L20:
                r0 = 0
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C18367071e.setValue(java.lang.Object):void");
        }
    };
    public final NextLiveData<Pair<Integer, Integer>> LIZLLL = new NextLiveData<>();
    public final NextLiveData<String> LJ = new NextLiveData<>();
    public final NextLiveData<Boolean> LJFF;
    public final MutableLiveData<Boolean> LJI;
    public final MutableLiveData<Boolean> LJII;
    public final MutableLiveData<Boolean> LJIIIIZZ;
    public final NextLiveData<Boolean> LJIIIZ;
    public final MutableLiveData<Integer> LJIIJ;
    public final MutableLiveData<Map<String, String>> LJIIJJI;
    public final MutableLiveData<Boolean> LJIIL;
    public final MutableLiveData<Boolean> LJIILIIL;
    public final NextLiveData<Boolean> LJIILJJIL;
    public final MutableLiveData<Episode> LJIILL;
    public final MutableLiveData<Episode> LJIILLIIL;
    public final MutableLiveData<Episode> LJIIZILJ;
    public final MutableLiveData<Boolean> LJIJ;
    public final MutableLiveData<Boolean> LJIJI;
    public final MutableLiveData<Boolean> LJIJJ;
    public final MutableLiveData<Long> LJIJJLI;
    public final MutableLiveData<String> LJIL;
    public final NextLiveData<Boolean> LJJ;
    public final MutableLiveData<Boolean> LJJI;
    public final NextLiveData<Boolean> LJJIFFI;
    public final MutableLiveData<Pair<Boolean, Long>> LJJII;
    public Function1<? super ReplayVideoMetrics.Behavior, Unit> LJJIII;

    @Override // X.InterfaceC18369071g
    public final MutableLiveData<Map<String, String>> LIZ() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData getFirstFrame() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData getPlayPrepared() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData getPlayerMediaError() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData<Boolean> getPlayerMute() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData getPlaying() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.vs.IVideoEventHub
    public final MutableLiveData getVideoSizeChanged() {
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.071e] */
    public C18365071c() {
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        Boolean bool = Boolean.FALSE;
        nextLiveData.setValue(bool);
        this.LJFF = nextLiveData;
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        this.LJIIIZ = new NextLiveData<>();
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.LJIIJ = mutableLiveData;
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIIL = new MutableLiveData<>();
        this.LJIILIIL = new MutableLiveData<>();
        NextLiveData<Boolean> nextLiveData2 = new NextLiveData<>();
        nextLiveData2.setValue(bool);
        this.LJIILJJIL = nextLiveData2;
        this.LJIILL = new MutableLiveData<>();
        this.LJIILLIIL = new MutableLiveData<>();
        this.LJIIZILJ = new MutableLiveData<>();
        this.LJIJ = new MutableLiveData<>();
        this.LJIJI = new MutableLiveData<>();
        new MutableLiveData();
        this.LJIJJ = new MutableLiveData<>();
        this.LJIJJLI = new MutableLiveData<>();
        this.LJIL = new MutableLiveData<>();
        new MutableLiveData();
        new MutableLiveData();
        new MutableLiveData();
        this.LJJ = new NextLiveData<>();
        this.LJJI = new MutableLiveData<>();
        NextLiveData<Boolean> nextLiveData3 = new NextLiveData<>();
        nextLiveData3.setValue(bool);
        this.LJJIFFI = nextLiveData3;
        this.LJJII = new MutableLiveData<>();
    }
}
