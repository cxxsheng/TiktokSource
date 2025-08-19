package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0DBG, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0DBG extends BaseMetricsEvent {
    public static final Map<String, String> c = new LinkedHashMap();
    public final String a;
    public boolean b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public final String getEventName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
        String str;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        if (StringsKt__StringsJVMKt.startsWith$default(this.a, "livesdk", false, 2, null)) {
            if (this.b) {
                str = "livesdk_matching_product_middle";
            } else {
                str = "livesdk_no_pic_matching_product_middle";
            }
        } else if (this.b) {
            str = "matching_product_middle";
        } else {
            str = "no_pic_matching_product_middle";
        }
        appendParam("page_name", str, c330210CqG);
        for (Map.Entry entry : ((LinkedHashMap) c).entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            InterfaceC330220CqH.LIZ.getClass();
            appendParam(str2, str3, C330200CqF.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DBG(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a = eventName;
        this.b = true;
    }
}
