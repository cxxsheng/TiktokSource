package X;

import com.bytedance.locallife.tempo2.TempoView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ydR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869300ydR implements InterfaceC996620bvt {
    public final /* synthetic */ TempoView LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;

    @Override // X.InterfaceC996620bvt
    public final void LIZIZ(C0CVD loadResult) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        TempoView tempoView = this.LIZ;
        tempoView.getClass();
        tempoView.l.remove(this);
    }

    public C1869300ydR(TempoView tempoView, Function0<Unit> function0) {
        this.LIZ = tempoView;
        this.LIZIZ = function0;
    }

    @Override // X.InterfaceC996620bvt
    public final void LIZ(String str, C0CVD loadResult, JSONObject metricsInfo) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
    }

    @Override // X.InterfaceC996620bvt
    public final void LIZJ(String str, C0CVD loadResult, JSONObject metricsInfo) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
        TempoView tempoView = this.LIZ;
        tempoView.getClass();
        tempoView.l.remove(this);
        this.LIZIZ.invoke();
    }
}
