package com.bytedance.android.livesdk.castscreen.utils;

import X.C1759400vmB;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LivePadPcTrace {
    public static final LivePadPcTrace LIZ = new LivePadPcTrace();

    public static final class AlogParamsBuilder {
        public Throwable LIZ;
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(34));

        public final void LIZJ() {
            LivePadPcTrace livePadPcTrace = LivePadPcTrace.LIZ;
            String string = ((StringBuilder) this.LIZIZ.getValue()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1759400vmB c1759400vmB = new C1759400vmB(string, this.LIZ);
            livePadPcTrace.getClass();
            Throwable th = c1759400vmB.LIZIZ;
            if (th != null) {
                ALogger.e("LivePadPcTrace", c1759400vmB.LIZ, th);
            } else {
                ALogger.i("LivePadPcTrace", c1759400vmB.LIZ);
            }
        }

        public final void LIZIZ(String msg) {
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
            sb2.append("the ");
            sb2.append(key);
            sb2.append(" is ");
            sb2.append(value);
            sb2.append('.');
            sb.append(StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(Function1 function1) {
        AlogParamsBuilder alogParamsBuilder = new AlogParamsBuilder();
        function1.invoke(alogParamsBuilder);
        String string = ((StringBuilder) alogParamsBuilder.LIZIZ.getValue()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1759400vmB c1759400vmB = new C1759400vmB(string, alogParamsBuilder.LIZ);
        LIZ.getClass();
        Throwable th = c1759400vmB.LIZIZ;
        if (th != null) {
            ALogger.e("LivePadPcTrace", c1759400vmB.LIZ, th);
        } else {
            ALogger.i("LivePadPcTrace", c1759400vmB.LIZ);
        }
    }

    @JvmStatic
    public static final String LIZIZ(Collection collection) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (collection != null) {
            for (Object obj : collection) {
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(" ");
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
