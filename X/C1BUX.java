package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService;
import com.ss.android.ugc.aweme.homepage.tab.business.bottom.HomeBottomTabServiceImpl;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BUX implements IHomeBottomTabService {
    public static final C1BUX LIZIZ = new C1BUX();
    public final /* synthetic */ IHomeBottomTabService LIZ;

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final int LIZIZ(Boolean bool, boolean z, boolean z2) {
        return this.LIZ.LIZIZ(bool, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void LJ(Context context, String tabType, MainTab mainTab) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ.LJ(context, tabType, mainTab);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final InterfaceC2210261BVt LJFF(C2210251BVs bottomTab, String tabType, boolean z) {
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return this.LIZ.LJFF(bottomTab, tabType, z);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void LJI(long j) {
        this.LIZ.LJI(j);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final String LJII(String str) {
        return this.LIZ.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void logE(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.logE(msg);
    }

    public C1BUX() {
        IHomeBottomTabService iHomeBottomTabServiceLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeBottomTabService.class, false);
        if (serviceFromMap != null) {
            iHomeBottomTabServiceLJIIIZ = (IHomeBottomTabService) serviceFromMap;
        } else {
            iHomeBottomTabServiceLJIIIZ = HomeBottomTabServiceImpl.LJIIIZ();
        }
        this.LIZ = iHomeBottomTabServiceLJIIIZ;
    }
}
