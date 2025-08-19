package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191640h0R {
    public static final C1191640h0R LIZ = new C1191640h0R();

    public final Integer LIZ(String schema, String str, String str2, String str3, String str4, String str5) {
        Object objCreateFailure;
        String queryParameter;
        String queryParameter2;
        HashMap map;
        C1200360hEV c1200360hEVLIZ;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5 = str3;
        String queryParameter6 = str4;
        String queryParameter7 = str5;
        String queryParameter8 = str2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
        String queryParameter9 = null;
        if (iSearchAiServiceLIZ == null) {
            return null;
        }
        try {
            objCreateFailure = Uri.parse(schema);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.se.SearchAiPreloadUtils", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (queryParameter8 == null) {
            if (uri != null) {
                queryParameter8 = uri.getQueryParameter("enter_method");
            } else {
                queryParameter8 = null;
            }
            if (queryParameter8 == null) {
                queryParameter8 = "";
            }
        }
        if (queryParameter5 == null) {
            if (uri != null) {
                queryParameter5 = uri.getQueryParameter("enter_from");
            } else {
                queryParameter5 = null;
            }
            if (queryParameter5 == null) {
                queryParameter5 = "ai_summary_button";
            }
        }
        if (uri == null || (queryParameter = uri.getQueryParameter("search_keyword")) == null) {
            queryParameter = "";
        }
        if (queryParameter6 == null) {
            if (uri != null) {
                queryParameter6 = uri.getQueryParameter("enter_from_second");
            } else {
                queryParameter6 = null;
            }
        }
        if (queryParameter7 == null) {
            if (uri != null) {
                queryParameter7 = uri.getQueryParameter("ai_search_video_id");
            } else {
                queryParameter7 = null;
            }
        }
        if (uri != null) {
            queryParameter2 = uri.getQueryParameter("external_content_id");
        } else {
            queryParameter2 = null;
        }
        if (uri != null && (queryParameter4 = uri.getQueryParameter("request_params_extra")) != null) {
            map = (HashMap) GsonUtil.fromJson(queryParameter4, (Class) new HashMap().getClass());
        } else {
            map = null;
        }
        if (uri != null && (queryParameter3 = uri.getQueryParameter("image_info")) != null) {
            c1200360hEVLIZ = C0LKT.LIZ(queryParameter3, null);
        } else {
            c1200360hEVLIZ = null;
        }
        if (str == null) {
            if (uri != null) {
                queryParameter9 = uri.getQueryParameter("client_server_extra");
            }
        } else {
            queryParameter9 = str;
        }
        return Integer.valueOf(LIZIZ(this, iSearchAiServiceLIZ, queryParameter, queryParameter8, queryParameter5, queryParameter9, map, c1200360hEVLIZ, queryParameter7, queryParameter6, queryParameter2, 2048));
    }

    public static int LIZIZ(C1191640h0R c1191640h0R, ISearchAiService searchAiService, String searchKeyword, String source, String enterFrom, String str, HashMap map, C1200360hEV c1200360hEV, String str2, String str3, String str4, int i) {
        boolean z;
        C1189230gwY c1189230gwY;
        if ((i & 1024) != 0) {
            z = true;
        } else {
            z = false;
        }
        c1191640h0R.getClass();
        Intrinsics.checkNotNullParameter(searchAiService, "searchAiService");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C099T.LIZ()) {
            C1201850hGu.a.getClass();
            boolean zBl1 = C1201850hGu.bl1();
            SearchAiDeepThinkConfigSettings.LIZ.getClass();
            String strLJI = SearchAiDeepThinkConfigSettings.LIZ().LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            c1189230gwY = new C1189230gwY(zBl1, strLJI, C1201850hGu.al1());
        } else {
            c1189230gwY = null;
        }
        return searchAiService.LJFF(new C1189250gwa(0, searchKeyword, source, enterFrom, str, map, z, str2, str3, c1200360hEV, c1189230gwY, str4, 1), false);
    }
}
