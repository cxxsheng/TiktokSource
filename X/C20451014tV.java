package X;

import android.util.Pair;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20451014tV extends AbstractC517701tE {
    public static final C20451014tV LIZIZ = new C20451014tV();

    @Override // X.AbstractC517701tE
    public final boolean LIZJ() {
        return C20433614qh.LJJ();
    }

    @Override // X.AbstractC517701tE
    public final Pair<Integer, Boolean> LIZ() {
        Pair<Boolean, Boolean> pairH2;
        if (!C20433614qh.LJJ()) {
            return new Pair<>(-1, Boolean.FALSE);
        }
        boolean z = false;
        if (!C20433614qh.LJJ()) {
            Boolean bool = Boolean.FALSE;
            pairH2 = new Pair<>(bool, bool);
        } else {
            pairH2 = C20433614qh.LJI().H2(false);
        }
        if (((Boolean) pairH2.second).booleanValue()) {
            return new Pair<>(1, Boolean.TRUE);
        }
        if (((Boolean) pairH2.first).booleanValue()) {
            Long l = (Long) C20433614qh.LJI().LJJLIIIJ().second;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNull(l);
            if (jCurrentTimeMillis - l.longValue() > IMDBReconstructSetting.getDialogInterval()) {
                z = true;
            }
            return new Pair<>(2, Boolean.valueOf(z));
        }
        return new Pair<>(0, Boolean.FALSE);
    }

    @Override // X.AbstractC517701tE
    public final Pair<Long, Long> LIZIZ(long j) {
        if (!C20433614qh.LJJ()) {
            return new Pair<>(-1L, -1L);
        }
        return C20433614qh.LJI().LJJJJZ(j);
    }

    public final long LJ(Long l, boolean z) {
        return C20433614qh.LJIJI().a1(l, z);
    }

    @Override // X.AbstractC517701tE
    public final boolean LIZLLL(Function1<? super Boolean, Unit> callback, Function1<? super Integer, Unit> repairDBState, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(repairDBState, "repairDBState");
        if (!C20433614qh.LJJ()) {
            return false;
        }
        return C20433614qh.LJI().N2(callback, repairDBState, z);
    }
}
