package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService;
import com.ss.android.ugc.aweme.payment.service.SeriesPlayAheadStatusUtilService;

/* renamed from: X.0u2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692490u2G implements ISeriesPlayAheadStatusUtilService {
    public static final C1692490u2G LIZIZ = new C1692490u2G();
    public final /* synthetic */ ISeriesPlayAheadStatusUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIJ(Aweme aweme, Integer num) {
        return this.LIZ.LJIIJ(aweme, num);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
    public final boolean LJIIJJI(Aweme aweme) {
        return this.LIZ.LJIIJJI(aweme);
    }

    public C1692490u2G() {
        ISeriesPlayAheadStatusUtilService iSeriesPlayAheadStatusUtilServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISeriesPlayAheadStatusUtilService.class, false);
        if (serviceFromMap != null) {
            iSeriesPlayAheadStatusUtilServiceLIZ = (ISeriesPlayAheadStatusUtilService) serviceFromMap;
        } else {
            iSeriesPlayAheadStatusUtilServiceLIZ = SeriesPlayAheadStatusUtilService.LIZ();
        }
        this.LIZ = iSeriesPlayAheadStatusUtilServiceLIZ == null ? new ISeriesPlayAheadStatusUtilService() { // from class: X.0u2H
            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LIZJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LJII(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LJIIIIZZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LJIIIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LJIIJ(Aweme aweme, Integer num) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesPlayAheadStatusUtilService
            public final boolean LJIIJJI(Aweme aweme) {
                return false;
            }
        } : iSeriesPlayAheadStatusUtilServiceLIZ;
    }
}
