package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10G3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10G3 implements IPadHomepageGridService {
    public static final C10G3 LIZIZ = new C10G3();
    public final /* synthetic */ IPadHomepageGridService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZ(Fragment fragment, String eventType, Function1 listener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(fragment, eventType, listener);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final C817380VvB LIZIZ(PadHomepageGridStyle gridStyle, int i, boolean z, Context context, BreakPointClass breakPointClass) {
        Intrinsics.checkNotNullParameter(gridStyle, "gridStyle");
        return this.LIZ.LIZIZ(gridStyle, i, z, context, breakPointClass);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final void LIZLLL(QContext qContext, Fragment fragment, String eventType, boolean z, Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZLLL(qContext, fragment, eventType, z, listener);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    public C10G3() {
        IPadHomepageGridService iPadHomepageGridServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadHomepageGridService.class, false);
        if (serviceFromMap != null) {
            iPadHomepageGridServiceLJFF = (IPadHomepageGridService) serviceFromMap;
        } else {
            iPadHomepageGridServiceLJFF = PadHomepageGridServiceImpl.LJFF();
        }
        this.LIZ = iPadHomepageGridServiceLJFF;
    }
}
