package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719260ujR implements InterfaceC1752980vbp {
    public final String LIZ;
    public final Function1<Conversation, Boolean> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1719260ujR) {
            return CheckNpe.checkEqual(((C1719260ujR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatStickTopBarServiceConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1719260ujR(String chatType, Function1<? super Conversation, Boolean> chatAvailableFilter) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(chatAvailableFilter, "chatAvailableFilter");
        this.LIZ = chatType;
        this.LIZIZ = chatAvailableFilter;
    }
}
