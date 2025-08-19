package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.service.ProfileSideBarServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852290XOu implements IProfileSideBarService {
    public static final C852290XOu LIZIZ = new C852290XOu();
    public final /* synthetic */ IProfileSideBarService LIZ;

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final Map<String, Class<? extends BaseSideBarCellComponent>> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ.LIZIZ(lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final InterfaceC853020XRp<JSONObject> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final <T> InterfaceC828980WXd<T> LIZLLL(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return this.LIZ.LIZLLL(sContext);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final int LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void LJFF(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ.LJFF(lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final <T> InterfaceC828980WXd<T> LJI(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return this.LIZ.LJI(sContext);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final C0XOZ getSideBarBridge() {
        return this.LIZ.getSideBarBridge();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final Class<? extends CommonPageFragment> getSideBarFragmentClazz() {
        return this.LIZ.getSideBarFragmentClazz();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void resetWidth() {
        this.LIZ.resetWidth();
    }

    public C852290XOu() {
        IProfileSideBarService iProfileSideBarServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileSideBarService.class, false);
        if (serviceFromMap != null) {
            iProfileSideBarServiceLJII = (IProfileSideBarService) serviceFromMap;
        } else {
            iProfileSideBarServiceLJII = ProfileSideBarServiceImpl.LJII();
        }
        this.LIZ = iProfileSideBarServiceLJII;
    }
}
