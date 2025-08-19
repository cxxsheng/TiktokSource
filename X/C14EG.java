package X;

import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EG implements C14EH {
    @Override // X.C14EH
    public final void LIZ(C1027790ckA data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) FeedTabGuideManager.LJ).iterator();
        while (it.hasNext()) {
            ((C14EH) it.next()).LIZ(data);
        }
    }

    @Override // X.C14EH
    public final void LIZIZ(C1027790ckA data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) FeedTabGuideManager.LJ).iterator();
        while (it.hasNext()) {
            ((C14EH) it.next()).LIZIZ(data);
        }
    }
}
