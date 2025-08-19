package X;

import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.WindowTabHybridDataSource;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606720NkB implements InterfaceC607170Nku {
    public String a;
    public String b;
    public String c;
    public InterfaceC607170Nku d;
    public WindowTabHybridDataSource e;
    public final LinkedHashSet<InterfaceC607260Nl3> f = new LinkedHashSet<>();

    public final void LIZ() {
        WindowTabHybridDataSource windowTabHybridDataSource = this.e;
        if (windowTabHybridDataSource != null) {
            windowTabHybridDataSource.LIZLLL.dispose();
        }
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onReset();
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void LLFII() {
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onFinished();
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void LJJIIZ(BaseShopWindowDataSource<?, ?> baseShopWindowDataSource) {
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LJJIIZ(null);
        }
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onFinished();
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void onError(String str) {
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.onError("");
        }
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onFinished();
        }
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLJILLL(WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLJILLL(dto, reqParam);
        }
    }

    public final void LIZIZ(CategoryRequestParamKey type, Function1<? super ShopWindowDataSourceConfig<?>, Unit> function1) {
        Intrinsics.checkNotNullParameter(type, "type");
        WindowTabHybridDataSource windowTabHybridDataSource = this.e;
        if (windowTabHybridDataSource != null) {
            windowTabHybridDataSource.LIZLLL.dispose();
        }
        WindowTabHybridDataSource windowTabHybridDataSource2 = new WindowTabHybridDataSource(type.getCategoryId(), new C607210Nky());
        if (function1 != null) {
            function1.invoke(windowTabHybridDataSource2.LIZIZ);
        }
        String str = this.a;
        if (str != null) {
            windowTabHybridDataSource2.LIZIZ.LIZIZ().setSecAuthorId(str);
        }
        String str2 = this.c;
        if (str2 != null) {
            windowTabHybridDataSource2.LIZIZ.LIZIZ().setPassThroughApi(str2);
        }
        String str3 = this.b;
        if (str3 != null) {
            windowTabHybridDataSource2.LIZIZ.LIZIZ().setEcExtra(str3);
        }
        this.e = windowTabHybridDataSource2;
    }

    @Override // X.InterfaceC607170Nku
    public final void LLIILZL(C606180NjJ data, ShopWindowVODataType dataType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Iterator<InterfaceC607260Nl3> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().LIZ(data.LIZ);
        }
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLIILZL(data, dataType);
        }
        Iterator<InterfaceC607260Nl3> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ(data.LIZ);
        }
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLIL(int i, long j, Long l) {
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLIL(i, j, l);
        }
    }

    @Override // X.InterfaceC607300Nl7
    public final void LJLZ(int i, long j, Long l, String str) {
        InterfaceC607170Nku interfaceC607170Nku = this.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LJLZ(i, j, l, str);
        }
    }
}
