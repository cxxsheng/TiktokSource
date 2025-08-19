package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService;
import com.ss.android.ugc.aweme.pad_impl.homepage.PadBusinessHomePageService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FFC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFC implements IPadBusinessHomePageService {
    public static final C1FFC LIZIZ = new C1FFC();
    public final /* synthetic */ IPadBusinessHomePageService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final RecyclerView.ItemDecoration LIZ(int i, int i2, int i3) {
        return this.LIZ.LIZ(i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final DuxTextView.TextSpec LIZIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        return this.LIZ.LIZIZ(windowSize);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final void LIZJ(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.LIZ.LIZJ(pageKey);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final HashMap<String, Integer> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final Fragment LJ(String id, String str, String str2, C1FFA c1ffa) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZ.LJ(id, str, str2, c1ffa);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final C1758760vl9 LJFF(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        return this.LIZ.LJFF(windowSizeClass);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final void LJI(String tabID, String previousPage) {
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ.LJI(tabID, previousPage);
    }

    public C1FFC() {
        IPadBusinessHomePageService iPadBusinessHomePageServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessHomePageService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessHomePageServiceLJII = (IPadBusinessHomePageService) serviceFromMap;
        } else {
            iPadBusinessHomePageServiceLJII = PadBusinessHomePageService.LJII();
        }
        this.LIZ = iPadBusinessHomePageServiceLJII;
    }
}
