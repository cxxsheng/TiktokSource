package X;

import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511540pKP implements InterfaceC2321571FnM {
    public final /* synthetic */ LiveLocalLifeShelfDSLEngine LIZ;

    @Override // X.InterfaceC2321571FnM
    public final void onSuccess() {
        LiveLifeSaaSUtil.LJ().i("LiveLocalLifeShelfDSLEngine", "lynx module load success");
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZ;
        liveLocalLifeShelfDSLEngine.LIZLLL = true;
        liveLocalLifeShelfDSLEngine.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine.LJI.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2 = this.LIZ;
        liveLocalLifeShelfDSLEngine2.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine2.LJFF.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine3 = this.LIZ;
        liveLocalLifeShelfDSLEngine3.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine3.LJIIJ.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine4 = this.LIZ;
        liveLocalLifeShelfDSLEngine4.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine4.LJIIJJI.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine5 = this.LIZ;
        liveLocalLifeShelfDSLEngine5.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine5.LJIIIIZZ.getValue());
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine6 = this.LIZ;
        liveLocalLifeShelfDSLEngine6.LIZ((AbstractC1511000pJX) liveLocalLifeShelfDSLEngine6.LJII.getValue());
    }

    public C1511540pKP(LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine) {
        this.LIZ = liveLocalLifeShelfDSLEngine;
    }

    @Override // X.InterfaceC2321571FnM
    public final void onFail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZLLL = false;
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx module load failed ");
        sb.append(msg);
        interfaceC1912620zlJLJ.i("LiveLocalLifeShelfDSLEngine", StringBuilderCache.release(sb));
        C2340411Gce.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-82"), TuplesKt.to("error_msg", msg)), true);
    }
}
