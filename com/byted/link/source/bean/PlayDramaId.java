package com.byted.link.source.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class PlayDramaId extends Cmd {
    public String dramaId;

    public PlayDramaId() {
        super("PlayDramaId");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayDramaId{dramaId='");
        sb.append(this.dramaId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PlayDramaId(String str) {
        super("PlayDramaId");
        this.dramaId = str;
    }
}
