package com.bytedance.android.ad.tracker_c2s.storage;

import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import java.util.List;

/* loaded from: classes48.dex */
public interface IC2SEventStore {
    void LIZ(C2STrackEvent c2STrackEvent);

    List<C2STrackEvent> LIZIZ();

    void LIZJ();

    List<C2STrackEvent> LIZLLL();

    boolean LJ(C2STrackEvent c2STrackEvent);

    void LJFF(C2STrackEvent c2STrackEvent);

    List<C2STrackEvent> LJI(List<C2STrackEvent> list);

    void release();
}
