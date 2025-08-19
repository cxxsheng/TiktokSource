package X;

import android.content.Context;
import android.view.View;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IHomepageOptimizeService;
import com.ss.android.ugc.aweme.service.HomepageOptimizeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236081CXb implements IHomepageOptimizeService {
    public static final C2236081CXb LIZIZ = new C2236081CXb();
    public final /* synthetic */ IHomepageOptimizeService LIZ;

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final String LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZJ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final NitaSchdulerType LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final Integer LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final View LJII(Context context, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJII(context, eventType);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final View LJIIIZ(int i, Context context, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIIIZ(i, context, tabId);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final INitaView LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final View LJIIJJI(Context context, String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return this.LIZ.LJIIJJI(context, channelName);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageOptimizeService
    public final void preload() {
        this.LIZ.preload();
    }

    public C2236081CXb() {
        IHomepageOptimizeService iHomepageOptimizeServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageOptimizeService.class, false);
        if (serviceFromMap != null) {
            iHomepageOptimizeServiceLJIIL = (IHomepageOptimizeService) serviceFromMap;
        } else {
            iHomepageOptimizeServiceLJIIL = HomepageOptimizeServiceImpl.LJIIL();
        }
        this.LIZ = iHomepageOptimizeServiceLJIIL;
    }
}
