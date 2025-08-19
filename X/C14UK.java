package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMPopViewSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.OpenPushPopupWindowSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14UK, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UK implements InterfaceC19870312i2 {
    public static final C14UK LIZ = new C14UK();

    @Override // X.InterfaceC19870312i2
    public final boolean LIZ(C112J context, int i) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("priority: ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        Lazy lazy = ABIMPopViewSetting.LIZIZ;
        if (!((C20308914Rw) lazy.getValue()).LIZ()) {
            IMLog.i("not enable frequency, can show");
            return true;
        }
        int[] iArrLIZIZ = ((C20308914Rw) lazy.getValue()).LIZIZ();
        if (iArrLIZIZ != null && ArraysKt___ArraysKt.contains(iArrLIZIZ, i)) {
            IMLog.i("whiteList contains, can show");
            return true;
        }
        long j = C1754050vdY.LJ().LIZ.getLong("key_im_pop_view_show_time", 0L);
        long jLIZJ = ((C20308914Rw) lazy.getValue()).LIZJ();
        if (i == 50000) {
            lValueOf = Long.valueOf(C1754050vdY.LJ().LIZIZ.getLong("key_guide_center_guide_interval", Long.valueOf(jLIZJ).longValue()));
        } else {
            lValueOf = Long.valueOf(jLIZJ);
        }
        if (System.currentTimeMillis() - j >= lValueOf.longValue()) {
            IMLog.i("interval ok, can show");
            return true;
        }
        IMLog.i("whiteList or interval not ok, can not show");
        C1866710yZG.LJFF("intercept_pop_view", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("priority", String.valueOf(i))));
        return false;
    }

    @Override // X.InterfaceC19870312i2
    public final void LIZIZ(PopViewState fromState, PopViewState toState, int i) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == PopViewState.ON_SHOWED) {
            Lazy lazy = ABIMPopViewSetting.LIZIZ;
            if (((C20308914Rw) lazy.getValue()).LIZ()) {
                C1754050vdY.LJ().LIZ.storeLong("key_im_pop_view_show_time", System.currentTimeMillis());
                if (i == 50000) {
                    C1754050vdY.LJ().LIZIZ.storeLong("key_guide_center_guide_interval", Long.valueOf(((Number) OpenPushPopupWindowSetting.LIZJ.getValue()).longValue()).longValue());
                } else {
                    C1754050vdY.LJ().LIZIZ.storeLong("key_guide_center_guide_interval", Long.valueOf(((C20308914Rw) lazy.getValue()).LIZJ()).longValue());
                }
            }
        }
    }
}
