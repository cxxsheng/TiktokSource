package com.byted.link.source.bean;

import com.byted.cast.common.bean.DramaBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class AddDramaList extends SetDramaList {
    public String insertBeforeDramaId;

    public AddDramaList() {
        this.cmd = "AddDramaList";
    }

    @Override // com.byted.link.source.bean.SetDramaList
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddDramaList{insertBeforeDramaId='");
        sb.append(this.insertBeforeDramaId);
        sb.append('\'');
        sb.append(", dramaList=");
        sb.append(Arrays.toString(this.dramaList));
        sb.append(", cmd='");
        sb.append(this.cmd);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AddDramaList(DramaBean[] dramaBeanArr, String str) {
        this.dramaList = dramaBeanArr;
        this.cmd = "AddDramaList";
        this.insertBeforeDramaId = str;
    }
}
