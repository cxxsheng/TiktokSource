package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* renamed from: X.0ocq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484530ocq extends C1449260nhx<C0B36> implements InterfaceC955060aqr {
    public C1484530ocq() {
        super(((ILiveService) ServiceManager.LJIIJ(ILiveService.class)).getLiveOntologyRecord());
    }

    @Override // X.InterfaceC955060aqr
    public final String getEnterFromMerge() {
        C0B36 c0b36 = (C0B36) this.LIZ;
        if (c0b36 != null) {
            return c0b36.getEnterFromMerge();
        }
        return null;
    }
}
