package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.03me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C986503me extends AbstractC1078480e3v {
    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void moveToIndex(C21629419e5 event) {
        Aweme aweme;
        String aid;
        String aid2;
        InterfaceC986203mb interfaceC986203mb;
        List<FamiliarFeed> items;
        String aid3;
        InterfaceC972203kL interfaceC972203kL;
        InterfaceC986403md interfaceC986403mdLJLLLL;
        String aid4;
        String aid5;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21 && Intrinsics.areEqual(event.LIZJ, "from_story_flow")) {
            Object obj = event.LIZIZ;
            View viewK50 = null;
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid, aid2) && (interfaceC986203mb = this.l) != null && (items = interfaceC986203mb.getItems()) != null) {
                Iterator<FamiliarFeed> it = items.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Aweme aweme3 = it.next().getAweme();
                        if (aweme3 != null) {
                            aid4 = aweme3.getAid();
                        } else {
                            aid4 = null;
                        }
                        if (aweme != null) {
                            aid5 = aweme.getAid();
                        } else {
                            aid5 = null;
                        }
                        if (Intrinsics.areEqual(aid4, aid5)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    numValueOf.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("story2_detail_pre: scrollToPlayer and aid = ");
                    if (aweme != null) {
                        aid3 = aweme.getAid();
                    } else {
                        aid3 = null;
                    }
                    sb.append(aid3);
                    C1677760teV.LIZ(StringBuilderCache.release(sb));
                    InterfaceC986203mb interfaceC986203mb2 = this.l;
                    if (interfaceC986203mb2 != null) {
                        InterfaceC987503mo interfaceC987503mo = this.k;
                        if (interfaceC987503mo != null) {
                            viewK50 = interfaceC987503mo.K50();
                        }
                        interfaceC986203mb2.eV(viewK50);
                    }
                    C1078470e3u c1078470e3u = this.g;
                    AbstractC1678190tfC abstractC1678190tfC = c1078470e3u.k;
                    if (abstractC1678190tfC != null && (interfaceC972203kL = c1078470e3u.i) != null && (interfaceC986403mdLJLLLL = interfaceC972203kL.LJLLLL()) != null) {
                        interfaceC986403mdLJLLLL.LIZIZ(abstractC1678190tfC);
                    }
                }
            }
        }
    }
}
