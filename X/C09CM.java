package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource$tryPreLoadMore$1;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09CM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CM {
    public static final void LIZ(ILandscapeDataSource iLandscapeDataSource) {
        LandscapeDefaultDataSource landscapeDefaultDataSource;
        if ((iLandscapeDataSource instanceof LandscapeDefaultDataSource) && (landscapeDefaultDataSource = (LandscapeDefaultDataSource) iLandscapeDataSource) != null && LandscapeDefaultDataSource.LJII.getValue().booleanValue()) {
            LandscapeListData landscapeListData = landscapeDefaultDataSource.LIZIZ;
            if (landscapeListData != null && landscapeListData.LIZ() != null && landscapeListData.LIZIZ + 4 < landscapeListData.LIZ.size()) {
                return;
            }
            landscapeDefaultDataSource.LIZLLL = BuildersKt__Builders_commonKt.launch$default(C090C.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C09CN(CoroutineExceptionHandler.Key, landscapeDefaultDataSource)), null, new LandscapeDefaultDataSource$tryPreLoadMore$1(landscapeDefaultDataSource, SystemClock.elapsedRealtime(), null), 2, null);
        }
    }
}
