package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelperKt$addTagNameInLabelName$1$1;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0CzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335970CzY {
    public static final String LIZ(String labelName) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        if (StringsKt__StringsKt.isBlank(labelName)) {
            return "regular_customer";
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(StringsKt__StringsKt.split$default((CharSequence) labelName, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        mutableSet.add("regular_customer");
        return CollectionsKt___CollectionsKt.joinToString$default(mutableSet, null, null, null, 0, null, (AnchorV3TrackerHelperKt$addTagNameInLabelName$1$1) new Function1<String, CharSequence>() { // from class: com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelperKt$addTagNameInLabelName$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                return Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
        }, 31, null);
    }

    public static final void LIZIZ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C321120Cbb)) {
                    obj = null;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    c321120Cbb.LIZ(baseMetricsEvent, null);
                }
            }
        }
    }

    public static final void LIZJ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        Object obj = null;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj2 = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (obj2 instanceof C321120Cbb) {
                    obj = obj2;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    baseMetricsEvent.appendBaseParams(c321120Cbb.LIZ);
                }
            }
        }
    }

    public static void LIZLLL(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C321120Cbb)) {
                    obj = null;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    c321120Cbb.LIZ(baseMetricsEvent, null);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }

    public static final void LJ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C321120Cbb)) {
                    obj = null;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    baseMetricsEvent.appendBaseParams(c321120Cbb.LIZ);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }
}
