package X;

import Y.ARunnableS388S0100000_52;
import android.app.Activity;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.ss.android.ugc.aweme.ab.ViewInfoDumpAB;
import com.ss.android.ugc.aweme.ab.ViewLeakReporterAB;
import com.ss.android.ugc.aweme.ab.ViewNumberReporterAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Lazy;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.1Hn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372361Hn5 implements InterfaceC1262360iqV {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public String LJIIL;
    public long LJIILIIL;
    public String LJIILJJIL;
    public final C2372251Hmu LJIILL;
    public InterfaceC2372351Hn4 LJIILLIIL;
    public InterfaceC1262360iqV LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public InterfaceC2272721Dql LJIJJ;

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZIZ(String str) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final int getPriority() {
        return 100;
    }

    @Override // X.InterfaceC1262360iqV
    public final void report() {
    }

    @Override // X.InterfaceC1262360iqV
    public final IMemoryMonitor.Type getType() {
        return IMemoryMonitor.Type.ViewNumberReporter;
    }

    @Override // X.InterfaceC1262360iqV
    public final C969020bDN LIZJ() {
        InterfaceC2372351Hn4 interfaceC2372351Hn4 = this.LJIILLIIL;
        if (interfaceC2372351Hn4 != null) {
            return ((C2332081GAh) interfaceC2372351Hn4).LIZ;
        }
        return C969020bDN.LIZLLL;
    }

    public C2372361Hn5() {
        if (((Boolean) ViewNumberReporterAB.LJ.getValue()).booleanValue()) {
            this.LJIILL = new C2372251Hmu();
        }
    }

    @Override // X.InterfaceC1262360iqV
    public final void stop() {
        InterfaceC1262360iqV interfaceC1262360iqV;
        this.LJIILIIL = System.currentTimeMillis();
        if (this.LJIJ && (interfaceC1262360iqV = this.LJIIZILJ) != null) {
            this.LJIJ = false;
            interfaceC1262360iqV.stop();
        }
        ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS388S0100000_52(this, 5));
    }

    @Override // X.InterfaceC1262360iqV
    public final void start(final String str) {
        String name;
        InterfaceC1262360iqV interfaceC1262360iqV;
        this.LJIILJJIL = str;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            name = topActivity.getClass().getName();
        } else {
            name = "null";
        }
        this.LJIIL = name;
        this.LJIIJJI = System.currentTimeMillis();
        if (!this.LJIJ && (interfaceC1262360iqV = this.LJIIZILJ) != null && interfaceC1262360iqV.isEnable(str)) {
            this.LJIJ = true;
            this.LJIIZILJ.start(str);
        }
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.1Hn6
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                InterfaceC2372351Hn4 interfaceC2372351Hn4;
                C2372361Hn5 c2372361Hn5 = this.a;
                String str2 = str;
                c2372361Hn5.getClass();
                c2372361Hn5.LIZ = ViewInfoManager.getInstance().getLeakedViewCount();
                c2372361Hn5.LIZIZ = ViewInfoManager.getInstance().getActiveDetachedViewCount();
                c2372361Hn5.LIZJ = ViewInfoManager.getInstance().getActiveNotAttachedViewCount();
                c2372361Hn5.LIZLLL = ViewInfoManager.getInstance().getActiveAttachedViewCount();
                c2372361Hn5.LJ = ViewInfoManager.getInstance().getActiveViewCount();
                c2372361Hn5.LJFF = ViewInfoManager.getInstance().getCreatedHistoryViewCount();
                c2372361Hn5.LJI = ViewInfoManager.getInstance().getDestroyedHistoryViewCount();
                c2372361Hn5.LJII = ViewInfoManager.getInstance().getActiveRenderNodeCount();
                c2372361Hn5.LJIIIIZZ = ViewInfoManager.getInstance().getRenderNodeCreatedCount();
                c2372361Hn5.LJIIIZ = ViewInfoManager.getInstance().getRenderNodeDestroyedCount();
                c2372361Hn5.LJIIJ = ViewInfoManager.getInstance().getMainThreadCreatedRenderNodeCount();
                C2372251Hmu c2372251Hmu = c2372361Hn5.LJIILL;
                if (c2372251Hmu != null) {
                    for (Map.Entry<String, C2372271Hmw> entry : C2372271Hmw.LJFF.entrySet()) {
                        C2372271Hmw value = entry.getValue();
                        C2372261Hmv c2372261Hmv = c2372251Hmu.LIZ.get(entry.getKey());
                        if (c2372261Hmv == null) {
                            c2372261Hmv = new C2372261Hmv();
                            c2372251Hmu.LIZ.put(entry.getKey(), c2372261Hmv);
                        }
                        value.LIZLLL(c2372261Hmv);
                    }
                }
                if (!c2372361Hn5.LJIJI && (interfaceC2372351Hn4 = c2372361Hn5.LJIILLIIL) != null) {
                    c2372361Hn5.LJIJI = true;
                    ((C2332081GAh) interfaceC2372351Hn4).start(str2);
                }
            }
        });
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean isEnable(String str) {
        Lazy lazy = ViewNumberReporterAB.LIZ;
        if (((Boolean) ViewLeakReporterAB.LIZJ.getValue()).booleanValue()) {
            Lazy lazy2 = ViewLeakReporterAB.LIZIZ;
            if (((C963130b3s) lazy2.getValue()).LJI() > 0 && RangesKt___RangesKt.random(new IntRange(1, ((C963130b3s) lazy2.getValue()).LJI()), Random.Default) == 1) {
                return true;
            }
            return false;
        }
        if (ViewInfoDumpAB.LIZ()) {
            if (ViewInfoDumpAB.LIZIZ().LJI() > 0 && RangesKt___RangesKt.random(new IntRange(1, ViewInfoDumpAB.LIZIZ().LJI()), Random.Default) == 1) {
                return true;
            }
            return false;
        }
        Lazy lazy3 = ViewNumberReporterAB.LIZJ;
        if (((Number) lazy3.getValue()).intValue() > 0 && RangesKt___RangesKt.random(new IntRange(1, ((Number) lazy3.getValue()).intValue()), Random.Default) == 1) {
            return true;
        }
        return false;
    }
}
