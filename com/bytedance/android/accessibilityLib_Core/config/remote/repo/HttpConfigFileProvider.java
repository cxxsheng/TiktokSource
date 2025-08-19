package com.bytedance.android.accessibilityLib_Core.config.remote.repo;

import X.C563100Lw1;
import X.C563370LwS;
import X.InterfaceC563060Lvx;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class HttpConfigFileProvider implements InterfaceC563060Lvx {
    public final String LIZ = "https://a11y.bytedance.net/";
    public final String LIZIZ = "https://welfare.zijieapi.com/";
    public final C563100Lw1 LIZJ = new C563100Lw1(0);
    public String LIZLLL = "";
    public long LJ = -1;

    public interface AccessibilityDataService {
        @GET("{url}")
        Object getAccessibilityConfigData(@Path("url") String str, Continuation<? super AccessibilityDataResponse> continuation);
    }

    public interface AccessibilityDebugDataService {
        @GET("/api/application/get_json_dev_for_native?app_id=1128&platform=android")
        Object getAccessibilityConfigData(Continuation<? super AccessibilityDebugDataResponse> continuation);
    }

    public interface AccessibilityHttpService {
        @GET("/v3/accessibility/label?product_id=100006")
        Object getAccessibilityConfig(@Query("label_id") String str, Continuation<? super AccessibilityHttpResponse> continuation);
    }

    public static final class A11YJsonDevResponse implements Serializable {

        @SerializedName("data")
        @Required
        public JsonArray data;

        public final JsonArray getData() {
            return this.data;
        }

        public String toString() {
            String string;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("A11YJsonDevResponse(data=");
            JsonArray jsonArray = this.data;
            if (jsonArray != null) {
                string = jsonArray.toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setData(JsonArray jsonArray) {
            this.data = jsonArray;
        }
    }

    public static final class AccessibilityDataResponse extends BaseResponse {

        @SerializedName("data")
        @Required
        public JsonArray a;

        public final JsonArray LJJLIIIJLJLI() {
            return this.a;
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessibilityDataResponse(data=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class AccessibilityDebugDataResponse extends BaseResponse {

        @SerializedName("data")
        @Required
        public AccessibilityDebugResponse a;

        public final AccessibilityDebugResponse LJJLIIIJLJLI() {
            return this.a;
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessibilityDebugDataResponse(data=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class AccessibilityDebugResponse implements Serializable {

        @SerializedName("a11y_json_dev")
        @Required
        public A11YJsonDevResponse data;

        @SerializedName("edit_time")
        @Required
        public Long editTime = -1L;

        public final A11YJsonDevResponse getData() {
            return this.data;
        }

        public final Long getEditTime() {
            return this.editTime;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessibilityDebugResponse(data=");
            sb.append(this.data);
            sb.append(",editTime=");
            sb.append(this.editTime);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setData(A11YJsonDevResponse a11YJsonDevResponse) {
            this.data = a11YJsonDevResponse;
        }

        public final void setEditTime(Long l) {
            this.editTime = l;
        }
    }

    public static final class AccessibilityHttpResponse extends BaseResponse {

        @SerializedName("data")
        @Required
        public AccessibilityResponse a;

        public final AccessibilityResponse LJJLIIIJLJLI() {
            return this.a;
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessibilityHttpResponse(data=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    public static final class AccessibilityResponse implements Serializable {

        @SerializedName("label_backup_url")
        @Required
        public String label_backup_url;

        @SerializedName("label_url")
        @Required
        public String label_url;

        @SerializedName("label_id")
        @Required
        public String lable_id = "";

        public final String getLabel_backup_url() {
            return this.label_backup_url;
        }

        public final String getLabel_url() {
            return this.label_url;
        }

        public final String getLable_id() {
            return this.lable_id;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessibilityResponse(label_url=");
            sb.append(this.label_url);
            sb.append(", label_backup_url=");
            sb.append(this.label_backup_url);
            sb.append(", label_id=");
            sb.append(this.lable_id);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setLabel_backup_url(String str) {
            this.label_backup_url = str;
        }

        public final void setLabel_url(String str) {
            this.label_url = str;
        }

        public final void setLable_id(String str) {
            this.lable_id = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089 A[Catch: Exception -> 0x00d5, TryCatch #1 {Exception -> 0x00d5, blocks: (B:19:0x006d, B:20:0x0070, B:23:0x0089, B:25:0x0091, B:27:0x0097, B:28:0x009b, B:34:0x00a9, B:36:0x00b4, B:39:0x00bd), top: B:49:0x006d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:21:0x0073, B:22:0x0076, B:25:0x0092, B:27:0x00bd, B:32:0x00c8, B:34:0x00d0, B:36:0x00d6, B:41:0x00e1, B:43:0x00e9, B:45:0x00f0, B:52:0x00fe, B:58:0x010a), top: B:84:0x0073 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation r16) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC563060Lvx
    public final Object LIZ(boolean z, Continuation continuation) {
        if (C563370LwS.LIZIZ) {
            return LIZJ(continuation);
        }
        return LIZIZ(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r15, kotlin.coroutines.Continuation<? super com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider.AccessibilityDataResponse> r16) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider.LIZLLL(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
