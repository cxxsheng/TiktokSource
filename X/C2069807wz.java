package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.07wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2069807wz {
    public static final void LIZ(Uri uri, Uri uri2) {
        Uri uri3;
        String string;
        String string2;
        String queryParameter;
        if (uri == null) {
            uri3 = uri2;
        } else {
            uri3 = uri;
        }
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String queryParameter2 = null;
            if (uri != null) {
                string = uri.toString();
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("short_link_url", string);
            if (uri2 != null) {
                string2 = uri2.toString();
            } else {
                string2 = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("url", string2);
            if (uri3 == null) {
                queryParameter = null;
            } else {
                queryParameter = uri3.getQueryParameter("ecom_cf_track");
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("ecom_cf_track", queryParameter);
            if (uri3 != null) {
                queryParameter2 = uri3.getQueryParameter("ecom_cf_report");
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("ecom_cf_report", queryParameter2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_tabkit_deeplink_enter_page_finder", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legoImp.task.ECMallSubsidyBootTaskKt", "com.ss.android.ugc.aweme.legoImp.task.ECMallSubsidyBootTaskKt", "mobEnterPageFinder", "(Landroid/net/Uri;Landroid/net/Uri;)V", ProfileManager.VERSION);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ecm57", "menpagfin5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
