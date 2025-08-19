package X;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.IMultiTabService;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabServiceImp;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7Q, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E7Q implements IMultiTabService {
    public static final C1E7Q LIZIZ = new C1E7Q();
    public final /* synthetic */ IMultiTabService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZIZ(Fragment fragment) {
        return this.LIZ.LIZIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final int LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZLLL(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    @Deprecated(message = "废弃")
    public final C2208411BOq LJ(String str) {
        return this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LJFF(boolean z) {
        return this.LIZ.LJFF(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final void LJII(Fragment curFragment) {
        Intrinsics.checkNotNullParameter(curFragment, "curFragment");
        this.LIZ.LJII(curFragment);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IMultiTabService
    public final void onConfigurationChanged(Configuration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.onConfigurationChanged(config);
    }

    public C1E7Q() {
        IMultiTabService iMultiTabServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMultiTabService.class, false);
        if (serviceFromMap != null) {
            iMultiTabServiceLJIIIIZZ = (IMultiTabService) serviceFromMap;
        } else {
            iMultiTabServiceLJIIIIZZ = MultiTabServiceImp.LJIIIIZZ();
        }
        this.LIZ = iMultiTabServiceLJIIIIZZ;
    }
}
