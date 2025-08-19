package X;

import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.salamander.anniex.ValidationAction;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377411HvE {
    public static final C2377401HvD LIZ = new C2377361Hv9<String>() { // from class: X.1HvD
        @Override // X.C2377361Hv9
        public final void LIZLLL(Map<String, C2377381HvB> rules) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            ValidationAction validationAction = ValidationAction.None;
            rules.put("sdk_version", new C2377381HvB("sdk_version", 100, validationAction));
            ValidationAction validationAction2 = ValidationAction.CutOff;
            rules.put("bid", new C2377381HvB("bid", 64, validationAction2));
            rules.put("pid", new C2377381HvB("pid", 100, validationAction2));
            ValidationAction validationAction3 = ValidationAction.Exception;
            rules.put("js_base_release", new C2377381HvB("js_base_release", 100, validationAction3));
            rules.put("js_base_env", new C2377381HvB("js_base_env", 100, validationAction3));
            rules.put("js_base_context_key", new C2377381HvB("js_base_context_key", 64, validationAction3));
            rules.put("js_base_context_value", new C2377381HvB("js_base_context_value", 128, validationAction3));
            rules.put("js_exception_js_info_exception", new C2377381HvB("js_exception_js_info_exception", 10000, validationAction3));
            rules.put("js_exception_native_info_error_msg", new C2377381HvB("js_exception_native_info_error_msg", 10000, validationAction3));
            rules.put("js_exception_root_cause", new C2377381HvB("js_exception_native_info_root_cause", 1000, validationAction3));
            rules.put("jsb_perf_info_jsb_name", new C2377381HvB("jsb_perf_info_jsb_name", 100, validationAction));
            rules.put("jsb_error_bridge_name", new C2377381HvB("jsb_error_bridge_name", 100, validationAction));
            rules.put("jsb_error_error_message", new C2377381HvB("jsb_error_error_message", 1000, validationAction2));
            rules.put("jsb_error_jsb_params", new C2377381HvB("jsb_error_jsb_params", 1000, ValidationAction.Discard));
            rules.put("schema", new C2377381HvB("schema", ReportExperiment.REPORT_RANDOM_MAX, validationAction2));
            rules.put("url", new C2377381HvB("url", ReportExperiment.REPORT_RANDOM_MAX, validationAction2));
            rules.put("end_to_end_error_msg", new C2377381HvB("end_to_end_error_msg", ReportExperiment.REPORT_RANDOM_MAX, validationAction2));
        }

        @Override // X.C2377361Hv9
        public final C2377371HvA<String> LIZIZ(String str, C2377381HvB rule) {
            String strSlice;
            String value = str;
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(rule, "rule");
            int length = value.length();
            int i = rule.LIZ;
            if (length <= i) {
                strSlice = value;
            } else {
                strSlice = RTSStringKt.slice(0, i, value);
            }
            return new C2377371HvA<>(value.length(), strSlice);
        }
    };
}
