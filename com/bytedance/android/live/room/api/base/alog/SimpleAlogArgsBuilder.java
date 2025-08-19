package com.bytedance.android.live.room.api.base.alog;

import X.C1903807Qz;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SimpleAlogArgsBuilder {
    public Throwable LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(39));

    public final C1903807Qz LIZIZ() {
        String string = ((StringBuilder) this.LIZIZ.getValue()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C1903807Qz(string, this.LIZ);
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append('.');
        sb.append(StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tag:");
        sb2.append(tag);
        sb2.append('\t');
        sb.append(StringBuilderCache.release(sb2));
    }

    public final void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(key);
        sb2.append('=');
        sb2.append(value);
        sb2.append("  ");
        sb.append(StringBuilderCache.release(sb2));
    }
}
