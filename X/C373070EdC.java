package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.JsonStringImpl$load$2;
import io.github.alexzhirkevich.compottie.LottieComposition;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0EdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373070EdC {
    public static final /* synthetic */ C373070EdC LIZ = new C373070EdC();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0EVF] */
    public static C0EVF LIZ(final String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return new InterfaceC373060EdB(jsonString) { // from class: X.0EVF
            public final String LIZIZ;

            public final int hashCode() {
                return this.LIZIZ.hashCode();
            }

            @Override // X.InterfaceC373060EdB
            public final String getKey() {
                String str = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("string_");
                sb.append(str.hashCode());
                return StringBuilderCache.release(sb);
            }

            public final String toString() {
                String str = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JsonString(jsonString='");
                sb.append(str);
                sb.append("')");
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZIZ = jsonString;
            }

            @Override // X.InterfaceC373060EdB
            public final Object LIZ(Continuation<? super LottieComposition> continuation) {
                String str = this.LIZIZ;
                Intrinsics.checkNotNullParameter(C0EVA.LIZ, "<this>");
                return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new JsonStringImpl$load$2(str, null), continuation);
            }

            public final boolean equals(Object obj) {
                String str = this.LIZIZ;
                if (!(obj instanceof C0EVF) || !Intrinsics.areEqual(str, ((C0EVF) obj).LIZIZ)) {
                    return false;
                }
                return true;
            }
        };
    }
}
