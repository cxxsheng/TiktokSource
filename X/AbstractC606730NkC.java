package X;

import com.bytedance.android.window.shop.home.tab.common.WindowTabRequestParamKey;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC606730NkC<T extends WindowTabRequestParamKey> implements InterfaceC607170Nku {
    public String a;
    public String b;
    public InterfaceC607170Nku c;
    public BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> d;
    public final Map<Integer, C607340NlB> e = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, new C607340NlB()));
    public final LinkedHashSet<InterfaceC607260Nl3> f = new LinkedHashSet<>();
    public boolean g;

    public abstract BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> LIZJ(T t2);

    public abstract void LJI(BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated, WindowLayoutType windowLayoutType);

    @Override // X.InterfaceC607300Nl7
    public final void LJLZ(int i, long j, Long l, String str) {
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLIL(int i, long j, Long l) {
    }

    public final void LIZIZ() {
        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource = this.d;
        if (baseShopWindowDataSource != null) {
            baseShopWindowDataSource.LIZJ.dispose();
        }
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onReset();
        }
    }

    public final void LJ() {
        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource = this.d;
        if (baseShopWindowDataSource == null) {
            return;
        }
        if (baseShopWindowDataSource.LIZLLL.LIZ) {
            if (!this.g) {
                baseShopWindowDataSource.LIZIZ(this);
                return;
            } else {
                baseShopWindowDataSource.LIZJ(this);
                return;
            }
        }
        InterfaceC607170Nku interfaceC607170Nku = this.c;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LJJIIZ(null);
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void LLFII() {
        this.g = true;
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onFinished();
        }
    }

    public final void LIZ(List<? extends InterfaceC607260Nl3> interceptorList) {
        Intrinsics.checkNotNullParameter(interceptorList, "interceptorList");
        this.f.addAll(interceptorList);
    }

    @Override // X.InterfaceC607170Nku
    public final void LJJIIZ(BaseShopWindowDataSource<?, ?> baseShopWindowDataSource) {
        if (baseShopWindowDataSource == null) {
            return;
        }
        Iterator<Map.Entry<Integer, C607340NlB>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().getClass();
        }
        InterfaceC607170Nku interfaceC607170Nku = this.c;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LJJIIZ(null);
        }
        Iterator<InterfaceC607260Nl3> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().onFinished();
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void onError(String str) {
        Iterator<Map.Entry<Integer, C607340NlB>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().getClass();
        }
        InterfaceC607170Nku interfaceC607170Nku = this.c;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.onError("");
        }
        Iterator<InterfaceC607260Nl3> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().onFinished();
        }
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLJILLL(WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        InterfaceC607170Nku interfaceC607170Nku = this.c;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLJILLL(dto, reqParam);
        }
    }

    public final void LIZLLL(T type, Function1<? super ShopWindowDataSourceConfig<?>, Unit> function1) {
        Intrinsics.checkNotNullParameter(type, "type");
        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource = this.d;
        if (baseShopWindowDataSource != null) {
            baseShopWindowDataSource.LIZJ.dispose();
        }
        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSourceLIZJ = LIZJ(type);
        if (function1 != null) {
            function1.invoke(baseShopWindowDataSourceLIZJ.LIZIZ);
        }
        String str = this.a;
        if (str != null) {
            ((InterfaceC607050Nki) baseShopWindowDataSourceLIZJ.LIZIZ.LIZIZ()).setSecAuthorId(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            ((InterfaceC607050Nki) baseShopWindowDataSourceLIZJ.LIZIZ.LIZIZ()).setPassThroughApi(str2);
        }
        this.d = baseShopWindowDataSourceLIZJ;
    }

    @Override // X.InterfaceC607170Nku
    public final void LLIILZL(C606180NjJ data, ShopWindowVODataType dataType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Iterator<Map.Entry<Integer, C607340NlB>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            C607340NlB value = it.next().getValue();
            value.getClass();
            if (Intrinsics.areEqual(data.LIZIZ, C606820NkL.LIZLLL)) {
                List<C0NPE> list = data.LIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C0NPE c0npe = (C0NPE) obj;
                    if ((c0npe instanceof C608730NnQ) && ((C608730NnQ) c0npe).p != null) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C0NPE c0npe2 = (C0NPE) it2.next();
                    List<Long> list2 = value.LIZ;
                    Intrinsics.checkNotNull(c0npe2, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.WindowVideoItemVO");
                    Long l = ((C608730NnQ) c0npe2).p;
                    Intrinsics.checkNotNull(l);
                    ((ArrayList) list2).add(l);
                }
            }
        }
        InterfaceC607170Nku interfaceC607170Nku = this.c;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLIILZL(data, dataType);
        }
        Iterator<InterfaceC607260Nl3> it3 = this.f.iterator();
        while (it3.hasNext()) {
            it3.next().LIZJ(data.LIZ);
        }
    }

    public final void LJFF(WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated, WindowLayoutType windowLayoutType, String secAuthorId, String str) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.a = secAuthorId;
        this.b = str;
        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource = this.d;
        if (baseShopWindowDataSource == null) {
            return;
        }
        ((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ()).setSecAuthorId(secAuthorId);
        ((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ()).setPassThroughApi(str);
        LJI(baseShopWindowDataSource, windowTabDataListResponseDTODeprecated, windowLayoutType);
    }
}
