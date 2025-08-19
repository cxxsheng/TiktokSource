package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20847916bK<T> implements InterfaceC20848216bN {
    public final List<Pair<T, InterfaceC20848216bN>> LIZ = new ArrayList();

    public abstract boolean LIZIZ(T t2, SharePackage sharePackage);

    public final void LIZJ(InterfaceC20848216bN parser, T t2) {
        Intrinsics.checkNotNullParameter(parser, "parser");
        ((ArrayList) this.LIZ).add(TuplesKt.to(t2, parser));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20848216bN
    public void LIZ(IMGameShareInviteContent content, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (LIZIZ(pair.getFirst(), sharePackage)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatch parser to ");
                sb.append(pair.getSecond());
                IMLog.LIZ(StringBuilderCache.release(sb));
                ((InterfaceC20848216bN) pair.getSecond()).LIZ(content, sharePackage);
            }
        }
    }
}
