package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1BUD, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BUD {
    public String LIZ;
    public boolean LIZLLL;
    public final HashMap<String, Long> LIZIZ = new HashMap<>();
    public final HashMap<String, C11HB> LIZJ = new HashMap<>();
    public String LJ = "";

    public void LIZ(String str, boolean z) {
        String str2;
        if (!z) {
            if (Intrinsics.areEqual(this.LIZ, str)) {
                str2 = null;
            } else {
                str2 = this.LIZ;
            }
            this.LIZ = str2;
        }
        this.LIZIZ.remove(str);
        C1BU5 c1bu5 = C1BU5.LIZIZ;
        String str3 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideLoadingView() called with: tabId = ");
        sb.append(str);
        sb.append(", isForceHide = ");
        sb.append(z);
        c1bu5.LIZLLL(str3, StringBuilderCache.release(sb));
    }

    public void LIZIZ(String str, boolean z) {
        this.LIZIZ.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        C1BU5 c1bu5 = C1BU5.LIZIZ;
        String str2 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoadingView() called with: tabId = ");
        sb.append(str);
        c1bu5.LIZLLL(str2, StringBuilderCache.release(sb));
    }

    public static void LIZJ(final C1BUD c1bud, String str, boolean z, boolean z2, boolean z3, int i) {
        String str2;
        long jElapsedRealtime;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = true;
        }
        final C11HB c11hb = c1bud.LIZJ.get(str);
        if (c11hb == null) {
            c11hb = new C11HB(str);
            c1bud.LIZJ.put(str, c11hb);
        }
        if (z) {
            c11hb.LIZIZ++;
        }
        C1BU5 c1bu5 = C1BU5.LIZIZ;
        String str3 = c1bud.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLoadingStatus(): tabId = ");
        sb.append(str);
        sb.append(", loadingViewVisible = ");
        sb.append(z);
        sb.append(", forceHide = ");
        sb.append(z2);
        c1bu5.LIZLLL(str3, StringBuilderCache.release(sb));
        if (z) {
            str2 = str;
        } else {
            str2 = c1bud.LIZ;
        }
        c1bud.LIZ = str2;
        if (z) {
            c1bud.LIZIZ(str, z3);
            final int i2 = c11hb.LIZIZ;
            ThreadUtils.LIZJ(HpTabLoadingRefreshStyleExperiment.LIZIZ().LIZJ(), new Runnable() { // from class: X.1BUF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BUD c1bud2 = this.a;
                    if (c1bud2.LIZLLL) {
                        return;
                    }
                    if (i2 == c11hb.LIZIZ) {
                        C1BU5.LIZIZ.LIZLLL(c1bud2.LJ, "checkForMaxLoadingTime() postDelayed: hideLoadingView");
                        this.a.LIZ(c11hb.LIZ, false);
                        return;
                    }
                    C1BU5 c1bu52 = C1BU5.LIZIZ;
                    String str4 = c1bud2.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkForMaxLoadingTime() postDelayed: ignore, version = ");
                    sb2.append(i2);
                    sb2.append(", task = ");
                    sb2.append(c11hb);
                    c1bu52.LIZLLL(str4, StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        Long l = c1bud.LIZIZ.get(c11hb.LIZ);
        if (l == null) {
            jElapsedRealtime = HpTabLoadingRefreshStyleExperiment.LIZIZ().LIZLLL();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = HpTabLoadingRefreshStyleExperiment.LIZIZ().LIZLLL() - jElapsedRealtime;
        String str4 = c1bud.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkForMinLoadingTime() task = ");
        sb2.append(c11hb);
        sb2.append(", loadingStartMs = ");
        sb2.append(l);
        sb2.append(", diffMs = ");
        sb2.append(longRef.element);
        sb2.append(", forceHide = ");
        sb2.append(z2);
        sb2.append(' ');
        c1bu5.LIZLLL(str4, StringBuilderCache.release(sb2));
        long j = longRef.element;
        if (j > 0 && !z2) {
            if (j > HpTabLoadingRefreshStyleExperiment.LIZIZ().LIZLLL()) {
                longRef.element = HpTabLoadingRefreshStyleExperiment.LIZIZ().LIZLLL();
            }
            final int i3 = c11hb.LIZIZ;
            ThreadUtils.LIZJ(longRef.element, new Runnable() { // from class: X.1BUE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BUD c1bud2 = this.a;
                    if (c1bud2.LIZLLL) {
                        return;
                    }
                    if (i3 == c11hb.LIZIZ) {
                        C1BU5 c1bu52 = C1BU5.LIZIZ;
                        String str5 = c1bud2.LJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkForMinLoadingTime() ");
                        sb3.append(longRef.element);
                        sb3.append(" ms postDelayed: hideLoadingView");
                        c1bu52.LIZLLL(str5, StringBuilderCache.release(sb3));
                        this.a.LIZ(c11hb.LIZ, false);
                        return;
                    }
                    C1BU5 c1bu53 = C1BU5.LIZIZ;
                    String str6 = c1bud2.LJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("checkForMinLoadingTime() ");
                    sb4.append(longRef.element);
                    sb4.append(" ms postDelayed: ignore, version = ");
                    sb4.append(i3);
                    sb4.append(", task = ");
                    sb4.append(c11hb);
                    c1bu53.LIZLLL(str6, StringBuilderCache.release(sb4));
                }
            });
            return;
        }
        c1bud.LIZ(c11hb.LIZ, z2);
    }
}
