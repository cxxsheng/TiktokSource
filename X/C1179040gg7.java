package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.commodity.mob.SearchOpenSchemaEvent;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179040gg7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri uri, String scene) {
        Set<String> queryParameterNames;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C218700m6.LIZ != 0) {
            if (uri != null) {
                queryParameterNames = uri.getQueryParameterNames();
            } else {
                queryParameterNames = null;
            }
            SearchOpenSchemaEvent searchOpenSchemaEvent = new SearchOpenSchemaEvent();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str : queryParameterNames) {
                    searchOpenSchemaEvent.LIZLLL(str, uri.getQueryParameter(str));
                }
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                searchOpenSchemaEvent.LJJI("schema_uri", string);
                searchOpenSchemaEvent.LJJI("protocol", uri.getScheme());
                searchOpenSchemaEvent.LJJI("host", uri.getAuthority());
                searchOpenSchemaEvent.LJJI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
            }
            searchOpenSchemaEvent.LJJI("is_commodity", ProfileManager.VERSION);
            searchOpenSchemaEvent.LJJI("scene_des", scene);
            searchOpenSchemaEvent.post();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final android.net.Uri r5, final java.lang.String r6) {
        /*
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIJJI()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L77
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.commodity.absettings.EcomSearchSchemaConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.commodity.absettings.VerifyConfig r0 = (com.ss.android.ugc.aweme.discover.commodity.absettings.VerifyConfig) r0
            int r0 = r0.getInhouseEnable()
            if (r0 != r4) goto L77
        L1b:
            com.ss.android.ugc.aweme.discover.commodity.api.SearchActivityShowResultTaskApi$RealApi r0 = com.ss.android.ugc.aweme.discover.commodity.api.SearchActivityShowResultTaskApi.LIZ
            int r0 = r6.hashCode()
            switch(r0) {
                case -1242055820: goto L4f;
                case -1065607629: goto L61;
                case -650553321: goto L58;
                case 1804085333: goto L6c;
                default: goto L24;
            }
        L24:
            if (r5 == 0) goto L4d
            java.lang.String r1 = r5.toString()
        L2a:
            com.ss.android.ugc.aweme.discover.commodity.api.SearchActivityShowResultTaskApi$RealApi r0 = com.ss.android.ugc.aweme.discover.commodity.api.SearchActivityShowResultTaskApi.LIZ
            io.reactivex.Observable r0 = r0.sendSchemaVerifyObservable(r3, r1)
            io.reactivex.Single r1 = io.reactivex.Single.fromObservable(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Single r1 = r1.observeOn(r0)
            X.0ggQ r0 = new X.0ggQ
            r0.<init>()
            r1.subscribe(r0)
        L4c:
            return
        L4d:
            r1 = 0
            goto L2a
        L4f:
            java.lang.String r0 = "saas_mall_search"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L69
            goto L24
        L58:
            java.lang.String r0 = "complex_search"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L69
            goto L24
        L61:
            java.lang.String r0 = "mall_search"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L24
        L69:
            r3 = 1001(0x3e9, float:1.403E-42)
            goto L24
        L6c:
            java.lang.String r0 = "photo_search"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L24
            r3 = 2001(0x7d1, float:2.804E-42)
            goto L24
        L77:
            boolean r0 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIJJI()
            if (r0 != 0) goto L4c
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "ecom_search_schema_verify_online"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r2.getIntValue(r4, r1, r0, r3)
            if (r0 != r4) goto L4c
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1179040gg7.LIZIZ(android.net.Uri, java.lang.String):void");
    }
}
