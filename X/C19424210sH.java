package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.Observable;

/* renamed from: X.10sH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19424210sH implements InterfaceC19424410sJ {
    public static final C19424210sH LIZIZ = new C19424210sH();
    public final /* synthetic */ InterfaceC19424410sJ LIZ;

    @Override // X.InterfaceC19424410sJ
    public final void LIZ(int i) {
        this.LIZ.LIZ(i);
    }

    @Override // X.InterfaceC19424410sJ
    public final void LIZIZ(String str) {
        this.LIZ.LIZIZ(str);
    }

    @Override // X.InterfaceC19424410sJ
    public final Observable<BaseResponse> LIZJ(Boolean bool, Integer num, boolean z) {
        return this.LIZ.LIZJ(bool, num, z);
    }

    public C19424210sH() {
        RelationService.INSTANCE.recommendService().LIZ();
        this.LIZ = ReduceRecommendServiceImpl.LIZ;
    }
}
