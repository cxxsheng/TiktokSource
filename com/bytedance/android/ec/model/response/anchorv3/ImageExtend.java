package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImageExtend implements Serializable {

    @SerializedName("images")
    public final List<ECUrlModel> images;

    @SerializedName("label")
    public final String label;

    @SerializedName("type")
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.type, this.label, this.images};
    }

    public final ImageExtend copy(String type, String label, List<? extends ECUrlModel> images) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(images, "images");
        return new ImageExtend(type, label, images);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageExtend) {
            return CheckNpe.checkEqual(((ImageExtend) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageExtend:%s,%s,%s", getObjects());
    }

    public final List<ECUrlModel> getImages() {
        return this.images;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getType() {
        return this.type;
    }

    public ImageExtend() {
        this("", "", new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageExtend(String type, String label, List<? extends ECUrlModel> images) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(images, "images");
        this.type = type;
        this.label = label;
        this.images = images;
    }
}
