package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784270Uis {
    public final String LIZ;
    public String LIZIZ;

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str != null) {
            return str;
        }
        try {
            this.LIZIZ = Uri.parse(this.LIZ).getQueryParameter("gd_label");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.mal18", "ggdlab", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return this.LIZIZ;
    }

    public C784270Uis(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public static void LIZ(List list, JSONObject jSONObject) throws JSONException {
        if (list.isEmpty()) {
            return;
        }
        InterfaceC784310Uiw interfaceC784310Uiw = (InterfaceC784310Uiw) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (interfaceC784310Uiw != null) {
            jSONObject.putOpt("first_stage", Long.valueOf(interfaceC784310Uiw.getTimestamp()));
        }
        jSONObject.putOpt("last_stage", Long.valueOf(((InterfaceC784310Uiw) list.get(list.size() - 1)).getTimestamp()));
    }
}
