package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342840DPj extends C0DBG {
    public String d;
    public final String e;
    public final String f;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        appendParam("click_area", this.f);
        appendParam("page_name", this.e);
        appendParam("ecom_entrance_form", null);
        appendParam("combination_id", this.d);
        appendParam("btm_id", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342840DPj(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.e = "matching_middle_list";
        this.f = "blank";
    }
}
