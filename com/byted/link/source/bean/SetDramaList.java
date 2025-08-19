package com.byted.link.source.bean;

import com.byted.cast.common.bean.DramaBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class SetDramaList extends Cmd {
    public DramaBean[] dramaList;

    public SetDramaList() {
        super("SetDramaList");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetDramaList{dramaList=");
        sb.append(Arrays.toString(this.dramaList));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
