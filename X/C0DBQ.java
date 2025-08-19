package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.model.InnerFlowAdData;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBQ extends BaseMetricsEvent {
    public final InnerFlowAdRawData a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        Long creativeId;
        Long creativeId2;
        InnerFlowAdData adData = this.a.getAdData();
        String string2 = null;
        if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
            string = creativeId2.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("cid", string, c330210CqG);
        InnerFlowAdData adData2 = this.a.getAdData();
        if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
            string2 = creativeId.toString();
        }
        appendParam("value", string2, c330210CqG);
        appendParam("log_extra", this.a.getLogExtra(), c330210CqG);
        appendParam("is_ad_event", ProfileManager.VERSION, c330210CqG);
        appendParam("tag", "embeded_ad", c330210CqG);
        appendParam("category", "umeng", c330210CqG);
        appendParam("nt", "4", c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DBQ(InnerFlowAdRawData logExtra) {
        super("show");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.a = logExtra;
    }
}
