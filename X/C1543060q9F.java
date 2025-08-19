package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q9F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543060q9F {
    public static final /* synthetic */ int LJJIIJ = 0;
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public Throwable LJIIIIZZ;
    public JSONObject LJIIIZ;
    public boolean LJIIJ;
    public int LJIJ;
    public final String LJII = "";
    public final List<Integer> LJIIJJI = new ArrayList();
    public final List<String> LJIIL = new ArrayList();
    public final List<Integer> LJIILIIL = new ArrayList();
    public final List<String> LJIILJJIL = new ArrayList();
    public final List<Integer> LJIILL = new ArrayList();
    public final List<String> LJIILLIIL = new ArrayList();
    public final List<Integer> LJIIZILJ = new ArrayList();
    public final List<String> LJIJI = new ArrayList();
    public final List<Long> LJIJJ = new ArrayList();
    public final List<String> LJIJJLI = new ArrayList();
    public final List<Long> LJIL = new ArrayList();
    public final List<Uri> LJJ = new ArrayList();
    public final List<Uri> LJJI = new ArrayList();
    public final List<String> LJJIFFI = new ArrayList();
    public final List<String> LJJII = new ArrayList();
    public final List<Integer> LJJIII = new ArrayList();

    public final void LIZIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        LIZJ(status, false);
        C1543110q9K.LIZIZ(this);
    }

    public final void LIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        LIZJ(status, true);
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIJJLI), "activity_pause")) {
            new AbstractC1543050q9E(this) { // from class: X.0q9O
                @Override // X.AbstractC1516890pT2
                public final String LIZ() {
                    return "ad_hybrid_business";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "session");
                    Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LJIJJLI);
                    if (objLastOrNull != null) {
                        put("activity_status", objLastOrNull);
                    }
                    long jLIZLLL = this.LIZLLL("activity_resume", "activity_pause", true);
                    if (jLIZLLL > 0 && jLIZLLL <= 86400000) {
                        put("stay_time", jLIZLLL);
                    }
                }
            }.LIZIZ();
        }
    }

    public final long LJ(String status, boolean z) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(status, "status");
        if (z) {
            iIndexOf = ((ArrayList) this.LJIJJLI).indexOf(status);
        } else {
            iIndexOf = ((ArrayList) this.LJIJI).indexOf(status);
        }
        if (iIndexOf >= 0) {
            if (z) {
                return ((Number) ((ArrayList) this.LJIL).get(iIndexOf)).longValue();
            }
            return ((Number) ((ArrayList) this.LJIJJ).get(iIndexOf)).longValue();
        }
        return -1L;
    }

    public final void LIZJ(String str, boolean z) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            EnsureManager.ensureNotReachHere("ad hybrid monitor add status in work thread");
        }
        if (z) {
            ((ArrayList) this.LJIJJLI).add(str);
            ((ArrayList) this.LJIL).add(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        ((ArrayList) this.LJIJI).add(str);
        ((ArrayList) this.LJIJJ).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final long LIZLLL(String oldStatus, String newStatus, boolean z) {
        Intrinsics.checkNotNullParameter(oldStatus, "oldStatus");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        long jLJ = LJ(oldStatus, z);
        long jLJ2 = LJ(newStatus, z);
        if (jLJ >= 0 && jLJ2 >= 0) {
            return jLJ2 - jLJ;
        }
        return -1L;
    }

    public C1543060q9F(String str, long j, String str2, String str3, String str4, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = z2;
    }
}
