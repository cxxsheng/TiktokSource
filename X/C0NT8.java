package X;

import androidx.lifecycle.LiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NT8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NT8 extends BaseViewModel {
    public ECWindowSearchParam a;
    public final WindowV2RequestParam b;
    public final QLiveData<WindowLoadStatus> c;
    public final C612650Ntk<List<C0NT3>> d;
    public final C612650Ntk<List<C0NRE>> e;
    public final C612650Ntk<Action<Unit>> f;
    public final C612650Ntk<Action<Boolean>> g;
    public final C612650Ntk<String> h;
    public boolean i;
    public final String j;
    public final HashSet<String> k;
    public Function1<? super Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1847m;
    public boolean n;
    public final C612570Ntc o;
    public C0NTB p;
    public LiveData<PagedList<C04FM>> q;
    public final C612650Ntk<Action<Unit>> r;
    public final C612650Ntk<WindowLayoutTypes> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1848t;
    public boolean u;

    public final ECWindowSearchParam Yk1() {
        ECWindowSearchParam eCWindowSearchParam = this.a;
        if (eCWindowSearchParam != null) {
            return eCWindowSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchParam");
        return null;
    }

    public final void refresh() {
        this.b.setGoodsType(2L);
        C0NTB c0ntb = null;
        this.r.setValue(new Action<>(null));
        C0NTB c0ntb2 = this.p;
        if (c0ntb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceFactory");
        } else {
            c0ntb = c0ntb2;
        }
        C0NT9 value = c0ntb.LJII.getValue();
        if (value != null) {
            value.LJFF();
        }
        this.k.clear();
        this.b.setHasMore(true);
    }

    public C0NT8() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = new WindowV2RequestParam();
        this.c = new QLiveData<>();
        this.d = new C612650Ntk<>(7, false);
        this.e = new C612650Ntk<>(7, false);
        this.f = new C612650Ntk<>(7, false);
        this.g = new C612650Ntk<>(7, false);
        this.h = new C612650Ntk<>(7, false);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.j = string;
        this.k = new HashSet<>();
        new C612650Ntk(7, false);
        this.o = new C612570Ntc();
        new C612650Ntk(7, false);
        new C612650Ntk(7, false);
        this.r = new C612650Ntk<>(7, false);
        new LinkedHashMap();
        C612650Ntk<WindowLayoutTypes> c612650Ntk = new C612650Ntk<>(7, false);
        c612650Ntk.setValue(WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE);
        this.s = c612650Ntk;
    }

    public final void Zk1(ECWindowSearchParam searchParam) {
        String str;
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.a = searchParam;
        WindowV2RequestParam windowV2RequestParam = this.b;
        windowV2RequestParam.setStore(false);
        String secAuthorId = searchParam.getSecAuthorId();
        String str2 = "";
        if (secAuthorId == null) {
            secAuthorId = "";
        }
        windowV2RequestParam.setSecAuthorId(secAuthorId);
        windowV2RequestParam.setTmpId(searchParam.getProductBasicRequestParam().getTmpId());
        windowV2RequestParam.setToken(searchParam.getProductBasicRequestParam().getToken());
        windowV2RequestParam.setMaterialId(searchParam.getProductBasicRequestParam().getMaterialId());
        windowV2RequestParam.setCustom(searchParam.getProductBasicRequestParam().isCustom());
        windowV2RequestParam.setEntrances(searchParam.getProductBasicRequestParam().getEntrances());
        windowV2RequestParam.setCustomIds(searchParam.getProductBasicRequestParam().getCustomIds());
        windowV2RequestParam.setCustomIdType(searchParam.getProductBasicRequestParam().getCustomIdType());
        windowV2RequestParam.setCursor(Long.valueOf(searchParam.getProductBasicRequestParam().getCursor()));
        windowV2RequestParam.setKeyWord(searchParam.getSearchKeyword());
        windowV2RequestParam.setHistory(searchParam.isHistory());
        windowV2RequestParam.setPassThroughParams(searchParam.getPassThroughParams());
        String authorId = searchParam.getAuthorId();
        if (authorId != null) {
            str2 = authorId;
        }
        windowV2RequestParam.setAuthorID(str2);
        windowV2RequestParam.setEntranceInfo(searchParam.getEntranceInfo());
        Integer followStatus = searchParam.getFollowStatus();
        if (followStatus != null && followStatus.intValue() == -1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        windowV2RequestParam.setFollowStatus(str);
        windowV2RequestParam.setFromSug(searchParam.isFromSug());
        windowV2RequestParam.setGroupId(searchParam.getGroupId());
        windowV2RequestParam.setSearchSource(searchParam.getSearchSource());
        this.p = new C0NTB(this.b, this.d, this.e, this.c, this.h, this, new ALambdaS898S0100000_14(this, 495));
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZIZ(this.b.getSize());
        c0ntu.LIZJ = this.b.getSize();
        c0ntu.LIZIZ = this.b.getSize();
        c0ntu.LIZLLL = false;
        C1AJW c1ajwLIZ = c0ntu.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
        C0NTB c0ntb = this.p;
        if (c0ntb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceFactory");
            c0ntb = null;
        }
        LiveData<PagedList<C04FM>> liveDataLIZ = new LivePagedListBuilder(c0ntb, c1ajwLIZ).LIZ();
        Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "build(...)");
        this.q = liveDataLIZ;
        this.b.setGoodsType(2L);
    }
}
