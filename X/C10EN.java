package X;

import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10EN, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        ApmAgent.monitorStatusAndEvent("learning_book_comment_second_check_monitor", i, jSONObject, null, null);
    }

    public static void LJ(Integer num, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "book_detail");
        jSONObject.put("tab_id", num);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        ApmAgent.monitorStatusAndEvent("learning_loadmore", i, jSONObject, null, null);
    }

    public static void LIZ(C10EA config, BookCommentResp bookCommentResp) {
        int i;
        int i2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (bookCommentResp != null) {
            i = 0;
            i2 = bookCommentResp.status_code;
        } else {
            i = 1;
            i2 = -1;
        }
        C10EI c10ei = config.LIZLLL;
        if (c10ei instanceof C10E9) {
            str = "update";
        } else {
            str = "reply";
        }
        if (c10ei instanceof C10E6) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_retry", str);
        jSONObject.put("status_code", i2);
        jSONObject.put("publish_scene", str2);
        ApmAgent.monitorStatusAndEvent("learning_book_comment_publish_monitor", i, jSONObject, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c A[PHI: r0
      0x005c: PHI (r0v19 java.lang.Integer) = (r0v28 java.lang.Integer), (r0v31 java.lang.Integer) binds: [B:11:0x005a, B:7:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r3, java.lang.String r4, int r5, java.lang.Throwable r6) {
        /*
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "requestType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "request_type"
            r1.put(r0, r4)
            java.lang.String r2 = "tab_id"
            java.lang.String r0 = "0"
            r1.put(r2, r0)
            java.lang.String r0 = "enter_from"
            r1.put(r0, r3)
            java.lang.String r2 = "is_inner"
            r0 = 1
            r1.put(r2, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r2 = 0
            if (r6 == 0) goto L65
            java.lang.String r4 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "error_msg"
            r3.put(r0, r4)
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            if (r0 == 0) goto L87
            r0 = r6
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r0 = r0.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L46:
            if (r0 != 0) goto L5c
        L48:
            java.lang.Throwable r4 = r6.getCause()
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r4 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r4
            int r0 = r4.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L5a:
            if (r0 == 0) goto L65
        L5c:
            int r4 = r0.intValue()
            java.lang.String r0 = "error_code"
            r3.put(r0, r4)
        L65:
            java.lang.String r0 = "learning_response_result"
            com.bytedance.apm.ApmAgent.monitorStatusAndEvent(r0, r5, r1, r2, r3)
            return
        L6b:
            boolean r0 = r4 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L7a
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r4 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r4
            int r0 = r4.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L5a
        L7a:
            boolean r0 = r4 instanceof com.bytedance.article.common.monitor.stack.HttpResponseException
            if (r0 == 0) goto L65
            com.bytedance.article.common.monitor.stack.HttpResponseException r4 = (com.bytedance.article.common.monitor.stack.HttpResponseException) r4
            int r0 = r4.statusCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L5a
        L87:
            boolean r0 = r6 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L97
            r0 = r6
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r0 = r0.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L46
        L97:
            boolean r0 = r6 instanceof com.bytedance.article.common.monitor.stack.HttpResponseException
            if (r0 == 0) goto L48
            r0 = r6
            com.bytedance.article.common.monitor.stack.HttpResponseException r0 = (com.bytedance.article.common.monitor.stack.HttpResponseException) r0
            int r0 = r0.statusCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10EN.LIZJ(java.lang.String, java.lang.String, int, java.lang.Throwable):void");
    }

    public static void LIZIZ(final int i, final String str, final String str2, final String str3, final String str4) {
        Task.callInBackground(new Callable() { // from class: X.0GAX
            public final /* synthetic */ String e = "book_detail";

            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str5 = str3;
                int i2 = i;
                String str6 = str;
                jSONObject.put("request_id", str5);
                if (i2 == 1) {
                    jSONObject.putOpt("error_msg", str6);
                }
                JSONObject jSONObject2 = new JSONObject();
                String str7 = str2;
                String str8 = this.e;
                String str9 = str4;
                jSONObject2.putOpt("url", str7);
                jSONObject2.putOpt("enter_from", str8);
                jSONObject2.putOpt("type", str9);
                ApmAgent.monitorStatusAndEvent("learning_lynx_monitor", i, jSONObject2, null, jSONObject);
                return Unit.INSTANCE;
            }
        });
    }
}
