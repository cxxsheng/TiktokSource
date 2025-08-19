package X;

import bolts.Task;
import com.ss.android.ugc.aweme.poi.api.PoiCouponApi;
import com.ss.android.ugc.aweme.poi.model.PoiJoinActivityResponse;

/* renamed from: X.0FyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411670FyM extends C0G80<PoiJoinActivityResponse> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        PoiCouponApi.LIZ.getJoinPoiActivity((String) objArr[0], ((Integer) objArr[1]).intValue()).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        return true;
    }
}
