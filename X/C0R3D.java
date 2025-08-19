package X;

import android.text.format.DateUtils;
import android.util.LongSparseArray;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3D, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3D implements InterfaceC696770REq {
    public final InterfaceC700130RRo a;
    public final C0R3E b;
    public final int c;
    public final Function0<Boolean> d;
    public final LongSparseArray<Boolean> e;
    public long f;

    public final long LIZ() {
        if (this.f == -1) {
            this.f = this.b.getAutoApplyStickerTime(0L);
        }
        return this.f;
    }

    public C0R3D(InterfaceC700130RRo stickerDataManager, C0R3E stickerPreferences) {
        int iLIZJ = C701110RVi.LIZJ(stickerDataManager);
        AFLambdaS314S0000000_16 externalCondition = AFLambdaS314S0000000_16.get$arr$(666);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerPreferences, "stickerPreferences");
        Intrinsics.checkNotNullParameter(externalCondition, "externalCondition");
        this.a = stickerDataManager;
        this.b = stickerPreferences;
        this.c = iLIZJ;
        this.d = externalCondition;
        this.e = new LongSparseArray<>();
        this.f = -1L;
    }

    @Override // X.InterfaceC696770REq
    public final boolean LLJLIL(int i, int i2, Effect effect) {
        boolean zIsToday;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.a.getCurrentEffect() != null) {
            return false;
        }
        Boolean bool = this.e.get(LIZ());
        if (bool != null) {
            zIsToday = bool.booleanValue();
        } else {
            zIsToday = DateUtils.isToday(LIZ());
            this.e.put(LIZ(), Boolean.valueOf(zIsToday));
        }
        if (zIsToday || i != this.c || !this.d.invoke().booleanValue()) {
            return false;
        }
        this.f = System.currentTimeMillis();
        this.b.setAutoApplyStickerTime(LIZ());
        return true;
    }
}
