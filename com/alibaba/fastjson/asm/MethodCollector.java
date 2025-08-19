package com.alibaba.fastjson.asm;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class MethodCollector {
    public boolean debugInfoPresent;
    public final int ignoreCount;
    public final int paramCount;
    public final StringBuilder result = new StringBuilder();
    public int currentParameter = 0;

    public String getResult() {
        if (this.result.length() != 0) {
            return this.result.substring(1);
        }
        return "";
    }

    public MethodCollector(int i, int i2) {
        this.ignoreCount = i;
        this.paramCount = i2;
        this.debugInfoPresent = i2 == 0;
    }

    public void visitLocalVariable(String str, int i) {
        int i2 = this.ignoreCount;
        if (i >= i2 && i < i2 + this.paramCount) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("arg");
            sb.append(this.currentParameter);
            if (!str.equals(StringBuilderCache.release(sb))) {
                this.debugInfoPresent = true;
            }
            this.result.append(',');
            this.result.append(str);
            this.currentParameter++;
        }
    }
}
