package X;

import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08T5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08T5 {
    public final Function1<AiEmoji, Unit> LIZ;
    public final Function1<AiEmoji, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08T5) {
            return CheckNpe.checkEqual(((C08T5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiEmojiCallback:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C08T5(Function1<? super AiEmoji, Unit> onEdit, Function1<? super AiEmoji, Unit> onSelect) {
        Intrinsics.checkNotNullParameter(onEdit, "onEdit");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        this.LIZ = onEdit;
        this.LIZIZ = onSelect;
    }
}
