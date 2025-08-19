package com.bytedance.android.annie.bridge.method.abs;

import X.C1421920mzr;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LoginResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("status")
    public String LIZIZ;

    @SerializedName("alreadyLoggedIn")
    public Boolean LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    public enum Code implements IResultCode {
        Success(1),
        Failed(0),
        InvalidParam(-3);

        public final int value;

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        Code(int i) {
            this.value = i;
        }
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public enum Status {
        LoggedIn,
        Cancelled;

        public static final C1421920mzr Companion = new Object() { // from class: X.0mzr
        };

        @Override // java.lang.Enum
        public String toString() {
            if (this == LoggedIn) {
                return "loggedIn";
            }
            if (this == Cancelled) {
                return "cancelled";
            }
            return "";
        }
    }

    public final void LIZ(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void LIZIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }
}
