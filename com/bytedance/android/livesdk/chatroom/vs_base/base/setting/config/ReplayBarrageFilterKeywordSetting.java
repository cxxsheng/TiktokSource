package com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config;

import X.C2388521IVj;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class ReplayBarrageFilterKeywordSetting implements Serializable {
    public static final C2388521IVj Companion = new Object() { // from class: X.1IVj
    };
    public static final long serialVersionUID = 1;

    @SerializedName("filter_keyword_limit")
    public int mFilterKeywordLimit;

    @SerializedName("filter_keyword_content")
    public String mFilterKeywordListJson = "";

    @SerializedName("has_show_red_hot")
    public boolean mHasClickedRedHot;

    @SerializedName("is_filter_keyword_open")
    public boolean mIsFilterKeywordOpen;

    public final int getMFilterKeywordLimit() {
        return this.mFilterKeywordLimit;
    }

    public final String getMFilterKeywordListJson() {
        return this.mFilterKeywordListJson;
    }

    public final boolean getMHasClickedRedHot() {
        return this.mHasClickedRedHot;
    }

    public final boolean getMIsFilterKeywordOpen() {
        return this.mIsFilterKeywordOpen;
    }

    public final void setMFilterKeywordLimit(int i) {
        this.mFilterKeywordLimit = i;
    }

    public final void setMHasClickedRedHot(boolean z) {
        this.mHasClickedRedHot = z;
    }

    public final void setMIsFilterKeywordOpen(boolean z) {
        this.mIsFilterKeywordOpen = z;
    }

    public final void setMFilterKeywordListJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mFilterKeywordListJson = str;
    }
}
