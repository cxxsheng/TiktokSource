package X;

import android.os.Handler;
import android.view.View;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.UGCTools;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.1GXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338041GXf extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public boolean b = true;
    public final double c = 0.05d;
    public final LynxView d;
    public final InterfaceC2338271GYc e;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            LIZ();
        } finally {
            StackCarrier.restore(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1GXa] */
    public final void LIZ() {
        String str;
        if (this.d.getWidth() != 0 && this.d.getHeight() != 0) {
            if (this.b || HybridMonitor.isDebuggable()) {
                LynxView lynxView = this.d;
                C2338071GXi c2338071GXi = new C2338071GXi();
                c2338071GXi.LIZ = lynxView.getTemplateUrl();
                c2338071GXi.LIZJ = lynxView.getWidth();
                c2338071GXi.LIZLLL = lynxView.getHeight();
                c2338071GXi.LJ = MathKt__MathJVMKt.roundToInt(lynxView.getAlpha() * 100);
                ((WeakHashMap) C1907750zdS.LIZ).put(lynxView, c2338071GXi);
            }
            LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
            C2338211GXw c2338211GXwLIZJ = lynxMonitor.LIZIZ.LIZJ(this.d);
            if (c2338211GXwLIZJ != null) {
                str = c2338211GXwLIZJ.LIZIZ;
            } else {
                str = null;
            }
            lynxMonitor.LJIILIIL(str, "blank");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final LynxView lynxView2 = this.d;
            final ?? r0 = new InterfaceC2338271GYc() { // from class: X.1GXa
                public final C1GXT LIZ = new C1GXT();

                @Override // X.InterfaceC2338271GYc
                public final void onDetectResult(View view, String str2, float f) {
                    int size;
                    List<C1907740zdR> list;
                    C1GXT c1gxt = this.LIZ;
                    c1gxt.LIZIZ = f;
                    c1gxt.LIZJ = view.getHeight();
                    this.LIZ.LIZLLL = view.getWidth();
                    this.LIZ.LJII = MathKt__MathJVMKt.roundToInt(view.getAlpha() * 100);
                    C1GXT c1gxt2 = this.LIZ;
                    WeakHashMap weakHashMap = (WeakHashMap) C1907750zdS.LIZ;
                    C2338071GXi c2338071GXi2 = (C2338071GXi) weakHashMap.get(view);
                    if (c2338071GXi2 != null && (list = c2338071GXi2.LJFF) != null) {
                        size = ((ArrayList) list).size();
                    } else {
                        size = 0;
                    }
                    c1gxt2.LJIIIIZZ = size;
                    double d = f;
                    C2338041GXf c2338041GXf = this.LIZIZ;
                    if (d <= c2338041GXf.c) {
                        C2338071GXi c2338071GXi3 = (C2338071GXi) weakHashMap.get(c2338041GXf.d);
                        if (c2338071GXi3 != null) {
                            c2338071GXi3.LIZIZ = f;
                        }
                        C2338071GXi c2338071GXi4 = (C2338071GXi) weakHashMap.get(this.LIZIZ.d);
                        if (c2338071GXi4 != null) {
                            C2214831Bfa.LIZ().execute(new RunnableC1901300zT3(new ALambdaS882S0100000_51(c2338071GXi4, 145)));
                        }
                    }
                    InterfaceC2338271GYc interfaceC2338271GYc = this.LIZIZ.e;
                    if (interfaceC2338271GYc != null) {
                        interfaceC2338271GYc.onDetectResult(view, str2, f);
                    }
                }

                @Override // X.InterfaceC2338271GYc
                public final void onDetectCost(View view, String str2, long j, long j2) {
                    this.LIZ.LJ = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1GXT c1gxt = this.LIZ;
                    c1gxt.LJFF = j;
                    c1gxt.LJI = j2;
                    LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                    LynxMonitor.LJIIIIZZ.LJII((LynxView) view, c1gxt);
                    InterfaceC2338271GYc interfaceC2338271GYc = this.LIZIZ.e;
                    if (interfaceC2338271GYc != null) {
                        interfaceC2338271GYc.onDetectCost(view, str2, j, j2);
                    }
                }
            };
            final C1907730zdQ c1907730zdQ = C1GYY.LIZ;
            final AbstractC1907930zdk abstractC1907930zdk = new AbstractC1907930zdk(r0) { // from class: X.1GY5
                public final InterfaceC2338271GYc LIZ;

                {
                    this.LIZ = r0;
                }

                @Override // X.AbstractC1907930zdk
                public final void LIZ(View view, String str2, int i, int i2) {
                    float f = (i2 * 1.0f) / i;
                    try {
                        InterfaceC2338271GYc interfaceC2338271GYc = this.LIZ;
                        if (interfaceC2338271GYc != null) {
                            interfaceC2338271GYc.onDetectResult(view, str2, f);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.bla.LynxBlankDetect$LynxCheckListener", "ores", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            final AbstractC1907910zdi abstractC1907910zdi = new AbstractC1907910zdi(lynxView2, r0) { // from class: X.1GY2
                public long LIZ;
                public final View LIZIZ;
                public final InterfaceC2338271GYc LIZJ;

                @Override // X.AbstractC1907910zdi
                public final void LIZIZ(long j) {
                    this.LIZ = j;
                }

                {
                    this.LIZIZ = lynxView2;
                    this.LIZJ = r0;
                }

                @Override // X.AbstractC1907910zdi
                public final void LIZ(long j, String str2) {
                    try {
                        InterfaceC2338271GYc interfaceC2338271GYc = this.LIZJ;
                        if (interfaceC2338271GYc != null) {
                            interfaceC2338271GYc.onDetectCost(this.LIZIZ, str2, this.LIZ, j);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.bla.LynxBlankDetect$LynxInfoListener", "r", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            final JSONObject jSONObject = null;
            List<AbstractC1907790zdW> list = C1907810zdY.LIZ;
            new Runnable(lynxView2, c1907730zdQ, jSONObject, abstractC1907930zdk, abstractC1907910zdi) { // from class: X.0zde
                public CallbackRunnable _d_p;
                public final View a;
                public final String b = "";
                public final AbstractC1907790zdW c;
                public final JSONObject d;
                public final AbstractC1907930zdk e;
                public final AbstractC1907910zdi f;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    final AbstractC1907930zdk abstractC1907930zdk2 = this.e;
                    final AbstractC1907910zdi abstractC1907910zdi2 = null;
                    if (abstractC1907930zdk2 != null) {
                        AbstractC1907910zdi abstractC1907910zdi3 = this.f;
                        if (abstractC1907910zdi3 != null) {
                            abstractC1907910zdi2 = abstractC1907910zdi3;
                        } else {
                            List<AbstractC1907790zdW> list2 = C1907810zdY.LIZ;
                        }
                        final C1907890zdg c1907890zdg = new C1907890zdg(this.a.getWidth(), this.a.getHeight());
                        List<AbstractC1907790zdW> list3 = C1907810zdY.LIZ;
                        View view = this.a;
                        C1907810zdY.LIZ(c1907890zdg, view, 0, 0, 0, 0, view.getWidth(), this.a.getHeight(), this.c);
                        Handler handler = UGCTools.mainHandler;
                        Intrinsics.checkExpressionValueIsNotNull(handler, "UGCTools.mainHandler");
                        final View view2 = this.a;
                        final String str2 = this.b;
                        final JSONObject jSONObject2 = this.d;
                        handler.post(new Runnable(c1907890zdg, view2, str2, jSONObject2, abstractC1907930zdk2, abstractC1907910zdi2) { // from class: X.0zdf
                            public CallbackRunnable _d_p;
                            public final C1907890zdg a;
                            public final View b;
                            public final String c;
                            public final AbstractC1907930zdk d;
                            public final AbstractC1907910zdi e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                C1907890zdg c1907890zdg2 = this.a;
                                View view3 = this.b;
                                String str3 = this.c;
                                AbstractC1907930zdk abstractC1907930zdk3 = this.d;
                                int i = c1907890zdg2.LIZLLL - 1;
                                int i2 = c1907890zdg2.LIZ;
                                int i3 = (i / i2) + 1;
                                int i4 = ((c1907890zdg2.LIZJ - 1) / i2) + 1;
                                int i5 = i3 * i4;
                                int[] iArr = new int[i5];
                                Iterator<Integer[]> it = c1907890zdg2.LIZIZ.iterator();
                                while (it.hasNext()) {
                                    Integer[] next = it.next();
                                    int iMax = Math.max(0, next[0].intValue() / c1907890zdg2.LIZ);
                                    int iMax2 = Math.max(0, next[1].intValue() / c1907890zdg2.LIZ);
                                    int iMin = Math.min(i4 - 1, next[2].intValue() / c1907890zdg2.LIZ);
                                    int iMin2 = Math.min(i3 - 1, next[3].intValue() / c1907890zdg2.LIZ);
                                    if (iMax2 <= iMin2) {
                                        while (true) {
                                            if (iMax <= iMin) {
                                                int i6 = iMax;
                                                while (true) {
                                                    iArr[(iMax2 * i4) + i6] = next[4].intValue();
                                                    if (i6 == iMin) {
                                                        break;
                                                    } else {
                                                        i6++;
                                                    }
                                                }
                                            }
                                            if (iMax2 != iMin2) {
                                                iMax2++;
                                            }
                                        }
                                    }
                                }
                                int i7 = 0;
                                for (int i8 = 0; i8 < i5; i8++) {
                                    if (iArr[i8] == 1) {
                                        i7++;
                                    }
                                }
                                abstractC1907930zdk3.LIZ(view3, str3, i5, i7);
                                AbstractC1907910zdi abstractC1907910zdi4 = this.e;
                                if (abstractC1907910zdi4 != null) {
                                    abstractC1907910zdi4.LIZ(System.currentTimeMillis() - jCurrentTimeMillis3, this.c);
                                }
                            }

                            {
                                this.a = c1907890zdg;
                                this.b = view2;
                                this.c = str2;
                                this.d = abstractC1907930zdk2;
                                this.e = abstractC1907910zdi2;
                            }
                        });
                        if (abstractC1907910zdi2 != null) {
                            abstractC1907910zdi2.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis2);
                            return;
                        }
                        return;
                    }
                    List<AbstractC1907790zdW> list4 = C1907810zdY.LIZ;
                }

                {
                    this.a = lynxView2;
                    this.c = c1907730zdQ;
                    this.d = jSONObject;
                    this.e = abstractC1907930zdk;
                    this.f = abstractC1907910zdi;
                }
            }.run();
        }
    }

    public C2338041GXf(LynxView lynxView, InterfaceC2338271GYc interfaceC2338271GYc) {
        this.d = lynxView;
        this.e = interfaceC2338271GYc;
    }
}
