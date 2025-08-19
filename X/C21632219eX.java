package X;

import android.view.MotionEvent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService;
import com.ss.android.ugc.aweme.base.ui.bridge.ScrollableViewPagerBridgeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21632219eX implements IScrollableViewPagerBridgeService {
    public static final C21632219eX LIZIZ = new C21632219eX();
    public final /* synthetic */ IScrollableViewPagerBridgeService LIZ;

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.LIZ.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final void logD(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.logD(msg);
    }

    public C21632219eX() {
        IScrollableViewPagerBridgeService iScrollableViewPagerBridgeServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IScrollableViewPagerBridgeService.class, false);
        if (serviceFromMap != null) {
            iScrollableViewPagerBridgeServiceLIZJ = (IScrollableViewPagerBridgeService) serviceFromMap;
        } else {
            iScrollableViewPagerBridgeServiceLIZJ = ScrollableViewPagerBridgeServiceImpl.LIZJ();
        }
        this.LIZ = iScrollableViewPagerBridgeServiceLIZJ;
    }
}
