package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567090qm0 implements InterfaceC1567060qlx {
    public final /* synthetic */ C1569060qpB LIZ;

    public C1567090qm0(C1569060qpB c1569060qpB) {
        this.LIZ = c1569060qpB;
    }

    @Override // X.InterfaceC1567060qlx
    public final void LIZ(String trackLabel, List list, Long l, String str, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track("click", list, l, str);
    }

    @Override // X.InterfaceC1567060qlx
    public void onAdEvent(String tag, String label, String creativeId, String str, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, creativeId, str, str2, str3);
        if (!StringUtilKt.isNotNullOrEmpty(str4)) {
            str4 = null;
        }
        c19818112ZcLIZ.LIZLLL(str4, "refer");
        c19818112ZcLIZ.LIZJ(Boolean.TRUE, "is_mannor");
        c19818112ZcLIZ.LIZJ(1, "is_from_component");
        C1673830tYA c1673830tYALIZ = C1572980qvV.LIZ(this.LIZ.LIZJ);
        if (c1673830tYALIZ != null) {
            c19818112ZcLIZ.LIZJ(Boolean.valueOf(MannorSlideBackExperiment.LIZ((C146D) c1673830tYALIZ.getValue())), "is_scroll_back");
            c19818112ZcLIZ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ((C146D) c1673830tYALIZ.getValue(), true)), "is_direct_show");
        }
        c19818112ZcLIZ.LJIIJ(jSONObject);
        c19818112ZcLIZ.LJIIIZ();
    }
}
