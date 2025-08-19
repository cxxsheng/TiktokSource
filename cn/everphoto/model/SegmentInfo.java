package cn.everphoto.model;

import cn.everphoto.core.localmedia.Asset;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SegmentInfo implements Serializable {
    public final Asset material;
    public final OptimizeInfo optimizeInfo;

    public final Asset getMaterial() {
        return this.material;
    }

    public final OptimizeInfo getOptimizeInfo() {
        return this.optimizeInfo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SegmentInfo(material=");
        sb.append(this.material);
        sb.append(", optimizeInfo=");
        sb.append(this.optimizeInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SegmentInfo(Asset material, OptimizeInfo optimizeInfo) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(optimizeInfo, "optimizeInfo");
        this.material = material;
        this.optimizeInfo = optimizeInfo;
    }
}
