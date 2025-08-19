package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.Severity;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Usa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790290Usa {
    public static final /* synthetic */ C790290Usa LIZ = new C790290Usa();
    public static InterfaceC790310Usc LIZIZ = new InterfaceC790310Usc() { // from class: X.0UsY
        @Override // X.InterfaceC790310Usc
        public final boolean LIZIZ(Severity severity, String tag) {
            Intrinsics.checkNotNullParameter(severity, "severity");
            Intrinsics.checkNotNullParameter(tag, "tag");
            return true;
        }

        @Override // X.InterfaceC790310Usc
        public final void LIZ(Severity severity, String tag, String message) {
            String str;
            Intrinsics.checkNotNullParameter(severity, "severity");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            int i = C0UM1.LIZ[severity.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "E";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "I";
                }
            } else {
                str = "D";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(str);
            sb.append("] | ");
            sb.append(StringsKt__StringsKt.padEnd$default(tag, 24, (char) 0, 2, (Object) null));
            sb.append(" | ");
            sb.append(message);
            System.out.println((Object) StringBuilderCache.release(sb));
        }
    };
}
