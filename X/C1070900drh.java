package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070900drh {
    @JvmStatic
    public static HotSpotParam LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        HotSpotParam hotSpotParam = ((C1070910dri) ViewModelProviders.of((FragmentActivity) activity).get(C1070910dri.class)).a;
        if (hotSpotParam == null) {
            return new HotSpotParam();
        }
        return hotSpotParam;
    }
}
