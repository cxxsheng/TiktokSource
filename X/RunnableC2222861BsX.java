package X;

import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2222861BsX implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final Chapter b;
    public final List<C1096570eX6> c;
    public final C1919130zvo d;
    public final InterfaceC2222981Bsj e;
    public final long f;

    public RunnableC2222861BsX() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, Long.valueOf(this.f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RunnableC2222861BsX) {
            return CheckNpe.checkEqual(((RunnableC2222861BsX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComposerTask:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public RunnableC2222861BsX(String bookId, Chapter chapter, List attachments, C1919130zvo options, InterfaceC2222981Bsj listener) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = bookId;
        this.b = chapter;
        this.c = attachments;
        this.d = options;
        this.e = listener;
        this.f = jCurrentTimeMillis;
    }
}
