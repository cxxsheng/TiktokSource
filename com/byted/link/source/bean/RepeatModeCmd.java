package com.byted.link.source.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class RepeatModeCmd extends Cmd {
    public int repeatMode;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RepeatModeCmd{repeatMode=");
        sb.append(this.repeatMode);
        sb.append(", cmd='");
        sb.append(this.cmd);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RepeatModeCmd(int i) {
        super("RepeatMode");
        this.repeatMode = i;
    }
}
