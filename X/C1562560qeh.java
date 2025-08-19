package X;

import bolts.Task;
import com.bytedance.lynx.hybrid.resource.loader.GeckoLoader;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.FileNotFoundException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qeh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562560qeh implements InterfaceC1562110qdy {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final /* synthetic */ GeckoLoader LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ ResourceInfo LJFF;
    public final /* synthetic */ C1563330qfw LJI;
    public final /* synthetic */ boolean LJII;
    public final /* synthetic */ C1562040qdr LJIIIIZZ;
    public final /* synthetic */ Function1 LJIIIZ;
    public final /* synthetic */ Function1 LJIIJ;

    @Override // X.InterfaceC1562110qdy
    public final void LIZ() throws JSONException {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download success with dynamic=");
        sb.append(this.LIZJ);
        sb.append(" , channel=");
        sb.append(this.LIZLLL);
        sb.append(",bundle=");
        sb.append(this.LJ);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        JSONObject performanceInfo = this.LJFF.getPerformanceInfo();
        if (performanceInfo != null) {
            performanceInfo.put("g_update", this.LJI.LIZ());
        }
        if (this.LJII) {
            C595820NIj.LIZIZ("success, skip callbacks when onlyLocal is true", null, null, 6);
        } else {
            Task.call(new Callable<Unit>() { // from class: X.0qf7
                @Override // java.util.concurrent.Callable
                public final Unit call() throws JSONException, FileNotFoundException {
                    C1562560qeh c1562560qeh = this.a;
                    c1562560qeh.LIZIZ.LJI(c1562560qeh.LJFF, c1562560qeh.LJIIIIZZ, c1562560qeh.LIZLLL, c1562560qeh.LJ, false, c1562560qeh.LJIIIZ, c1562560qeh.LJIIJ);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.InterfaceC1562110qdy
    public final void LIZIZ(Throwable th) throws JSONException {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download failed with dynamic=");
        sb.append(this.LIZJ);
        sb.append(" ,channel = ");
        sb.append(this.LIZLLL);
        sb.append(",bundle = ");
        sb.append(this.LJ);
        sb.append(',');
        sb.append(th.getMessage());
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        JSONObject performanceInfo = this.LJFF.getPerformanceInfo();
        if (performanceInfo != null) {
            performanceInfo.put("g_update", this.LJI.LIZ());
        }
        ResourceInfo resourceInfo = this.LJFF;
        if (resourceInfo instanceof C1562850qfA) {
            ((C1562850qfA) resourceInfo).LJIILJJIL = "gecko CheckUpdate Failed ";
        }
        if (this.LJII) {
            C595820NIj.LIZIZ("failed, skip callbacks when onlyLocal is true", null, null, 6);
        } else {
            Task.call(new Callable<Unit>() { // from class: X.0qf6
                @Override // java.util.concurrent.Callable
                public final Unit call() throws JSONException, FileNotFoundException {
                    C1562560qeh c1562560qeh = this.a;
                    c1562560qeh.LIZIZ.LJI(c1562560qeh.LJFF, c1562560qeh.LJIIIIZZ, c1562560qeh.LIZLLL, c1562560qeh.LJ, false, c1562560qeh.LJIIIZ, c1562560qeh.LJIIJ);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public C1562560qeh(GeckoLoader geckoLoader, String str, String str2, String str3, ResourceInfo resourceInfo, C1563330qfw c1563330qfw, boolean z, C1562040qdr c1562040qdr, Function1 function1, Function1 function12) {
        this.LIZIZ = geckoLoader;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = resourceInfo;
        this.LJI = c1563330qfw;
        this.LJII = z;
        this.LJIIIIZZ = c1562040qdr;
        this.LJIIIZ = function1;
        this.LJIIJ = function12;
    }
}
