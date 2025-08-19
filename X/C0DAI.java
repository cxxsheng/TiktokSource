package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DAI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAI extends BaseMetricsEvent {
    public final JSONObject a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strOptString = this.a.optString("cid");
        String strOptString2 = this.a.optString("log_extra");
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("cid", strOptString, c330210CqG);
        appendParam("value", strOptString, c330210CqG);
        appendParam("log_extra", strOptString2, c330210CqG);
        appendParam("is_ad_event", ProfileManager.VERSION, c330210CqG);
        appendParam("category", "umeng", c330210CqG);
        appendParam("nt", "4", c330210CqG);
        appendParam("tag", "draw_ad", c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DAI(JSONObject enterInfo) {
        super("otherclick");
        Intrinsics.checkNotNullParameter(enterInfo, "enterInfo");
        this.a = enterInfo;
    }
}
