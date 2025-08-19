package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YI8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YI8 {
    public static ItemMobParam LIZ(ItemMobParam itemMobParam) {
        if (itemMobParam == null) {
            return new ItemMobParam();
        }
        ItemMobParam itemMobParam2 = new ItemMobParam();
        itemMobParam2.LJIIIZ(itemMobParam.LJII);
        itemMobParam2.LIZ = itemMobParam.LIZ;
        itemMobParam2.LJIIZILJ(itemMobParam.LJIIL);
        itemMobParam2.LJIIJ(itemMobParam.LJIILJJIL);
        itemMobParam2.LJIILL(itemMobParam.LJIILLIIL);
        itemMobParam2.LJIILJJIL(itemMobParam.LJIILL);
        itemMobParam2.LJIIZILJ = itemMobParam.LJIIZILJ;
        itemMobParam2.LJIJ(itemMobParam.LJFF);
        List<String> keywordList = itemMobParam.LJI;
        Intrinsics.checkNotNullParameter(keywordList, "keywordList");
        itemMobParam2.LJI = keywordList;
        itemMobParam2.LIZIZ = itemMobParam.LIZIZ;
        itemMobParam2.LJJ(itemMobParam.LIZLLL);
        itemMobParam2.LJIJI(itemMobParam.LJ);
        itemMobParam2.LJJIJLIJ = itemMobParam.LJJIJLIJ;
        itemMobParam2.LJJIL = itemMobParam.LJJIL;
        itemMobParam2.LJJJ = itemMobParam.LJJJ;
        itemMobParam2.LJJIZ = itemMobParam.LJJIZ;
        itemMobParam2.LJIJJ(itemMobParam.LJIILIIL);
        String enterMethod = itemMobParam.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        itemMobParam2.LJIIIIZZ = enterMethod;
        itemMobParam2.LJIJJLI(itemMobParam.LJIL);
        String listResultType = itemMobParam.LJJ;
        Intrinsics.checkNotNullParameter(listResultType, "listResultType");
        itemMobParam2.LJJ = listResultType;
        itemMobParam2.LJIIJJI(itemMobParam.LJJIFFI);
        Function1<? super Aweme, String> provider = itemMobParam.LJJII;
        Intrinsics.checkNotNullParameter(provider, "provider");
        itemMobParam2.LJJII = provider;
        Function1<? super Aweme, String> provider2 = itemMobParam.LJJIII;
        Intrinsics.checkNotNullParameter(provider2, "provider");
        itemMobParam2.LJJIII = provider2;
        String searchMethod = itemMobParam.LJJI;
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        itemMobParam2.LJJI = searchMethod;
        itemMobParam2.LJJIJ = itemMobParam.LJJIJ;
        itemMobParam2.LJIJ = itemMobParam.LJIJ;
        String str = itemMobParam.LJIJI;
        if (str != null) {
            itemMobParam2.LJIJI = str;
        }
        String str2 = itemMobParam.LJIJJ;
        if (str2 != null) {
            itemMobParam2.LJIJJ = str2;
        }
        itemMobParam2.LJJIJIIJI = itemMobParam.LJJIJIIJI;
        itemMobParam2.LJJIJIIJIL = itemMobParam.LJJIJIIJIL;
        itemMobParam2.LJJIJIL = itemMobParam.LJJIJIL;
        itemMobParam2.LJJJI = itemMobParam.LJJJI;
        itemMobParam2.LJIILIIL(itemMobParam.LJJJIL);
        itemMobParam2.LJJJJ = itemMobParam.LJJJJ;
        ChannelLogData channelLogData = itemMobParam.LJJJJI;
        Intrinsics.checkNotNullParameter(channelLogData, "channelLogData");
        itemMobParam2.LJJJJI = channelLogData;
        itemMobParam2.LJJJJJL = itemMobParam.LJJJJJL;
        itemMobParam2.LJJJLL = itemMobParam.LJJJLL;
        itemMobParam2.LJJJZ = itemMobParam.LJJJZ;
        itemMobParam2.LJJL = itemMobParam.LJJL;
        itemMobParam2.LJJLIIIJ = itemMobParam.LJJLIIIJ;
        itemMobParam2.LJJLIIIJLLLLLLLZ = itemMobParam.LJJLIIIJLLLLLLLZ;
        itemMobParam2.LJJLIIIJL = itemMobParam.LJJLIIIJL;
        itemMobParam2.LJJLIIIJJIZ = itemMobParam.LJJLIIIJJIZ;
        itemMobParam2.LJJLIIJ = itemMobParam.LJJLIIJ;
        itemMobParam2.LJJLIL = itemMobParam.LJJLIL;
        itemMobParam2.LJJLIIIJJI = itemMobParam.LJJLIIIJJI;
        itemMobParam2.LJJZZI = itemMobParam.LJJZZI;
        itemMobParam2.LJJZ = itemMobParam.LJJZ;
        itemMobParam2.LJJZZIII = itemMobParam.LJJZZIII;
        String tabType = itemMobParam.LJIIJ;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        itemMobParam2.LJIIJ = tabType;
        String tabName = itemMobParam.LJIIJJI;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        itemMobParam2.LJIIJJI = tabName;
        Map<String, String> map = itemMobParam.LJJIIJZLJL;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        itemMobParam2.LJJIIJZLJL = map;
        itemMobParam2.LJJI(itemMobParam.LJJIIZI);
        itemMobParam2.LJJLIIIIJ = itemMobParam.LJJLIIIIJ;
        itemMobParam2.LJL = itemMobParam.LJL;
        return itemMobParam2;
    }
}
