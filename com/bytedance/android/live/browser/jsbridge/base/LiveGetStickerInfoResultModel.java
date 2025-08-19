package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveGetStickerInfoResultModel implements com.bytedance.android.annie.bridge.method.abs.IResultModel {

    @SerializedName("code")
    public Code LIZ;

    @SerializedName("is_added")
    public Boolean LIZIZ;

    public enum Code implements com.bytedance.android.annie.bridge.method.abs.IResultCode {
        Success(1),
        Failed(0),
        NO_PERMISSION(-1),
        NOT_REGISTER(-2),
        FetchStickerListFail(-1001),
        NotFoundSticker(-1002);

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

    public final void LIZ(Code code) {
        this.LIZ = code;
    }

    public final void LIZIZ(Boolean bool) {
        this.LIZIZ = bool;
    }
}
