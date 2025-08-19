package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336910kmk extends ViewModel {
    public final HashMap<String, C1336920kml> a = new HashMap<>();
    public final MutableLiveData<MusicDetailCollectBubbleDismissEvent> b;
    public MusicDetailFragmentData c;

    public C1336910kmk() {
        MutableLiveData<MusicDetailCollectBubbleDismissEvent> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(MusicDetailCollectBubbleDismissEvent.Default);
        this.b = mutableLiveData;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Collection<C1336920kml> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1336920kml c1336920kml : collectionValues) {
            ((ArrayList) c1336920kml.c).clear();
            ((C2244551CmQ) c1336920kml.d.getValue()).unBindView();
            ((C2244551CmQ) c1336920kml.d.getValue()).unBindModel();
            EventBusWrapper.unregister(c1336920kml);
        }
        this.a.clear();
    }

    public final void bl1(MusicDetailCollectBubbleDismissEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.b.setValue(event);
    }

    public final void Yk1(MusicDetail musicDetail, InterfaceC1337020kmv listener) {
        Intrinsics.checkNotNullParameter(musicDetail, "musicDetail");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MusicDetailFragmentData musicDetailFragmentData = this.c;
        if (musicDetailFragmentData == null) {
            return;
        }
        C1336920kml c1336920kmlAl1 = al1(musicDetail, musicDetailFragmentData);
        if (!((ArrayList) c1336920kmlAl1.c).contains(listener)) {
            ((ArrayList) c1336920kmlAl1.c).add(listener);
        }
    }

    public final C1336920kml al1(MusicDetail musicDetail, MusicDetailFragmentData musicDetailFragmentData) {
        String mid;
        HashMap<String, C1336920kml> map = this.a;
        MDMusic mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI == null || (mid = mDMusicLJJLIIIJLJLI.getMid()) == null) {
            mid = "";
        }
        C1336920kml c1336920kml = map.get(mid);
        if (c1336920kml == null) {
            c1336920kml = new C1336920kml(musicDetail, musicDetailFragmentData);
            map.put(mid, c1336920kml);
        }
        return c1336920kml;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(final android.app.Activity r23, final int r24, com.ss.android.ugc.aweme.music.model.MusicDetail r25) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1336910kmk.Zk1(android.app.Activity, int, com.ss.android.ugc.aweme.music.model.MusicDetail):void");
    }
}
