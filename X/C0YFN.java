package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0YFN, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YFN {
    void LIZ(Aweme aweme, List<SearchCommodityAwemeExtra> list, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> function2, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> function3);

    View getContainer();
}
