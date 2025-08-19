package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager;
import com.ss.android.ugc.aweme.homepage.tab.ab.NotifyShowBubbleOnTabUncoverExp;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XTZ extends BaseTabVisibilityManager {
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XTZ(FragmentActivity activity) {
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
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBottomTabCoverStatus(");
        sb.append(z);
        sb.append("), reason = ");
        sb.append(str);
        c2207811BMi.LIZLLL("BottomTabVisibilityManager", StringBuilderCache.release(sb));
        boolean z2 = this.LIZJ;
        this.LIZJ = z;
        if (z2 && !z && NotifyShowBubbleOnTabUncoverExp.LIZ()) {
            Map<String, List<C0XTY>> mapLIZ = C8210032n.LIZIZ.LIZ();
            for (String str2 : mapLIZ.keySet()) {
                if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(str2), "homepage_bottom") && (list = mapLIZ.get(str2)) != null) {
                    for (C0XTY c0xty : list) {
                        if (c0xty.LIZ() && !this.LIZJ) {
                            c0xty.LIZJ(new C853410XTc(true, true, false, 1.0f));
                            IHomepageDebugService homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
                            if (homepageDebugService != null) {
                                homepageDebugService.isTabVisibilityToastSwitch();
                            }
                            C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("notifyTabVisibilityChanged: tabId = ");
                            sb2.append(str2);
                            sb2.append(", canShowBadge = true, canShowBubble = true, tabVisiblePercent = 1f, isTabCovered = false");
                            c2207811BMi2.LIZLLL("BottomTabVisibilityManager", StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
        }
    }
}
