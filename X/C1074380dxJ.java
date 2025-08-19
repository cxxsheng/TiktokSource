package X;

import Y.ACallableS119S0200000_24;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074380dxJ extends AbstractC1074370dxI {
    public int a;

    @Override // X.AbstractC1074370dxI
    public final void LJIILIIL(int i) {
    }

    @Override // X.AbstractC1074370dxI
    public final int LJIIJJI() {
        return this.a;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = ArraysKt___ArraysKt.singleOrNull(params) instanceof DiggRequestParams;
        if (!z) {
            ALog.e("ItemDiggModelV2", "使用新点赞接口，参数有误，速联系 luozhihao", new IllegalArgumentException("使用新点赞接口，参数有误，速联系 luozhihao"));
        }
        return z;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        DiggRequestParams diggRequestParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
            return false;
        }
        Object objSingleOrNull = ArraysKt___ArraysKt.singleOrNull(params);
        if (!(objSingleOrNull instanceof DiggRequestParams) || (diggRequestParams = (DiggRequestParams) objSingleOrNull) == null) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS119S0200000_24(this, diggRequestParams, 6), 0);
        return true;
    }
}
