package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabFpsMonitorExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRB implements InterfaceC2210501BWr {
    public static final /* synthetic */ int LIZJ = 0;
    public final LifecycleOwner LIZIZ;

    public C1BRB(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = activity;
    }

    public final void LIZ(final C2207911BMs c2207911BMs) {
        if (HomepageTabFpsMonitorExp.LIZ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BR9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    C1BQV c1bqv;
                    boolean zLJJJIL;
                    C1BRB c1brb = this.a;
                    C2207911BMs c2207911BMs2 = c2207911BMs;
                    c1brb.getClass();
                    if (c2207911BMs2 != null) {
                        C20191813sn c20191813snLIZ = C2208701BPt.LIZ(c2207911BMs2.LIZ);
                        if (c20191813snLIZ != null) {
                            i = c20191813snLIZ.LIZIZ;
                        } else {
                            i = -1;
                        }
                        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                        int i2 = c2207911BMs2.LJ;
                        companion.getClass();
                        String eventType = IMFPageAbility.Companion.LIZIZ(i2);
                        List<String> list = C1BRA.LIZ;
                        C1BN7 c1bn7 = c2207911BMs2.LJI;
                        if (c1bn7 instanceof C1BQV) {
                            c1bqv = (C1BQV) c1bn7;
                        } else {
                            c1bqv = null;
                        }
                        boolean zLIZIZ = true;
                        if (c1bqv != null) {
                            zLJJJIL = c1bqv.LJJJIL();
                        } else {
                            zLJJJIL = true;
                        }
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        String strLIZJ = C2208701BPt.LIZJ(i);
                        C1BRC c1brc = C1BRC.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isFullFeedVideoFragment: tabId:");
                        sb.append(strLIZJ);
                        sb.append(" type:");
                        sb.append(i);
                        sb.append(' ');
                        sb.append(zLJJJIL);
                        c1brc.LIZLLL("HomepageMonitorUtil", StringBuilderCache.release(sb));
                        if (!CollectionsKt___CollectionsKt.contains(C1BRA.LIZ, strLIZJ)) {
                            if (zLJJJIL) {
                                zLIZIZ = false;
                            } else {
                                zLIZIZ = C1BUW.LIZIZ.LIZIZ(eventType);
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("FPSMonitor: ");
                        sb2.append(i);
                        sb2.append(' ');
                        sb2.append(eventType);
                        sb2.append(' ');
                        sb2.append(zLIZIZ);
                        c1brc.LIZLLL("MonitorManager", StringBuilderCache.release(sb2));
                        if (zLIZIZ) {
                            C1BUW.LIZIZ.LIZLLL(eventType);
                        }
                    }
                }
            });
            return;
        }
        C1BRC c1brc = C1BRC.LIZIZ;
        if (HpHomeLogPerformanceOptExp.LIZ()) {
            return;
        }
        c1brc.getClass();
        PLog.LJFF("MonitorManager", "HomepageTabFpsMonitorExp not open");
    }
}
