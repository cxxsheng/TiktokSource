package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class DramaInfo {
    public DramaBean[] dramaBeans;
    public String dramaId;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DramaInfo{dramaId='");
        sb.append(this.dramaId);
        sb.append('\'');
        sb.append(", dramaBeans=");
        sb.append(Arrays.toString(this.dramaBeans));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
