package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService;
import com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.PadLongVideoPlayPageType;
import com.ss.android.ugc.aweme.pad_impl.feed.lvideo.PadBusinessLongVideoServiceImpl;

/* renamed from: X.1DW4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DW4 implements IPadBusinessLongVideoService {
    public static final C1DW4 LIZIZ = new C1DW4();
    public final /* synthetic */ IPadBusinessLongVideoService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final void LIZ(boolean z) {
        this.LIZ.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final PadLongVideoPlayPageType LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final float LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    public C1DW4() {
        IPadBusinessLongVideoService iPadBusinessLongVideoServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessLongVideoService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessLongVideoServiceLJ = (IPadBusinessLongVideoService) serviceFromMap;
        } else {
            iPadBusinessLongVideoServiceLJ = PadBusinessLongVideoServiceImpl.LJ();
        }
        this.LIZ = iPadBusinessLongVideoServiceLJ;
    }
}
