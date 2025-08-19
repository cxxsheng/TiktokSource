package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager;
import com.ss.android.ugc.aweme.homepage.tab.ab.NotifyShowBubbleOnTabUncoverExp;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XTX extends BaseTabVisibilityManager {
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XTX(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager
    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJFF(reason, true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager
    public final void LJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJFF(reason, false);
    }

    public final void LJFF(String str, boolean z) {
        List<C0XTY> list;
        String strCurrentShowTab;
        if (!z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setTopTabCoverStatus(");
                sb.append(z);
                sb.append(") fail, reason = ");
                sb.append(str);
                sb.append(", bottom tab is not homepage_home");
                c1bqx.LJIIIIZZ("SideBarEntryVisibilityManager", StringBuilderCache.release(sb));
                return;
            }
        }
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEntryCoverStatus(");
        sb2.append(z);
        sb2.append("), reason = ");
        sb2.append(str);
        c1bqx2.LIZLLL("SideBarEntryVisibilityManager", StringBuilderCache.release(sb2));
        boolean z2 = this.LIZJ;
        this.LIZJ = z;
        if (z2 && !z && NotifyShowBubbleOnTabUncoverExp.LIZ() && (list = C8210032n.LIZIZ.LIZ().get(HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId())) != null) {
            for (C0XTY c0xty : list) {
                if (c0xty.LIZ() && !this.LIZJ) {
                    c0xty.LIZJ(new C853410XTc(true, true, false, 1.0f));
                    C1BQX c1bqx3 = C1BQX.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("notifyEntryVisibilityChanged: tabId = ");
                    sb3.append(HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
                    sb3.append(", canShowBadge = true, canShowBubble = true, tabVisiblePercent = 1f, isTabCovered = false");
                    c1bqx3.LIZLLL("SideBarEntryVisibilityManager", StringBuilderCache.release(sb3));
                }
            }
        }
    }
}
