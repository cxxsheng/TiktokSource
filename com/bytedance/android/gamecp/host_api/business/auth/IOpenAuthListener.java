package com.bytedance.android.gamecp.host_api.business.auth;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public interface IOpenAuthListener {
    void LIZ(int i, String str);

    void onFail(int i, String str);

    void onSuccess(String str, String str2);

    public static final class OpenData {

        @SerializedName("cloud_authorize_id")
        public String LIZ = "";

        @SerializedName("scope")
        public String LIZIZ = "";

        @SerializedName("client_key")
        public String LIZJ = "";

        @SerializedName("extra_info")
        public JsonObject LIZLLL;

        public final String LIZ() {
            return this.LIZJ;
        }

        public final JsonObject LIZIZ() {
            return this.LIZLLL;
        }

        public final String LIZJ() {
            return this.LIZIZ;
        }

        public final String getAuthId() {
            return this.LIZ;
        }
    }

    public static final class ResultData {

        @SerializedName("auth_code")
        public String LIZIZ;

        @SerializedName("error_code")
        public int LIZJ;

        @SerializedName("extra_info")
        public JsonObject LJFF;

        @SerializedName("cloud_authorize_id")
        public String LIZ = "";

        @SerializedName("error_msg")
        public String LIZLLL = "";

        @SerializedName("granted_permissions")
        public String LJ = "";

        public final void setAuthCode(String str) {
            this.LIZIZ = str;
        }

        public final void setAuthId(String str) {
            this.LIZ = str;
        }

        public final void setErrorCode(int i) {
            this.LIZJ = i;
        }

        public final void setErrorMsg(String str) {
            this.LIZLLL = str;
        }

        public final void setGrantedPermissions(String str) {
            this.LJ = str;
        }
    }
}
