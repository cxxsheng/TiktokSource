package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262031DYw {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public static void LIZ(ShowVideoMetricsEvent showVideoMetricsEvent, FragmentActivity fragmentActivity) {
        String string;
        Intent intent;
        Bundle extras;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        Map<String, String> map = showVideoMetricsEvent.LJIILIIL;
        Intrinsics.checkNotNull(map);
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("pre_tab_name");
        } else {
            string = null;
        }
        ((HashMap) map).put("pre_tab_name", string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    public static void LIZIZ(ShowVideoMetricsEvent showVideoMetricsEvent, C2261681DXn c2261681DXn) {
        Boolean boolValueOf;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        Map<String, String> map = showVideoMetricsEvent.LJIILIIL;
        Intrinsics.checkNotNull(map);
        ((HashMap) map).put("type", "sub_page");
        if (c2261681DXn != null) {
            boolValueOf = Boolean.valueOf(c2261681DXn.f4726J);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            showVideoMetricsEvent.LJJIIJ = "dual";
        } else {
            showVideoMetricsEvent.LJJIIJ = "triplex";
        }
    }
}
