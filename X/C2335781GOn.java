package X;

import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore;
import java.util.List;

/* renamed from: X.1GOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335781GOn implements IC2SEventStore {
    public final int LIZ;
    public IC2SEventStore LIZIZ;

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LIZJ() {
        this.LIZIZ.LIZJ();
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void release() {
        this.LIZIZ.release();
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LIZ(C2STrackEvent c2STrackEvent) {
        this.LIZIZ.LIZ(c2STrackEvent);
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final boolean LJ(C2STrackEvent c2STrackEvent) {
        return this.LIZIZ.LJ(c2STrackEvent);
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LJFF(C2STrackEvent c2STrackEvent) {
        this.LIZIZ.LJFF(c2STrackEvent);
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LJI(List<C2STrackEvent> list) {
        return this.LIZIZ.LJI(list);
    }

    public C2335781GOn(C2335661GOb c2335661GOb) {
        IC2SEventStore c2335761GOl;
        int i = c2335661GOb.LIZIZ.LIZJ;
        this.LIZ = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    c2335761GOl = null;
                } else {
                    c2335761GOl = new C2335821GOr();
                }
            } else {
                c2335761GOl = new C2335811GOq();
            }
        } else {
            c2335761GOl = new C2335761GOl();
        }
        this.LIZIZ = c2335761GOl;
    }
}
