package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20453114tq implements Comparable<C20453114tq> {
    public final Message a;
    public final Object b;
    public final boolean c;
    public long d;
    public boolean e;
    public final long f;
    public final /* synthetic */ AbsMessageCardRequestHandler g;

    public C20453114tq() {
        throw null;
    }

    public final int hashCode() {
        return this.g.LJFF(this.a).hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C20453114tq c20453114tq) {
        C20453114tq other = c20453114tq;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo(other.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(C20453114tq.class, obj.getClass())) {
            return Intrinsics.areEqual(this.g.LJFF(this.a), this.g.LJFF(((C20453114tq) obj).a));
        }
        return false;
    }

    public C20453114tq(AbsMessageCardRequestHandler absMessageCardRequestHandler, Message message, Object obj, boolean z, long j, int i) {
        obj = (i & 2) != 0 ? null : obj;
        z = (i & 4) != 0 ? false : z;
        j = (i & 32) != 0 ? 0L : j;
        Intrinsics.checkNotNullParameter(message, "message");
        this.g = absMessageCardRequestHandler;
        this.a = message;
        this.b = obj;
        this.c = z;
        this.d = 0L;
        this.e = false;
        this.f = j;
    }
}
