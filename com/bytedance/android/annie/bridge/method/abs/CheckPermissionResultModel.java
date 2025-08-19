package com.bytedance.android.annie.bridge.method.abs;

import X.C1518610pVo;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class CheckPermissionResultModel implements IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("status")
    public String LIZJ;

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

    /* loaded from: classes26.dex */
    public enum Status {
        Permitted,
        Denied,
        Undetermined,
        Restricted;

        public static final C1518610pVo Companion = new Object() { // from class: X.0pVo
        };

        @Override // java.lang.Enum
        public String toString() {
            if (this == Permitted) {
                return "permitted";
            }
            if (this == Denied) {
                return "denied";
            }
            if (this == Undetermined) {
                return "undetermined";
            }
            if (this == Restricted) {
                return "restricted";
            }
            return "";
        }
    }

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }
}
