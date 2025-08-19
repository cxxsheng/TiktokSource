package com.bytedance.android.ec.model.response;

import X.C0NCC;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECFloatWindowDetailInfo implements Serializable {
    public static final C0NCC Companion = new Object() { // from class: X.0NCC
    };
    public static final long serialVersionUID = 1;

    @SerializedName("column_infos")
    public List<ECFloatWindowColumnInfo> columnInfos;

    @SerializedName("image")
    public String image;

    @SerializedName("layout")
    public ECFloatWindowColumnLayout layout = new ECFloatWindowColumnLayout();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_image")
    public ECUrlModel titleImage;

    public final List<ECFloatWindowColumnInfo> getColumnInfos() {
        return this.columnInfos;
    }

    public final String getImage() {
        return this.image;
    }

    public final ECFloatWindowColumnLayout getLayout() {
        return this.layout;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ECUrlModel getTitleImage() {
        return this.titleImage;
    }

    public final void setColumnInfos(List<ECFloatWindowColumnInfo> list) {
        this.columnInfos = list;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleImage(ECUrlModel eCUrlModel) {
        this.titleImage = eCUrlModel;
    }

    public final void setLayout(ECFloatWindowColumnLayout eCFloatWindowColumnLayout) {
        Intrinsics.checkNotNullParameter(eCFloatWindowColumnLayout, "<set-?>");
        this.layout = eCFloatWindowColumnLayout;
    }
}
