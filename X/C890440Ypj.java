package X;

import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Ypj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890440Ypj extends C1183440gnD {
    public static final /* synthetic */ int o = 0;
    public int b;
    public ECSearchBizScene c;
    public String d;
    public ECSearchParam e;
    public C2052007u7 f;
    public String g;
    public final String h;
    public int i;
    public DynamicDocument j;
    public boolean k;
    public Function3<? super C890440Ypj, ? super SearchAggregateCommodity, ? super Integer, ItemMobParam> l;

    /* renamed from: m, reason: collision with root package name */
    public Function3<? super C890440Ypj, ? super SearchAggregateCommodity, ? super Integer, ECSearchMobParam> f2641m;
    public Function2<? super BaseAdapter<SearchAggregateCommodity>, ? super C892400Yst, Unit> n;

    public C890440Ypj() {
        super(0);
        this.b = 1;
        this.c = ECSearchBizScene.EC_SEARCH;
        this.d = "goods";
        this.h = "double";
        this.k = true;
    }
}
