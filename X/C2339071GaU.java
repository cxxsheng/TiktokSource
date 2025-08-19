package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339071GaU {
    public static final String LIZ(ServiceBuilder serviceBuilder) {
        String string;
        Intrinsics.checkNotNullParameter(serviceBuilder, "<this>");
        Object obj = serviceBuilder.LJIIL.get("biz_id");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LIZIZ(ServiceBuilder serviceBuilder) {
        String string;
        Intrinsics.checkNotNullParameter(serviceBuilder, "<this>");
        Object obj = serviceBuilder.LJIIL.get("enter_from");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LJ(ServiceBuilder serviceBuilder) {
        String string;
        Intrinsics.checkNotNullParameter(serviceBuilder, "<this>");
        Object obj = serviceBuilder.LJIIL.get("page_name");
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public static final String LIZJ(ServiceBuilder serviceBuilder) {
        Intrinsics.checkNotNullParameter(serviceBuilder, "<this>");
        Fragment fragment = serviceBuilder.LIZIZ;
        if (fragment != null) {
            return fragment.getClass().getSimpleName();
        }
        if (serviceBuilder.getActivity() != null) {
            Activity activity = serviceBuilder.getActivity();
            if (activity != null) {
                return activity.getClass().getSimpleName();
            }
            return "";
        }
        Activity activityLIZJ = C616710O0s.LIZJ();
        if (activityLIZJ != null) {
            return activityLIZJ.getClass().getSimpleName();
        }
        return "";
    }

    public static final String LIZLLL(ServiceBuilder serviceBuilder) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(serviceBuilder, "<this>");
        Fragment fragment = serviceBuilder.LIZIZ;
        if (fragment != null) {
            String string3 = Integer.valueOf(fragment.hashCode()).toString();
            if (string3 == null) {
                return "";
            }
            return string3;
        }
        if (serviceBuilder.getActivity() != null) {
            Activity activity = serviceBuilder.getActivity();
            if (activity == null || (string2 = Integer.valueOf(activity.hashCode()).toString()) == null) {
                return "";
            }
            return string2;
        }
        Activity activityLIZJ = C616710O0s.LIZJ();
        if (activityLIZJ == null || (string = Integer.valueOf(activityLIZJ.hashCode()).toString()) == null) {
            return "";
        }
        return string;
    }
}
