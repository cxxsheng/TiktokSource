package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.classroom_host_impl.ui.base.PageCreateStatus;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818240VwZ {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Uri LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public PageCreateStatus LJ;
    public String LJFF;
    public long LJI;
    public long LJII;
    public final int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    public final void LIZ() throws JSONException {
        String string;
        if (!this.LIZLLL && this.LIZJ) {
            this.LIZJ = false;
            this.LIZLLL = true;
            this.LJII = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            Uri uri = this.LIZ;
            if (uri == null || (string = uri.toString()) == null) {
                string = "";
            }
            jSONObject.put("route_uri", string);
            if (this.LIZIZ.length() > 1 && StringsKt__StringsJVMKt.startsWith$default(this.LIZIZ, "/", false, 2, null)) {
                String str = this.LIZIZ;
                String strSubstring = str.substring(1, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                jSONObject.put("route_path", strSubstring);
            } else {
                jSONObject.put("route_path", this.LIZIZ);
            }
            jSONObject.put("total_duration", Math.max(0L, this.LJII - this.LJI));
            jSONObject.put("status", this.LJ.getCode());
            jSONObject.put("desc", this.LJFF);
            jSONObject.put("route_manager_type", this.LJIIIIZZ);
            jSONObject.put("remove_saved_state", this.LJIIIZ);
            jSONObject.put("active_initial", this.LJIIJ);
            ALogService.dSafely("ep_classroom_page_create", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ep_classroom_page_create", jSONObject, "com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomPageCreateMonitor", "com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomPageCreateMonitor", "report", "()V", "0");
            ApmAgent.monitorEvent("ep_classroom_page_create", jSONObject, jSONObject, null);
        }
    }

    public C818240VwZ(Uri uri) {
        String path;
        this.LIZ = uri;
        this.LIZIZ = (uri == null || (path = uri.getPath()) == null) ? "" : path;
        this.LJ = PageCreateStatus.SUCCESS;
        this.LJFF = "";
        this.LJI = System.currentTimeMillis();
        this.LJII = System.currentTimeMillis();
        this.LJIIIIZZ = 1;
    }
}
