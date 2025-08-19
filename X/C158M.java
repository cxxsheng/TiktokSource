package X;

import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158M, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158M implements InterfaceC2240921CgZ<NoticeResponse> {
    public final Integer LIZ;

    public C158M(Integer num) {
        this.LIZ = num;
    }

    @Override // X.InterfaceC2240921CgZ
    public final void onError(int i) {
        List<Integer> list = NoticeCountClearManager.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            numValueOf.intValue();
            String strLIZ = NoticeCountClearManager.LIZ(numValueOf.intValue());
            if (NoticeCountClearManager.LIZIZ().contains(strLIZ)) {
                NoticeCountClearManager.LIZIZ().erase(strLIZ);
            }
        }
    }

    @Override // X.InterfaceC2240921CgZ
    public final Object LIZ(int i, Object obj, String str) {
        NoticeResponse response = (NoticeResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getStatusCode() == 0) {
            List<Integer> list = NoticeCountClearManager.LIZ;
            NoticeCountClearManager.LJ(this.LIZ);
        }
        return response;
    }
}
