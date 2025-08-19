package X;

import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchMoreClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchMoreShowMobEvent;
import java.util.concurrent.Callable;

/* renamed from: X.0YC2, reason: invalid class name */
/* loaded from: classes15.dex */
public final /* synthetic */ class C0YC2 implements Callable {
    public final /* synthetic */ C882630Yd8 a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0YC2(C882630Yd8 c882630Yd8, boolean z) {
        this.a = c882630Yd8;
        this.b = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        String str2;
        String str3;
        BaseSearchMobEvent searchMoreClickMobEvent;
        C882630Yd8 c882630Yd8 = this.a;
        boolean z = this.b;
        c882630Yd8.getClass();
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        String strLIZIZ = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
            str3 = "";
        } else {
            str3 = iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ;
            String str4 = iSearchCommonMobParamProviderLIZ.LIZ().LIZ;
            if (C1168140gOX.LJIIIZ(c882630Yd8.I.getSearchEnterParam())) {
                C0ZA5.LIZ.getClass();
                strLIZIZ = C0ZA5.LIZIZ(((TabFeedModel) C0ZA5.LIZ(true).get(iSearchCommonMobParamProviderLIZ.LJJIJIIJIL())).getTabType());
            } else {
                if (C1168140gOX.LJIIL(c882630Yd8.I.getSearchEnterParam())) {
                    strLIZIZ = "others_homepage_work";
                    str2 = "others_homepage";
                } else if (!C1168140gOX.LJIIZILJ(c882630Yd8.I.getSearchEnterParam())) {
                    str2 = "";
                } else {
                    strLIZIZ = "personal_homepage_history";
                }
                str = strLIZIZ;
                strLIZIZ = str4;
            }
            str2 = "personal_homepage";
            str = strLIZIZ;
            strLIZIZ = str4;
        }
        if (z) {
            searchMoreClickMobEvent = new SearchMoreShowMobEvent();
        } else {
            searchMoreClickMobEvent = new SearchMoreClickMobEvent();
        }
        searchMoreClickMobEvent.LJJLIIIJL(C1972707hK.LIZ.LJFF(strLIZIZ));
        searchMoreClickMobEvent.LJJLIIIJ(strLIZIZ);
        searchMoreClickMobEvent.LJJLL(strLIZIZ);
        searchMoreClickMobEvent.LJJZ(str3);
        searchMoreClickMobEvent.LJJIJIIJI(str2);
        searchMoreClickMobEvent.LJJZZI(str);
        searchMoreClickMobEvent.post();
        return null;
    }
}
