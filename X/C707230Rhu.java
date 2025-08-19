package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707230Rhu<T> {
    public final List<InterfaceC707270Rhy<T>> LIZ;
    public final int LIZIZ;
    public int LIZJ;

    public final C707430RiE<T> LIZ(SlideDataProcessSession<T> session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (this.LIZIZ < this.LIZ.size()) {
            int i = this.LIZJ + 1;
            this.LIZJ = i;
            if (i <= 1) {
                C707430RiE<T> c707430RiELIZ = this.LIZ.get(this.LIZIZ).LIZ(session, new C707230Rhu(this.LIZ, this.LIZIZ + 1));
                this.LIZ.size();
                return c707430RiELIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handler:");
            sb.append(this.LIZ.get(this.LIZIZ - 1));
            sb.append(" must called handle() exactly once");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Find null Handler for index ");
        sb2.append(this.LIZIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C707230Rhu(List<? extends InterfaceC707270Rhy<T>> handlerList, int i) {
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        this.LIZ = handlerList;
        this.LIZIZ = i;
    }
}
