package X;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0XbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855930XbA {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public String LJIIIIZZ;
    public Long LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public WeakReference<LifecycleOwner> LJIILJJIL;
    public WeakReference<LifecycleObserver> LJIILL;
    public final List<String> LJIILLIIL;
    public final Map<String, String> LJIIZILJ;
    public final Map<String, String> LJIJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855930XbA) {
            return CheckNpe.checkEqual(((C855930XbA) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogMonitorData:%s", LIZJ());
    }

    public C855930XbA() {
        this(0);
    }

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            return this.LJI;
        }
        return str;
    }

    public final String LIZ() {
        String json = null;
        if (this.LJIJ.isEmpty()) {
            return null;
        }
        try {
            json = GsonUtil.toJson(this.LJIJ);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.man.dia35", "gexjstr", "java/lang/Exception", ProfileManager.VERSION);
            return json;
        }
    }

    public C855930XbA(int i) {
        this.LIZ = i;
        this.LJ = "2";
        this.LJFF = "";
        this.LJI = "";
        this.LJIIIZ = 0L;
        this.LJIIJJI = DialogMonitorOccasionManager.DialogMonitorOccasion.Type.OTHER.getValue();
        this.LJIIL = "8";
        this.LJIILIIL = "unknown";
        this.LJIILLIIL = new ArrayList();
        this.LJIIZILJ = new LinkedHashMap();
        this.LJIJ = new LinkedHashMap();
    }
}
