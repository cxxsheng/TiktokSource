package X;

import androidx.lifecycle.LiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598380NSf extends BaseViewModel {
    public ECShopSearchParam a;
    public final StoreV2RequestParam b;
    public final QLiveData<LoadStatus> c;
    public final C602430NdG<List<C598460NSn>> d;
    public final C602430NdG<List<C0NR5>> e;
    public final C602430NdG<Action<Unit>> f;
    public final C602430NdG<Action<Boolean>> g;
    public final C602430NdG<String> h;
    public boolean i;
    public final String j;
    public final HashSet<String> k;
    public Function1<? super Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1844m;
    public boolean n;
    public final C605700NiX o;
    public C598410NSi p;
    public LiveData<PagedList<AbstractC10715040w>> q;
    public final C602430NdG<Action<Unit>> r;
    public final C602430NdG<LayoutTypes> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1845t;
    public boolean u;

    public final ECShopSearchParam Zk1() {
        ECShopSearchParam eCShopSearchParam = this.a;
        if (eCShopSearchParam != null) {
            return eCShopSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchParam");
        return null;
    }

    public final void refresh() {
        this.b.setGoodsType(2L);
        C598410NSi c598410NSi = null;
        this.r.setValue(new Action<>(null));
        C598410NSi c598410NSi2 = this.p;
        if (c598410NSi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceFactory");
        } else {
            c598410NSi = c598410NSi2;
        }
        C598360NSd value = c598410NSi.LJII.getValue();
        if (value != null) {
            value.LJFF();
        }
        this.k.clear();
        this.b.setHasMore(true);
    }

    public C598380NSf() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = new StoreV2RequestParam();
        this.c = new QLiveData<>();
        this.d = new C602430NdG<>(7, false);
        this.e = new C602430NdG<>(7, false);
        this.f = new C602430NdG<>(7, false);
        this.g = new C602430NdG<>(7, false);
        this.h = new C602430NdG<>(7, false);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.j = string;
        this.k = new HashSet<>();
        new C602430NdG(7, false);
        this.o = new C605700NiX();
        this.r = new C602430NdG<>(7, false);
        C602430NdG<LayoutTypes> c602430NdG = new C602430NdG<>(7, false);
        c602430NdG.setValue(LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE);
        this.s = c602430NdG;
    }

    public final Map<String, Object> Yk1() {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("shop_id", Zk1().getShopId());
        pairArr[1] = TuplesKt.to("category", "umeng");
        pairArr[2] = TuplesKt.to("room_id", Zk1().getRoomId());
        pairArr[3] = TuplesKt.to("anchor_id", Zk1().getAnchorId());
        String searchId = this.b.getSearchId();
        if (searchId == null) {
            searchId = "";
        }
        pairArr[4] = TuplesKt.to("search_id", searchId);
        pairArr[5] = TuplesKt.to("search_keyword", Zk1().getSearchKeyword());
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void al1(ECShopSearchParam searchParam) {
        String str;
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.a = searchParam;
        StoreV2RequestParam storeV2RequestParam = this.b;
        storeV2RequestParam.setStore(true);
        storeV2RequestParam.setSecShopId(searchParam.getSecShopId());
        storeV2RequestParam.setTmpId(searchParam.getProductBasicRequestParam().getTmpId());
        storeV2RequestParam.setToken(searchParam.getProductBasicRequestParam().getToken());
        storeV2RequestParam.setMaterialId(searchParam.getProductBasicRequestParam().getMaterialId());
        storeV2RequestParam.setCustom(searchParam.getProductBasicRequestParam().isCustom());
        storeV2RequestParam.setEntrances(searchParam.getProductBasicRequestParam().getEntrances());
        storeV2RequestParam.setCustomIds(searchParam.getProductBasicRequestParam().getCustomIds());
        storeV2RequestParam.setCustomIdType(searchParam.getProductBasicRequestParam().getCustomIdType());
        storeV2RequestParam.setCursor(Long.valueOf(searchParam.getProductBasicRequestParam().getCursor()));
        storeV2RequestParam.setKeyWord(searchParam.getSearchKeyword());
        storeV2RequestParam.setHistory(searchParam.isHistory());
        storeV2RequestParam.setPassThroughParams(searchParam.getPassThroughParams());
        storeV2RequestParam.setAuthorID(searchParam.getAuthorId());
        storeV2RequestParam.setEntranceInfo(searchParam.getEntranceInfo());
        Integer followStatus = searchParam.getFollowStatus();
        if (followStatus != null && followStatus.intValue() == -1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        storeV2RequestParam.setFollowStatus(str);
        storeV2RequestParam.setFromSug(searchParam.isFromSug());
        storeV2RequestParam.setGroupId(searchParam.getGroupId());
        storeV2RequestParam.setSearchSource(searchParam.getSearchSource());
        this.p = new C598410NSi(this.b, this.d, this.e, this.c, this.h, this, new ALambdaS898S0100000_14(this, 343));
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZIZ(this.b.getSize());
        c0ntu.LIZJ = this.b.getSize();
        c0ntu.LIZIZ = this.b.getSize();
        c0ntu.LIZLLL = false;
        C1AJW c1ajwLIZ = c0ntu.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
        C598410NSi c598410NSi = this.p;
        if (c598410NSi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceFactory");
            c598410NSi = null;
        }
        LiveData<PagedList<AbstractC10715040w>> liveDataLIZ = new LivePagedListBuilder(c598410NSi, c1ajwLIZ).LIZ();
        Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "build(...)");
        this.q = liveDataLIZ;
        this.b.setGoodsType(2L);
    }
}
