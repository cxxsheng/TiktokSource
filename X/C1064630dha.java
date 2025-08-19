package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064630dha {
    public final C1061630dck LIZ;
    public final CommentActionParams LIZIZ;
    public final InterfaceC1050680dL5 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064630dha)) {
            return false;
        }
        C1064630dha c1064630dha = (C1064630dha) obj;
        return Intrinsics.areEqual(this.LIZ, c1064630dha.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1064630dha.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1064630dha.LIZJ);
    }

    public final int hashCode() {
        C1061630dck c1061630dck = this.LIZ;
        int iHashCode = (((c1061630dck == null ? 0 : c1061630dck.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC1050680dL5 interfaceC1050680dL5 = this.LIZJ;
        return iHashCode + (interfaceC1050680dL5 != null ? interfaceC1050680dL5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressItemRegisterParams(itemData=");
        sb.append(this.LIZ);
        sb.append(", actionParams=");
        sb.append(this.LIZIZ);
        sb.append(", listenerProvider=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1064630dha(C1061630dck c1061630dck, CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.LIZ = c1061630dck;
        this.LIZIZ = actionParams;
        this.LIZJ = interfaceC1050680dL5;
    }
}
