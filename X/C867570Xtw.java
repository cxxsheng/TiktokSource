package X;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C867570Xtw implements InterfaceC869950Xxm {
    public Aweme a;
    public Integer b;
    public ItemMobParam c;

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.c;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.c = param;
    }

    public C867570Xtw(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void LIZ(Aweme aweme, ItemMobParam itemMobParam, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.a = aweme;
        this.b = Integer.valueOf(i);
        this.c = itemMobParam;
        C867670Xu6 c867670Xu6 = (C867670Xu6) this;
        c867670Xu6.LJJJIL().LJIL(AFLambdaS378S0000000_20.get$arr$(76));
        ItemMobParam itemMobParamLJJJIL = c867670Xu6.LJJJIL();
        String strLJ = c867670Xu6.LJ();
        Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
        itemMobParamLJJJIL.LJJIIZI = strLJ;
        c867670Xu6.LJJJIL().LJJLIIIIJ = "ad";
        SearchAdDataUtils.INSTANCE.appendAdSearchParams(aweme, c867670Xu6.LIZJ());
        C876050YIe.LIZLLL(aweme, c867670Xu6.LJJJIL(), i);
    }
}
