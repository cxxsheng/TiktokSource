package com.amap.api.col.s;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class u extends b<String, Integer> {
    public Context k;
    public String l;

    public static Integer j() {
        return 0;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(bk.f(this.k));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.l);
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.d());
        sb.append("/nearby/data/delete");
        return StringBuilderCache.release(sb);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return j();
    }

    public u(Context context, String str) {
        super(context, str);
        this.k = context;
        this.l = str;
    }
}
