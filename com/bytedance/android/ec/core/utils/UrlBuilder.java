package com.bytedance.android.ec.core.utils;

import X.C02GJ;
import X.C19884512kK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public class UrlBuilder {
    public final List<C19884512kK> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public String toString() {
        return build();
    }

    public UrlBuilder() {
        this.LIZ = new ArrayList();
        this.LIZJ = "UTF-8";
        this.LIZIZ = null;
    }

    public String build() {
        if (((ArrayList) this.LIZ).isEmpty()) {
            return this.LIZIZ;
        }
        String strLIZIZ = C02GJ.LIZIZ(this.LIZ, this.LIZJ);
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            int iIndexOf = this.LIZIZ.indexOf(63);
            if (iIndexOf >= 0) {
                if (this.LIZIZ.indexOf(61, iIndexOf) > 0) {
                    int i = iIndexOf + 1;
                    String strSubstring = this.LIZIZ.substring(0, i);
                    String strSubstring2 = this.LIZIZ.substring(i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append(strLIZIZ);
                    sb.append("&");
                    sb.append(strSubstring2);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append("&");
                sb2.append(strLIZIZ);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZIZ);
            sb3.append("?");
            sb3.append(strLIZIZ);
            return StringBuilderCache.release(sb3);
        }
        return strLIZIZ;
    }

    public UrlBuilder(String str) {
        this.LIZ = new ArrayList();
        this.LIZJ = "UTF-8";
        this.LIZIZ = str;
    }

    public UrlBuilder addParam(String str, String str2) {
        ((ArrayList) this.LIZ).add(new C19884512kK(str, str2));
        return this;
    }

    public UrlBuilder addParam(String str, int i) {
        ((ArrayList) this.LIZ).add(new C19884512kK(str, String.valueOf(i)));
        return this;
    }
}
