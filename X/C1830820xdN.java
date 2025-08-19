package X;

import Y.ACallableS31S1200000_36;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830820xdN extends C0G80<BaseResponse> {
    public boolean a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(params)) {
            return false;
        }
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = params[1];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        this.a = ((Boolean) obj2).booleanValue();
        Object obj3 = params[2];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lab.model.DouLabType");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS31S1200000_36((DouLabType) obj3, (String) obj, this, 2), 0);
        return true;
    }
}
