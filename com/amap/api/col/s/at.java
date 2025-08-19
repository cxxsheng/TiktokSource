package com.amap.api.col.s;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public abstract class at<T, V> extends b<T, V> {
    public final T c_() {
        return ((a) this).b;
    }

    @Override // com.amap.api.col.s.df
    public String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/weather/weatherInfo?");
        return StringBuilderCache.release(sb);
    }

    public at(Context context, T t2) {
        super(context, t2);
    }
}
