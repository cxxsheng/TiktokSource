package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TEI, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEI {
    public static final String LIZIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final boolean LJFF(CoverClipParams coverClipParams) {
        if (coverClipParams == null || coverClipParams.getDraftCoverWidth() <= coverClipParams.getDraftCoverHeight()) {
            return false;
        }
        return true;
    }

    public static final String LIZ(List<String> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt__StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public static final int LIZLLL(boolean z) {
        if (z) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 124, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawWidth() > ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawHeight()) {
            return true;
        }
        return false;
    }

    public static final int LIZJ(boolean z) {
        int iRoundToInt;
        int iRoundToInt2;
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 93, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return iRoundToInt + iRoundToInt2;
    }

    public static final void LJI(View container, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 124, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (z) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 93, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
    }

    public static final void LJII(View container, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (z) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
    }
}
