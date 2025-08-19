package com.alibaba.fastjson.parser;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;

/* loaded from: classes49.dex */
public class ParseContext {
    public final Object fieldName;
    public Object object;
    public final ParseContext parent;
    public transient String path;
    public Type type;

    public String toString() {
        if (this.path == null) {
            if (this.parent == null) {
                this.path = "$";
            } else if (this.fieldName instanceof Integer) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.parent.toString());
                sb.append("[");
                sb.append(this.fieldName);
                sb.append("]");
                this.path = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.parent.toString());
                sb2.append(".");
                sb2.append(this.fieldName);
                this.path = StringBuilderCache.release(sb2);
            }
        }
        return this.path;
    }

    public ParseContext(ParseContext parseContext, Object obj, Object obj2) {
        this.parent = parseContext;
        this.object = obj;
        this.fieldName = obj2;
    }
}
