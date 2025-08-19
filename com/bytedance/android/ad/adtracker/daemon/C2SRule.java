package com.bytedance.android.ad.adtracker.daemon;

import X.AbstractC1033140csn;
import X.C1GN6;
import X.C1GNB;
import com.bytedance.android.ad.adtracker.daemon.LogQueue;
import com.bytedance.android.ad.poketto.util.LogExtra;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class C2SRule extends AbstractC1033140csn {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 0));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(0));
    public final C1GNB LIZJ = new C1GN6() { // from class: X.1GNB
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @Override // X.C1GN6
        public final void LIZ(String str, JSONObject jSONObject) {
            final C1GND c1gnd = (C1GND) this.LIZIZ.LIZIZ.getValue();
            c1gnd.getClass();
            boolean zAreEqual = Intrinsics.areEqual(str, "start_track");
            long jOptLong = jSONObject.optLong("value");
            String strOptString = jSONObject.optString("log_extra");
            LogExtra.LIZLLL.getClass();
            String strLIZ = LogExtra.LIZ(strOptString);
            final LogQueue.Entry entryAcquire = LogQueue.Entry.LJI.acquire();
            entryAcquire.LIZ = jOptLong;
            entryAcquire.LIZIZ = strLIZ;
            if (zAreEqual) {
                entryAcquire.LIZJ = jSONObject.optString("track_label");
                entryAcquire.LJ = 1;
                entryAcquire.LIZLLL = jSONObject.optInt("track_url_size", 0);
            } else {
                entryAcquire.LIZJ = str;
                entryAcquire.LJ = 2;
                if (C2335341GMv.LIZ(jOptLong, strOptString) != null) {
                    switch (str.hashCode()) {
                        case -1877652737:
                            str.equals("play_over");
                            break;
                        case 3443508:
                            str.equals("play");
                            break;
                        case 3529469:
                            str.equals("show");
                            break;
                        case 94750088:
                            str.equals("click");
                            break;
                    }
                }
                entryAcquire.LIZLLL = 0;
            }
            synchronized (c1gnd.LIZIZ) {
                LogQueue.Entry entryLIZ = c1gnd.LIZ.LIZ(entryAcquire);
                if (entryLIZ != null) {
                    ((ArrayList) c1gnd.LIZ.LIZ).remove(entryLIZ);
                    if (zAreEqual) {
                        c1gnd.LIZ(entryLIZ, entryAcquire);
                    } else {
                        c1gnd.LIZ(entryAcquire, entryLIZ);
                    }
                    return;
                }
                ((ArrayList) c1gnd.LIZ.LIZ).add(entryAcquire);
                final long j = entryAcquire.LJFF;
                c1gnd.LIZJ.postDelayed(new Runnable() { // from class: X.1GNC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        C1GND c1gnd2 = c1gnd;
                        LogQueue.Entry entry = entryAcquire;
                        long j2 = j;
                        c1gnd2.getClass();
                        if (j2 == entry.LJFF) {
                            synchronized (c1gnd2.LIZIZ) {
                                if (!((ArrayList) c1gnd2.LIZ.LIZ).remove(entry)) {
                                    return;
                                }
                                if (entry.LIZLLL != 0) {
                                    long j3 = entry.LIZ;
                                    String str2 = entry.LIZJ;
                                    if (str2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    int i3 = entry.LJ;
                                    if ((i3 & 2) > 0) {
                                        i = entry.LIZLLL;
                                    } else {
                                        i = -1;
                                    }
                                    if ((i3 & 1) > 0) {
                                        i2 = entry.LIZLLL;
                                    } else {
                                        i2 = -1;
                                    }
                                    C21720219sj.LIZ.execute(new C18N0(c1gnd2, new C21315418Mz(j3, str2, i, i2)));
                                }
                                LogQueue.Entry.LJI.release(entry);
                            }
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    };

    @Override // X.AbstractC1033140csn
    public final void LIZ(String str, JSONObject jSONObject) {
        ((C1GN6) this.LIZ.getValue()).LIZ(str, jSONObject);
    }
}
