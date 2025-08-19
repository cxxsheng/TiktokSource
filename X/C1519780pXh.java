package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519780pXh implements IMethodInvocationListener {
    public final InterfaceC1426730n7c LIZ;

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, String str2) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
        IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(String str, String str2, int i, String str3) {
        onRejected(str, str2, i);
    }

    public C1519780pXh(InterfaceC1426730n7c mLogProvider) {
        Intrinsics.checkNotNullParameter(mLogProvider, "mLogProvider");
        this.LIZ = mLogProvider;
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
        LIZ(str, str2, timeLineEventSummary, false);
    }

    public final void LIZ(String str, String str2, TimeLineEventSummary timeLineEventSummary, boolean z) {
        int i;
        String string;
        String label;
        TimeLineEvent timeLineEvent;
        HashMap<String, Object> extra;
        Object obj;
        if (str2 == null || !C1482800oa3.LJI || !AnnieConfigSettingKeys.ALLOW_REPORT_JSB_LIST.LIZ().contains(str2)) {
            return;
        }
        String str3 = "";
        if (timeLineEventSummary != null) {
            List<TimeLineEvent> list = timeLineEventSummary.jsbCallTimeLineEvents;
            if (list == null) {
                return;
            }
            TimeLineEvent timeLineEvent2 = list.get(0);
            if (timeLineEvent2 == null || (extra = timeLineEvent2.getExtra()) == null || (obj = extra.get("params")) == null || (string = obj.toString()) == null) {
                string = "";
            }
            if (z) {
                List<TimeLineEvent> list2 = timeLineEventSummary.jsbCallTimeLineEvents;
                if (list2 == null || (timeLineEvent = (TimeLineEvent) CollectionsKt___CollectionsKt.last((List) list2)) == null || (label = timeLineEvent.getLabel()) == null) {
                    label = "";
                }
                if (Intrinsics.areEqual(label, "unknown_namespace")) {
                    i = -4;
                } else if (Intrinsics.areEqual(label, "not_registered_1")) {
                    i = -2;
                } else if (Intrinsics.areEqual(label, "label_call_handler_reject")) {
                    i = -1;
                } else {
                    i = -999;
                }
            } else {
                i = 1;
            }
        } else {
            i = 1;
            string = "";
        }
        Pair[] pairArr = new Pair[4];
        if (str != null) {
            str3 = str;
        }
        pairArr[0] = TuplesKt.to("url", StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"?"}, false, 0, 6, (Object) null).get(0));
        pairArr[1] = TuplesKt.to("method", str2);
        pairArr[2] = TuplesKt.to("code", String.valueOf(i));
        pairArr[3] = TuplesKt.to("params", string);
        this.LIZ.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
        LIZ(str, str2, timeLineEventSummary, true);
    }
}
