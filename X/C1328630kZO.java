package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328630kZO extends AbstractC19823812aX<DuxPopupNotice> {
    public DuxPopupNotice b;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d A[PHI: r5 r6 r7 r8
      0x003d: PHI (r5v1 java.lang.String) = (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:9:0x003b, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r6v0 java.lang.String) = (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:9:0x003b, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r7v1 java.lang.String) = (r7v4 java.lang.String), (r7v5 java.lang.String) binds: [B:9:0x003b, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r8v1 java.lang.String) = (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:9:0x003b, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045 A[PHI: r5 r6 r7 r8
      0x0045: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:11:0x0043, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:11:0x0043, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:11:0x0043, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:11:0x0043, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fc  */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C112J r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328630kZO.LIZLLL(X.112J):java.lang.Object");
    }

    public static void LJFF(Map map, boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        eventMapBuilderNewBuilder.appendParam("action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("order_center_snack_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterGuideTask", "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterGuideTask", "mobSnackBarClick", "(Ljava/util/Map;Z)V", "0");
    }

    public static void LJI(FragmentActivity fragmentActivity, String str, Map map) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.addQueryParameter(builderBuildUpon, "guide_type", (String) map.get("guide_type"));
        SmartRouter.buildRoute(fragmentActivity, builderBuildUpon.build().toString()).open();
    }
}
