package X;

import Y.ASListenerS12S0100000_21;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0Yew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883750Yew {
    public final RecyclerView LIZ;
    public boolean LIZLLL;
    public final Set<ScrollStateObserver> LIZIZ = new LinkedHashSet();
    public int LIZJ = 0;
    public boolean LJ = true;

    public final void LIZJ() {
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (scrollStateObserver.a == 16) {
                scrollStateObserver.LJJIIJ(32);
                scrollStateObserver.LJIJ();
            }
        }
    }

    public final void LIZLLL() {
        if (!CollectionUtils.isEmpty(this.LIZIZ)) {
            Iterator<ScrollStateObserver> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJJIIJ(0);
            }
        }
        LIZ();
        LIZIZ();
    }

    public final void LIZ() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return;
        }
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            Rect location = scrollStateObserver.getLocation();
            int i = (location.top + location.bottom) / 2;
            if (Math.abs(i - this.LIZ.getBottom()) <= 10 || Math.abs(i - this.LIZ.getTop()) <= 10) {
                if (!scrollStateObserver.f) {
                    scrollStateObserver.f = true;
                    scrollStateObserver.LJ();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C883750Yew.LIZIZ():void");
    }

    public C883750Yew(RecyclerView recyclerView) {
        this.LIZ = recyclerView;
        recyclerView.addOnScrollListener(new ASListenerS12S0100000_21(this, 10));
    }
}
