package X;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService;
import com.ss.android.ugc.aweme.pad_impl.device_connect.ContinuePlayToastServiceImpl;

/* renamed from: X.15Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20520115Bc implements ContinuePlayService {
    public static final C20520115Bc LIZIZ = new C20520115Bc();
    public final /* synthetic */ ContinuePlayService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final LiveData<C20520415Bf> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean hasPadDevice() {
        return this.LIZ.hasPadDevice();
    }

    public C20520115Bc() {
        ContinuePlayService continuePlayServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ContinuePlayService.class, false);
        if (serviceFromMap != null) {
            continuePlayServiceLJFF = (ContinuePlayService) serviceFromMap;
        } else {
            continuePlayServiceLJFF = ContinuePlayToastServiceImpl.LJFF();
        }
        this.LIZ = continuePlayServiceLJFF;
    }
}
