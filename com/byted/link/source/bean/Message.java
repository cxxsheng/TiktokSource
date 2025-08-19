package com.byted.link.source.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class Message extends Cmd {
    public String data;
    public boolean handleInside;
    public String ip;
    public String message;
    public String name;
    public int port;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message{message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append('\'');
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", data=");
        sb.append(this.data);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Message(String str) {
        super(str);
    }
}
