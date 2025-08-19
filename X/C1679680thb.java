package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0thb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679680thb {
    public static final C1679680thb LIZ = new C1679680thb();

    public static int LIZIZ(View view) {
        if (view.getId() != -1) {
            return view.getId();
        }
        Object parent = view.getParent();
        if (parent == null || !(parent instanceof View)) {
            return -1;
        }
        return LIZIZ((View) parent);
    }

    public static String LIZ(View view) {
        try {
            int iLIZIZ = LIZIZ(view);
            if (iLIZIZ == -1) {
                return "";
            }
            String resourceEntryName = view.getContext().getResources().getResourceEntryName(iLIZIZ);
            Intrinsics.checkNotNullExpressionValue(resourceEntryName, "getResourceEntryName(...)");
            return resourceEntryName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.ver3", "gvent1na", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "error_view_entry_name";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.view.View r7) {
        /*
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 0
            java.lang.String r1 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout"
            java.lang.String r0 = "com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> L26
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)     // Catch: java.lang.Throwable -> L26
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L26
            boolean r5 = r1.contains(r0)     // Catch: java.lang.Throwable -> L26
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L24
            goto L3a
        L24:
            r4 = move-exception
            goto L28
        L26:
            r4 = move-exception
            r5 = 0
        L28:
            java.lang.String r3 = "c.s.a.u.aw.f.ut.ver3"
            java.lang.String r2 = "shoskchcanscr1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3a:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L41
            r5 = 0
        L41:
            boolean r0 = r7 instanceof android.widget.ScrollView
            if (r0 != 0) goto L5b
            boolean r0 = r7 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 != 0) goto L5b
            boolean r0 = r7 instanceof android.webkit.WebView
            if (r0 != 0) goto L5b
            boolean r0 = r7 instanceof X.AbstractC2139508Jq
            if (r0 != 0) goto L5b
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.common.widget.VerticalViewPager
            if (r0 != 0) goto L5b
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView
            if (r0 != 0) goto L5b
            if (r5 == 0) goto L5c
        L5b:
            r6 = 1
        L5c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1679680thb.LIZLLL(android.view.View):boolean");
    }

    public static void LIZJ(View v, String eventType, boolean z, VerticalViewPager verticalViewPager, Context context) {
        boolean z2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(verticalViewPager, "verticalViewPager");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!Intrinsics.areEqual("homepage_hot", eventType)) {
                return;
            }
            if (!Intrinsics.areEqual("nested_scroll", v.getTag(R.id.el_)) && z && v.getWidth() >= verticalViewPager.getWidth() && v.getHeight() >= verticalViewPager.getHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String strLIZ = LIZ(v);
            if (C156200c1.LIZ) {
                int width = v.getWidth() / verticalViewPager.getWidth();
                int height = v.getHeight() / verticalViewPager.getHeight();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("view_class_name", v.getClass().getCanonicalName());
                eventMapBuilderNewBuilder.appendParam("view_id", strLIZ);
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("can_Scroll", i);
                if (z2) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("unexpected", i2);
                eventMapBuilderNewBuilder.appendParam("width", v.getWidth());
                eventMapBuilderNewBuilder.appendParam("height", v.getHeight());
                eventMapBuilderNewBuilder.appendParam("width_ratio", width);
                eventMapBuilderNewBuilder.appendParam("height_ratio", height);
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("view_pager_can_scroll", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.VerticalViewPagerCanScrollHelper", "com.ss.android.ugc.aweme.feed.utils.VerticalViewPagerCanScrollHelper", "reportCanScrollEvent", "(Landroid/view/View;Ljava/lang/String;ZLcom/ss/android/ugc/aweme/common/widget/VerticalViewPager;Landroid/content/Context;)V", "0");
                CrashlyticsWrapper.log(4, "VerticalViewPager", "canScroll, intercept scroll. view: ".concat(v.getClass().getName()));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_class_name", v.getClass().getCanonicalName());
                jSONObject.put("view_id", strLIZ);
                jSONObject.put("width", v.getWidth());
                jSONObject.put("height", v.getHeight());
                jSONObject.put("vvp_width", verticalViewPager.getWidth());
                jSONObject.put("vvp_height", verticalViewPager.getHeight());
                ApmAgent.monitorEvent("vertical_view_pager_can_scroll", null, null, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.ver3", "rcanscr1e", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
