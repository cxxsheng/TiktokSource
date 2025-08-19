package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716840ufX implements State {
    public final Message a;
    public final C1716730ufM b;
    public final boolean c;
    public final Boolean d;

    public C1716840ufX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716840ufX)) {
            return false;
        }
        C1716840ufX c1716840ufX = (C1716840ufX) obj;
        return Intrinsics.areEqual(this.a, c1716840ufX.a) && Intrinsics.areEqual(this.b, c1716840ufX.b) && this.c == c1716840ufX.c && Intrinsics.areEqual(this.d, c1716840ufX.d);
    }

    public final int hashCode() {
        Message message = this.a;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        C1716730ufM c1716730ufM = this.b;
        int iHashCode2 = (((iHashCode + (c1716730ufM == null ? 0 : c1716730ufM.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        Boolean bool = this.d;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditingMessageState(msg=");
        sb.append(this.a);
        sb.append(", textInfo=");
        sb.append(this.b);
        sb.append(", ignoreTextInfo=");
        sb.append(this.c);
        sb.append(", showKeyboard=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1716840ufX(int i) {
        this(null, null, false, null);
    }

    public C1716840ufX(Message message, C1716730ufM c1716730ufM, boolean z, Boolean bool) {
        this.a = message;
        this.b = c1716730ufM;
        this.c = z;
        this.d = bool;
    }

    public static C1716840ufX LIZ(C1716840ufX c1716840ufX, Message message, C1716730ufM c1716730ufM, boolean z, int i) {
        Boolean bool;
        if ((i & 1) != 0) {
            message = c1716840ufX.a;
        }
        if ((i & 2) != 0) {
            c1716730ufM = c1716840ufX.b;
        }
        if ((i & 4) != 0) {
            z = c1716840ufX.c;
        }
        if ((i & 8) != 0) {
            bool = c1716840ufX.d;
        } else {
            bool = null;
        }
        c1716840ufX.getClass();
        return new C1716840ufX(message, c1716730ufM, z, bool);
    }
}
