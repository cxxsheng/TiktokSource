package com.bytedance.android.live.room.api.messagewindow.monitor;

import X.C07YT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardAlogParamsBuilder {
    public Throwable LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(29));

    public final C07YT LIZIZ() {
        String string = ((StringBuilder) this.LIZIZ.getValue()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C07YT(string, this.LIZ);
    }

    public final void LIZJ(String str) {
        StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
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
        sb2.append("the ");
        sb2.append(key);
        sb2.append(" is ");
        sb2.append(value);
        sb2.append('.');
        sb.append(StringBuilderCache.release(sb2));
    }
}
