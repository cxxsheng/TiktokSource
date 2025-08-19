package X;

import com.ss.android.ugc.aweme.base.common.ServiceCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916310ZqM {
    public C916320ZqN LIZ;
    public final ArrayList<C916320ZqN> LIZIZ = new ArrayList<>();
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public boolean LJ = false;

    public static C0ZLO LIZ() {
        Lazy lazy = ServiceCache.LIZ;
        if (ServiceCache.LIZIZ(InterfaceC925600a5L.class) == null) {
            return new C0ZLO();
        }
        return (C0ZLO) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_stream_color_monitor_config", new C0ZLO());
    }

    public final String LIZIZ() throws JSONException {
        String string = "";
        if (LIZ().LIZ && this.LIZJ) {
            this.LIZJ = false;
            ArrayList<C916320ZqN> arrayList = this.LIZIZ;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<C916320ZqN> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    C916320ZqN next = it.next();
                    if (next != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", next.LIZLLL);
                        jSONObject.put("brightness", next.LIZ);
                        jSONObject.put("saturation", next.LIZIZ);
                        jSONObject.put("contrast", next.LIZJ);
                        jSONArray.put(jSONObject);
                    }
                }
                string = jSONArray.toString();
            }
            this.LIZ = null;
            this.LIZIZ.clear();
            this.LIZLLL = false;
            this.LJ = false;
        }
        return string;
    }

    public final void LIZJ(boolean z, boolean z2) {
        if (!LIZ().LIZ) {
            return;
        }
        if (z) {
            this.LIZLLL = true;
        }
        if (z2) {
            this.LJ = true;
        }
        if (this.LIZLLL && this.LJ && !this.LIZJ) {
            this.LIZJ = true;
            this.LIZLLL = false;
            this.LJ = false;
            this.LIZIZ.clear();
            C916320ZqN c916320ZqN = this.LIZ;
            if (c916320ZqN != null) {
                c916320ZqN.LIZLLL = System.currentTimeMillis();
                this.LIZIZ.add(this.LIZ);
                this.LIZ = null;
            }
        }
    }
}
