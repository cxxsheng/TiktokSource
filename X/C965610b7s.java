package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.flow.api.ab.FlowSamplingReportEventConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("flow_sampling_report_event_config")
/* renamed from: X.0b7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965610b7s {

    @Group(isDefault = true, value = "线上")
    public static final FlowSamplingReportEventConfig LIZ;
    public static final FlowSamplingReportEventConfig LIZIZ;

    static {
        FlowSamplingReportEventConfig flowSamplingReportEventConfig = new FlowSamplingReportEventConfig(false, false, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        LIZ = flowSamplingReportEventConfig;
        LIZIZ = (FlowSamplingReportEventConfig) ABManager.getInstance().getValueSafely(true, "flow_sampling_report_event_config", 31744, FlowSamplingReportEventConfig.class, flowSamplingReportEventConfig);
    }
}
