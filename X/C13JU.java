package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ugc.android.clientai.lang.message.Message;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13JU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JU {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final Message LIZIZ() {
        C20031613Jf c20031613Jf = Message.Companion;
        String text = this.LIZ;
        c20031613Jf.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        return new Message(Message.Role.USER, text);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prompt { text = ");
        sb.append(this.LIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C13JU(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(C13JU.class, obj.getClass())) {
            return Intrinsics.areEqual(this.LIZ, ((C13JU) obj).LIZ);
        }
        return false;
    }

    public static Message LIZ(C13JU c13ju) {
        boolean z;
        if (StringsKt__StringsKt.isBlank("")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C20031613Jf c20031613Jf = Message.Companion;
            String text = c13ju.LIZ;
            c20031613Jf.getClass();
            Intrinsics.checkNotNullParameter(text, "text");
            return new Message(Message.Role.SYSTEM, text);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n### format output \nPls output the result in the following JSON format:\n{\n");
        sb.append("");
        sb.append("\n}");
        String strTrimIndent = StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
        C20031613Jf c20031613Jf2 = Message.Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c13ju.LIZ);
        sb2.append('\n');
        sb2.append(strTrimIndent);
        String text2 = StringBuilderCache.release(sb2);
        c20031613Jf2.getClass();
        Intrinsics.checkNotNullParameter(text2, "text");
        return new Message(Message.Role.SYSTEM, text2);
    }
}
