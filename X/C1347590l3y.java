package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347590l3y implements InterfaceC1347720l4B {
    public final InterfaceC1077600e2V<AsyncQuery, InterfaceC1347720l4B> LIZ;

    public C1347590l3y(InterfaceC1077600e2V<AsyncQuery, InterfaceC1347720l4B> depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
    }

    @Override // X.InterfaceC1347720l4B
    public final Integer LJJIJL(Aweme aweme) {
        Iterator<T> it = this.LIZ.LJIJJLI().iterator();
        while (it.hasNext()) {
            Integer numLJJIJL = ((InterfaceC1347720l4B) it.next()).LJJIJL(aweme);
            if (numLJJIJL != null) {
                return numLJJIJL;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1347720l4B
    public final boolean LJIIZILJ(Aweme aweme) {
        List<InterfaceC1347720l4B> listLJIJJLI = this.LIZ.LJIJJLI();
        if (!(listLJIJJLI instanceof Collection) || !listLJIJJLI.isEmpty()) {
            Iterator<T> it = listLJIJJLI.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1347720l4B) it.next()).LJIIZILJ(aweme)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1347720l4B
    public final boolean interceptClick(View view) {
        for (InterfaceC1347720l4B interfaceC1347720l4B : this.LIZ.LJIJJLI()) {
            if (interfaceC1347720l4B.interceptClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptClick by: ");
                sb.append(interfaceC1347720l4B);
                ALog.i("FeedMusicCoverDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1347720l4B
    public final boolean interceptLongClick(View view) {
        for (InterfaceC1347720l4B interfaceC1347720l4B : this.LIZ.LJIJJLI()) {
            if (interfaceC1347720l4B.interceptLongClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptLongClick by: ");
                sb.append(interfaceC1347720l4B);
                ALog.i("FeedMusicCoverDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }
}
