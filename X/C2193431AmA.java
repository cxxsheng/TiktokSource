package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1AmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193431AmA extends C1363370lTQ {
    public AbstractC2194381Anh c;
    public TrackPlayable e;
    public final MutableLiveData<C2193331Am0> d = new MutableLiveData<>();
    public final C2193421Am9 f = new InterfaceC2193621AmT<C20300014Ol>() { // from class: X.1Am9
        @Override // X.InterfaceC2193621AmT
        public final void LIZJ(List<? extends Pair<String, ? extends C20300014Ol>> states) throws JSONException {
            TrackPlayable trackPlayable;
            C20300014Ol c20300014Ol;
            Intrinsics.checkNotNullParameter(states, "states");
            C2193431AmA c2193431AmA = this.LIZ;
            c2193431AmA.getClass();
            C2193771Ami c2193771Ami = C2193771Ami.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LongLyricCollectAndMoreViewModel#handleCollectStateChanged: collect_state_change latest=");
            sb.append(c2193431AmA.d.getValue());
            sb.append(" current=");
            sb.append(states);
            Pair<String, ? extends C20300014Ol> pair = null;
            c2193771Ami.LIZJ(StringBuilderCache.release(sb), null);
            C2193331Am0 value = c2193431AmA.d.getValue();
            if (value != null) {
                IPlayable iPlayable = value.LJFF;
                if ((iPlayable instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) iPlayable) != null) {
                    boolean z = value.LIZIZ;
                    int i = value.LIZJ;
                    String playId = iPlayable.getPlayId();
                    Iterator<? extends Pair<String, ? extends C20300014Ol>> it = states.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Pair<String, ? extends C20300014Ol> next = it.next();
                        if (Intrinsics.areEqual(next.getFirst(), playId)) {
                            pair = next;
                            break;
                        }
                    }
                    Pair<String, ? extends C20300014Ol> pair2 = pair;
                    if (pair2 != null && (c20300014Ol = (C20300014Ol) pair2.getSecond()) != null) {
                        if (c20300014Ol.LIZ != z || c20300014Ol.LIZIZ != i) {
                            c2193431AmA.Yk1(trackPlayable);
                        }
                    }
                }
            }
        }
    };

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LJ(this.f);
        }
    }

    public final void Yk1(TrackPlayable trackPlayable) {
        float f;
        C20300014Ol c20300014OlLIZ = C2193501AmH.LIZ(trackPlayable);
        boolean z = c20300014OlLIZ.LIZ;
        int i = c20300014OlLIZ.LIZIZ;
        if (C2194531Anw.LJIIZILJ(trackPlayable)) {
            f = 0.2f;
        } else {
            f = 1.0f;
        }
        this.d.postValue(new C2193331Am0(false, z, i, f, !C2194531Anw.LJIIZILJ(trackPlayable), trackPlayable));
    }
}
