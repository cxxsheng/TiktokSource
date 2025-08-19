package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q99, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543000q99 {
    public static final C1541970q7U LJJIIJ = new C1541970q7U();
    public Throwable LIZIZ;
    public JSONObject LIZJ;
    public SchemaModelUnion LIZLLL;
    public ISchemaModel LJ;
    public boolean LJFF;
    public int LJIILIIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final boolean LJJIII;
    public final String LIZ = "";
    public final List<Integer> LJI = new ArrayList();
    public final List<String> LJII = new ArrayList();
    public final List<Integer> LJIIIIZZ = new ArrayList();
    public final List<String> LJIIIZ = new ArrayList();
    public final List<Integer> LJIIJ = new ArrayList();
    public final List<String> LJIIJJI = new ArrayList();
    public final List<Integer> LJIIL = new ArrayList();
    public final List<String> LJIILJJIL = new ArrayList();
    public final List<Long> LJIILL = new ArrayList();
    public final List<String> LJIILLIIL = new ArrayList();
    public final List<Long> LJIIZILJ = new ArrayList();
    public final List<Uri> LJIJ = new ArrayList();
    public final List<Uri> LJIJI = new ArrayList();
    public final List<String> LJIJJ = new ArrayList();
    public final List<String> LJIJJLI = new ArrayList();
    public final List<Integer> LJIL = new ArrayList();

    public final void LIZIZ(String str) {
        LIZJ(str, false);
        C1543100q9J.LIZ(this);
    }

    public final void LIZ(String str) {
        LIZJ(str, true);
        if (!(!Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIILLIIL), "activity_pause"))) {
            new AbstractC1543010q9A(this) { // from class: X.0q9P
                @Override // X.AbstractC1516870pT0
                public final String LIZ() {
                    return "rifle_business";
                }

                {
                    super(this);
                    Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LJIILLIIL);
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

    public final void LIZJ(String str, boolean z) {
        if (z) {
            ((ArrayList) this.LJIILLIIL).add(str);
            ((ArrayList) this.LJIIZILJ).add(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        ((ArrayList) this.LJIILJJIL).add(str);
        ((ArrayList) this.LJIILL).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final long LJ(String str, boolean z) {
        int iLastIndexOf;
        if (z) {
            iLastIndexOf = ((ArrayList) this.LJIILLIIL).lastIndexOf(str);
        } else {
            iLastIndexOf = ((ArrayList) this.LJIILJJIL).lastIndexOf(str);
        }
        if (iLastIndexOf >= 0) {
            try {
                if (z) {
                    return ((Number) ((ArrayList) this.LJIIZILJ).get(iLastIndexOf)).longValue();
                }
                return ((Number) ((ArrayList) this.LJIILL).get(iLastIndexOf)).longValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.mon.RifleMonitorSession", "getTsForStatus", "java/lang/Exception", ProfileManager.VERSION);
                return -1L;
            }
        }
        return -1L;
    }

    public final long LIZLLL(String str, String str2, boolean z) {
        long jLJ = LJ(str, z);
        long jLJ2 = LJ(str2, z);
        if (jLJ >= 0 && jLJ2 >= 0) {
            return jLJ2 - jLJ;
        }
        return -1L;
    }

    public C1543000q99(String str, String str2, String str3, String str4, boolean z) {
        this.LJJ = str;
        this.LJJI = str2;
        this.LJJIFFI = str3;
        this.LJJII = str4;
        this.LJJIII = z;
    }
}
