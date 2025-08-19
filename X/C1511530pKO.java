package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511530pKO implements InterfaceC2321521FnH {
    public final /* synthetic */ LiveLocalLifeShelfDSLEngine LIZ;

    @Override // X.InterfaceC2321521FnH
    public final void onSuccess() {
        ALog.i("LiveLocalLifeShelfDSLEngine", "lynx module load success");
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZ;
        liveLocalLifeShelfDSLEngine.LIZLLL = true;
        liveLocalLifeShelfDSLEngine.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine.LJI.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2 = this.LIZ;
        liveLocalLifeShelfDSLEngine2.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine2.LJFF.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine3 = this.LIZ;
        liveLocalLifeShelfDSLEngine3.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine3.LJIIJ.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine4 = this.LIZ;
        liveLocalLifeShelfDSLEngine4.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine4.LJIIJJI.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine5 = this.LIZ;
        liveLocalLifeShelfDSLEngine5.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine5.LJIIIIZZ.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine6 = this.LIZ;
        liveLocalLifeShelfDSLEngine6.LIZ((AbstractC1510460pIf) liveLocalLifeShelfDSLEngine6.LJII.getValue());
    }

    public C1511530pKO(LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine) {
        this.LIZ = liveLocalLifeShelfDSLEngine;
    }

    @Override // X.InterfaceC2321521FnH
    public final void onFail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZLLL = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx module load failed ");
        sb.append(msg);
        ALog.i("LiveLocalLifeShelfDSLEngine", StringBuilderCache.release(sb));
        C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-82"), TuplesKt.to("error_msg", msg)), true);
    }
}
