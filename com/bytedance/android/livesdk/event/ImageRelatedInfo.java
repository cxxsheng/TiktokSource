package com.bytedance.android.livesdk.event;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ImageRelatedInfo {
    public final List<ImageSendInfo> LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageRelatedInfo)) {
            return false;
        }
        ImageRelatedInfo imageRelatedInfo = (ImageRelatedInfo) obj;
        return Intrinsics.areEqual(this.LIZ, imageRelatedInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, imageRelatedInfo.LIZIZ);
    }

    public final int hashCode() {
        List<ImageSendInfo> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageRelatedInfo(infoList=");
        sb.append(this.LIZ);
        sb.append(", imageType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImageType() {
        return this.LIZIZ;
    }

    public final List<ImageSendInfo> getInfoList() {
        return this.LIZ;
    }

    public ImageRelatedInfo(List<ImageSendInfo> list, String imageType) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        this.LIZ = list;
        this.LIZIZ = imageType;
    }
}
