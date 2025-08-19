package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils;

import X.C07DX;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MorePanelBubbleAlog {
    public static final /* synthetic */ int LIZ = 0;

    public static final class SimpleAlogArgsBuilder {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(206));

        public final C07DX LIZIZ() {
            String string = ((StringBuilder) this.LIZ.getValue()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new C07DX(string);
        }

        public final void LIZJ(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = (StringBuilder) this.LIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(msg);
            sb2.append('.');
            sb.append(StringBuilderCache.release(sb2));
        }

        public final void LIZLLL(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            StringBuilder sb = (StringBuilder) this.LIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tag:");
            sb2.append(tag);
            sb2.append('\t');
            sb.append(StringBuilderCache.release(sb2));
        }

        public final void LIZ(Object value, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            StringBuilder sb = (StringBuilder) this.LIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the ");
            sb2.append(key);
            sb2.append(" is ");
            sb2.append(value);
            sb2.append('.');
            sb.append(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LIZ(C07DX args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Throwable th = args.LIZIZ;
        if (th != null) {
            ALogger.e("MorePanelBubbleAlog", args.LIZ, th);
        } else {
            ALogger.i("MorePanelBubbleAlog", args.LIZ);
        }
    }
}
