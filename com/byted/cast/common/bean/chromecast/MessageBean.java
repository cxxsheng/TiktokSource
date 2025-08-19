package com.byted.cast.common.bean.chromecast;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes38.dex */
public class MessageBean {
    public String content;
    public String id;
    public int type;

    public MessageBean() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageBean{type=");
        sb.append(this.type);
        sb.append(", id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MessageBean(String str) {
        this.id = str;
    }

    public MessageBean(int i, String str, String str2) {
        this.type = i;
        this.id = str;
        this.content = str2;
    }
}
