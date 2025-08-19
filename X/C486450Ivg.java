package X;

import com.bytedance.bdp.serviceapi.defaults.event.BdpTrackerObserverService;
import com.bytedance.bdp.serviceapi.defaults.event.IBdpTrackerObserver;

/* renamed from: X.0Ivg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486450Ivg implements BdpTrackerObserverService {
    public C486420Ivd a;

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpTrackerObserverService
    public final IBdpTrackerObserver getBdpTrackerObserver() {
        if (this.a == null) {
            this.a = new C486420Ivd();
        }
        return this.a;
    }
}
