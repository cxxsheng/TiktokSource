package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1F6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305621F6n {
    public static MultiTabRouterParams LIZ(Uri uri) {
        MultiTabRouterParams multiTabRouterParams = new MultiTabRouterParams(null, null, null, null, null, null, null, null, null, null, null, null, "h5", null, null);
        if (uri != null) {
            multiTabRouterParams.setPopup(uri.getQueryParameter("lmt_is_popup"));
            multiTabRouterParams.setRadius(uri.getQueryParameter("lmt_radius"));
            multiTabRouterParams.setDragBack(uri.getQueryParameter("lmt_drag_back"));
            multiTabRouterParams.setDisableOutsideClickClose(uri.getQueryParameter("lmt_disable_outside_click_close"));
            multiTabRouterParams.setHeightPercent(uri.getQueryParameter("lmt_height_percent"));
            multiTabRouterParams.setEnablePullDownClose(uri.getQueryParameter("lmt_enable_pull_down_close"));
            multiTabRouterParams.setMaskBgColor(uri.getQueryParameter("lmt_mask_bg_color"));
            multiTabRouterParams.setDragByGesture(uri.getQueryParameter("lmt_drag_by_gesture"));
            multiTabRouterParams.setAnchorTag(uri.getQueryParameter("lmt_anchor_tag"));
            multiTabRouterParams.setAnchorUrl(uri.getQueryParameter("lmt_anchor_url"));
            multiTabRouterParams.setApiDslKey(uri.getQueryParameter("lmt_api_dsl_key"));
            multiTabRouterParams.setAnchorType(uri.getQueryParameter("lmt_anchor_type"));
            multiTabRouterParams.setResizeVideo(uri.getQueryParameter("lmt_resize_video"));
            multiTabRouterParams.setContainerBgColor(uri.getQueryParameter("lmt_container_bg_color"));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    linkedHashMap.put(str, queryParameter);
                }
            }
            multiTabRouterParams.setUrlQueryParams(linkedHashMap);
        }
        return multiTabRouterParams;
    }

    public static boolean LIZIZ(Uri uri) {
        String host;
        Object objCreateFailure;
        Boolean boolLIZ;
        if (uri == null || (host = uri.getHost()) == null || host.length() == 0 || !CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webview_popup", "lynxview", "lynxview_popup"}).contains(host)) {
            return false;
        }
        try {
            String queryParameter = uri.getQueryParameter("lmt_app_version");
            if (queryParameter != null) {
                objCreateFailure = Long.valueOf(Long.parseLong(queryParameter));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.mul79", "neeint", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l == null || AppContextManager.INSTANCE.getVersionCode() < l.longValue()) {
            return false;
        }
        C01MU c01mu = (C01MU) SettingsManager.getInstance().getValueSafely("life_multi_tab_settings", C01MU.class, null);
        if (c01mu != null && (boolLIZ = c01mu.LIZ()) != null && !boolLIZ.booleanValue()) {
            return false;
        }
        return true;
    }
}
