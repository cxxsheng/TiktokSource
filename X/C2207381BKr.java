package X;

import android.content.Context;
import com.bytedance.ies.hunter.base.HunterContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207381BKr implements C1BL8 {
    public C2207371BKq LIZ;

    @Override // X.C1BL8
    public final void reset() {
        C2207371BKq c2207371BKq = this.LIZ;
        if (c2207371BKq != null) {
            c2207371BKq.LIZ();
        }
    }

    @Override // X.C1BL8
    public final void LIZ(HunterContext hunterContext) {
        C2207371BKq c2207371BKq = this.LIZ;
        if (c2207371BKq != null) {
            c2207371BKq.LIZJ(hunterContext);
        }
    }

    public final C2207371BKq LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2207371BKq c2207371BKq = new C2207371BKq(context);
        this.LIZ = c2207371BKq;
        return c2207371BKq;
    }

    @Override // X.C1BL8
    public final void LIZIZ(HunterContext hunterContext, Function0<Unit> onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        C2207371BKq c2207371BKq = this.LIZ;
        if (c2207371BKq != null) {
            c2207371BKq.LIZIZ(hunterContext, onRefresh);
        }
    }
}
