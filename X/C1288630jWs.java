package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.fps.DropFrameSettings;
import com.ss.android.ugc.aweme.fps.FpsTracerUtil;
import com.ss.android.ugc.aweme.fps.IFpsReporterObtainExtraDataInvoker;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288630jWs {
    public final String LIZ;
    public long LIZIZ;
    public double LIZJ;
    public JSONObject LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public WeakReference<IFpsMonitorListener> LJII;
    public long LJIIIIZZ;
    public final HashMap<String, Object> LJIIIZ;
    public final HashMap<String, Object> LJIIJ;
    public Function0<? extends Map<String, String>> LJIIJJI;

    public final void LIZ() {
        this.LJIIIZ.clear();
        this.LJIIJ.clear();
        this.LIZIZ = -1L;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LIZJ = -1.0d;
        this.LIZLLL = null;
        this.LJIIIIZZ = 0L;
    }

    public final void LIZJ() {
        Map<String, String> mapInvoke;
        Set services = ServiceManager.get().getServices(IFpsReporterObtainExtraDataInvoker.class);
        if (services != null) {
            Iterator it = services.iterator();
            while (it.hasNext()) {
                ((IFpsReporterObtainExtraDataInvoker) it.next()).invoke(this.LJIIIZ);
            }
        }
        Function0<? extends Map<String, String>> function0 = this.LJIIJJI;
        if (function0 != null && (mapInvoke = function0.invoke()) != null) {
            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                this.LJIIIZ.put(entry.getKey(), entry.getValue());
            }
        }
        Lazy lazy = FpsTracerUtil.LIZ;
        FpsTracerUtil.LIZ(this.LIZ, this.LIZJ, this.LIZIZ, this.LJ, this.LJFF, this.LIZLLL, this.LJIIIZ, this.LJIIJ, this.LJIIIIZZ, this.LJII);
    }

    public C1288630jWs(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = -1L;
        this.LIZJ = -1.0d;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJIIJ.size() < 10 && !TextUtils.isEmpty(key)) {
            HashMap<String, Object> map = this.LJIIJ;
            if (obj == null) {
                obj = "null";
            }
            map.put(key, obj);
            return;
        }
        Lazy lazy = DropFrameSettings.LIZ;
    }
}
