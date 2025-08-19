package X;

import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309791FMo implements C1FNA {
    public final List<C1FNG> LIZ = new ArrayList();
    public C20280314Gw LIZIZ;

    @Override // X.C1FNA
    public final void LIZIZ() {
        ((ArrayList) this.LIZ).clear();
    }

    @Override // X.C1FNA
    public final void LIZ() {
        FeedItemFragmentVM feedItemFragmentVM;
        C20280314Gw c20280314Gw = this.LIZIZ;
        if (c20280314Gw != null) {
            feedItemFragmentVM = c20280314Gw.LIZIZ;
        } else {
            feedItemFragmentVM = null;
        }
        if (C1354880lFj.LIZ(feedItemFragmentVM)) {
            Iterator<C1FNG> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    @Override // X.C1FNA
    public final void LIZJ(C1FNB action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((ArrayList) this.LIZ).add(action);
        action.LIZ = this.LIZIZ;
    }
}
