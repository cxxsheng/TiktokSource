package X;

import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.share.command.CommandTransVideo;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034750cvO implements InterfaceC1034840cvX {
    public final String LIZ = UGCMonitor.TYPE_VIDEO;

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJI() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIZ(Map<String, String> ecParams) {
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_content", this.LIZ));
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZJ(String str) throws JSONException {
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ == null || jSONObjectLJ.length() <= 0 || !Intrinsics.areEqual(jSONObjectLJ.optString("is_ec_shopping"), ProfileManager.VERSION)) {
            return null;
        }
        jSONObjectLJ.put("share_content", this.LIZ);
        return jSONObjectLJ;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJII(Object data) {
        Aweme aweme;
        AwemeStatus status;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof Aweme) && (status = (aweme = (Aweme) data).getStatus()) != null && status.isWithGoods()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("share_content", this.LIZ);
            String aid = aweme.getAid();
            if (aid != null) {
                linkedHashMap.put("video_id", aid);
            }
            String authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                linkedHashMap.put("author_id", authorUid);
            }
            return linkedHashMap;
        }
        return null;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            mapMutableMapOf.put("video_id", queryParameter);
        }
        JSONObject jSONObjectLJ = C1027390cjW.LJ(uri.getQueryParameter("meta_params"));
        if (jSONObjectLJ != null) {
            String strOptString = jSONObjectLJ.optString("sec_author_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                mapMutableMapOf.put("sec_author_id", strOptString);
            }
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // X.InterfaceC1034840cvX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJFF(java.lang.Object r8) throws org.json.JSONException {
        /*
            r7 = this;
            r4 = 0
            if (r8 != 0) goto L4
            return r4
        L4:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 == 0) goto L99
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r8.getStatus()
            if (r0 == 0) goto L44
            boolean r1 = r0.isWithGoods()
            r0 = 1
            if (r1 != r0) goto L44
        L1c:
            if (r0 == 0) goto L99
            java.lang.String r1 = r8.getAid()
            if (r1 == 0) goto L29
            java.lang.String r0 = "video_id"
            r4.put(r0, r1)
        L29:
            java.lang.String r1 = r8.getAuthorUid()
            if (r1 == 0) goto L34
            java.lang.String r0 = "author_id"
            r4.put(r0, r1)
        L34:
            java.lang.String r1 = r8.getSecAuthorUid()
            if (r1 == 0) goto L3f
            java.lang.String r0 = "sec_author_id"
            r4.put(r0, r1)
        L3f:
            java.lang.String r2 = "ec_share_enable_share_id_for_video_v1"
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L46
        L44:
            r0 = 0
            goto L1c
        L46:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Exception -> L59
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Exception -> L59
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r2, r1, r6, r0)     // Catch: java.lang.Exception -> L59
            if (r0 != 0) goto L57
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Exception -> L59
        L57:
            r6 = r0
            goto L65
        L59:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.set.CommerceSettings"
            java.lang.String r0 = "getSHARE_ENABLE_SHARE_ID_FOR_VIDEO"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
        L65:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r0 = r6.booleanValue()
            if (r0 == 0) goto L99
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r0 = r0.getCurrentSecUserId()
            r2.append(r0)
            r1 = 95
            r2.append(r1)
            java.lang.String r0 = r8.getAid()
            r2.append(r0)
            r2.append(r1)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "share_id"
            r4.put(r0, r1)
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1034750cvO.LJFF(java.lang.Object):org.json.JSONObject");
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LIZ(String str, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ != null) {
            String strOptString = jSONObjectLJ.optString("sec_author_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                linkedHashMap.put("sec_author_id", strOptString);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1034840cvX
    public final JSONObject LIZLLL(Uri uri, JSONObject ecParams) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ecParams, "ecParams");
        ecParams.put("share_content", this.LIZ);
        String queryParameter = uri.getQueryParameter("object_id");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
            ecParams.put("video_id", queryParameter);
        }
        return ecParams;
    }

    @Override // X.InterfaceC1034840cvX
    public final Map<String, String> LJIIIIZZ(Uri uri, Schema schema) {
        JSONObject jSONObjectLJ;
        CommandTransVideo video;
        String awemeId;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_content", this.LIZ));
        SchemaDetail schemeDetail = schema.getSchemeDetail();
        if (schemeDetail != null && (video = schemeDetail.getVideo()) != null && (awemeId = video.getAwemeId()) != null) {
            mapMutableMapOf.put("video_id", awemeId);
        }
        String queryParameter = uri.getQueryParameter("ecom_share_track_params");
        if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null && (jSONObjectLJ = C1027390cjW.LJ(queryParameter)) != null) {
            String strOptString = jSONObjectLJ.optString("sec_author_id");
            if (StringUtilKt.isNotNullOrEmpty(strOptString) && strOptString != null) {
                mapMutableMapOf.put("sec_author_id", strOptString);
            }
        }
        return mapMutableMapOf;
    }
}
