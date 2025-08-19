package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BEO {
    public final View LIZ;
    public final String LIZIZ;
    public final C1BES LIZJ;
    public final C1BGL LIZLLL;

    public C1BEO(View itemView, String logMsg, C1BES callback) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(logMsg, "logMsg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = itemView;
        this.LIZIZ = logMsg;
        this.LIZJ = callback;
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.minVisiblePercent(0.8f);
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.1BER
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                return this.LIZ.LIZJ.LIZ();
            }
        });
        sightBuilder.delay(50L);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BEP
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 4);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.1BEN
            @Override // X.InterfaceC2206251BGi
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1BEO c1beo = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trends_sight_");
                sb.append(this.LIZ.LIZIZ);
                StringBuilderCache.release(sb);
                C105Y.LIZ(c1beo, msg);
            }
        });
        C1BGL c1bglBuild = sightBuilder.build(itemView);
        c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.1BEQ
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                this.LIZ.LIZJ.LIZJ(z);
            }
        });
        this.LIZLLL = c1bglBuild;
    }
}
