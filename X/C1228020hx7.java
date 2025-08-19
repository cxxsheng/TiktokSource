package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0hx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228020hx7 implements InterfaceC1228050hxA {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C1228010hx6 LIZIZ;
    public final /* synthetic */ Activity LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ InterfaceC1228050hxA LJ;

    @Override // X.InterfaceC1228050hxA
    public final void LIZ() throws JSONException {
        Activity activity;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        C1AS4 c1as4 = C1AS4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageTranslucent: cost: ");
        sb.append(jCurrentTimeMillis);
        c1as4.LIZLLL("OnceTranslucentHelper", StringBuilderCache.release(sb));
        this.LIZIZ.LIZ = false;
        Activity activity2 = this.LIZJ;
        if ((activity2 != null && activity2.isFinishing()) || ((activity = this.LIZJ) != null && activity.isDestroyed())) {
            c1as4.LIZ("OnceTranslucentHelper", "onPageTranslucent: activity is finishing or destroyed");
            return;
        }
        C1227650hwW.LIZJ(this.LIZJ, this.LIZLLL, true, jCurrentTimeMillis, false);
        C1228010hx6 c1228010hx6 = this.LIZIZ;
        if (!c1228010hx6.LIZIZ) {
            c1228010hx6.LIZIZ = true;
            this.LJ.LIZ();
        }
    }

    @Override // X.InterfaceC1228050hxA
    public final void LIZIZ(String msg, boolean z) throws JSONException {
        Activity activity;
        Intrinsics.checkNotNullParameter(msg, "msg");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        C1AS4 c1as4 = C1AS4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageTranslucentError: cost:");
        sb.append(jCurrentTimeMillis);
        sb.append(", msg:");
        sb.append(msg);
        sb.append(", isTimeout: ");
        sb.append(z);
        c1as4.LIZ("OnceTranslucentHelper", StringBuilderCache.release(sb));
        this.LIZIZ.LIZ = false;
        Activity activity2 = this.LIZJ;
        if ((activity2 != null && activity2.isFinishing()) || ((activity = this.LIZJ) != null && activity.isDestroyed())) {
            c1as4.LIZ("OnceTranslucentHelper", "onPageTranslucentError: activity is finishing or destroyed");
            return;
        }
        C1227650hwW.LIZJ(this.LIZJ, this.LIZLLL, false, jCurrentTimeMillis, z);
        if (z) {
            this.LIZIZ.LIZIZ = true;
        }
        this.LJ.LIZIZ(msg, z);
    }

    public C1228020hx7(long j, C1228010hx6 c1228010hx6, Activity activity, String str, InterfaceC1228050hxA interfaceC1228050hxA) {
        this.LIZ = j;
        this.LIZIZ = c1228010hx6;
        this.LIZJ = activity;
        this.LIZLLL = str;
        this.LJ = interfaceC1228050hxA;
    }
}
