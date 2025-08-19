package com.bytedance.android.ec.adapter.api.model;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ECLoginParams {
    public static final Companion Companion = new Companion();
    public final String actionType;
    public final String enterFrom;
    public final int fromType;
    public final String imageUrl;
    public final String msg;
    public final String source;

    @JvmStatic
    public static final Builder builder() {
        return Companion.builder();
    }

    public static final class Builder {
        public int fromType;
        public String msg = "";
        public String imageUrl = "";
        public String source = "";
        public String enterFrom = "";
        public String actionType = "";

        public final String getActionType$ec_adapter_api_release() {
            return this.actionType;
        }

        public final String getEnterFrom$ec_adapter_api_release() {
            return this.enterFrom;
        }

        public final int getFromType$ec_adapter_api_release() {
            return this.fromType;
        }

        public final String getImageUrl$ec_adapter_api_release() {
            return this.imageUrl;
        }

        public final String getMsg$ec_adapter_api_release() {
            return this.msg;
        }

        public final String getSource$ec_adapter_api_release() {
            return this.source;
        }

        public final ECLoginParams build() {
            return new ECLoginParams(this);
        }

        public final Builder setFromType(int i) {
            this.fromType = i;
            return this;
        }

        public final void setFromType$ec_adapter_api_release(int i) {
            this.fromType = i;
        }

        public final Builder setActionType(String actionType) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.actionType = actionType;
            return this;
        }

        public final void setActionType$ec_adapter_api_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.actionType = str;
        }

        public final Builder setEnterFrom(String enterFrom) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.enterFrom = enterFrom;
            return this;
        }

        public final void setEnterFrom$ec_adapter_api_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterFrom = str;
        }

        public final Builder setImageUrl(String imageUrl) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.imageUrl = imageUrl;
            return this;
        }

        public final void setImageUrl$ec_adapter_api_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.imageUrl = str;
        }

        public final Builder setMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            return this;
        }

        public final void setMsg$ec_adapter_api_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.msg = str;
        }

        public final Builder setSource(String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            return this;
        }

        public final void setSource$ec_adapter_api_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.source = str;
        }
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getSource() {
        return this.source;
    }

    public static final class Companion {
        @JvmStatic
        public final Builder builder() {
            return new Builder();
        }
    }

    public ECLoginParams(Builder builder) {
        this.msg = builder.getMsg$ec_adapter_api_release();
        this.imageUrl = builder.getImageUrl$ec_adapter_api_release();
        this.fromType = builder.getFromType$ec_adapter_api_release();
        this.source = builder.getSource$ec_adapter_api_release();
        this.enterFrom = builder.getEnterFrom$ec_adapter_api_release();
        this.actionType = builder.getActionType$ec_adapter_api_release();
    }
}
