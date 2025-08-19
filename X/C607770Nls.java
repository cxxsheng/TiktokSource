package X;

import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607770Nls implements InterfaceC607050Nki {
    public static final int n;
    public int b;
    public int c;
    public String e;
    public String f;
    public String g;
    public String h;
    public String j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f1884m;
    public String a = "";
    public int d = n;
    public final Integer i = 1;

    @Override // X.InterfaceC607050Nki
    public final String getCommonPassThroughParam() {
        return this.f;
    }

    @Override // X.InterfaceC607050Nki
    public final String getEcExtra() {
        return this.l;
    }

    @Override // X.InterfaceC607050Nki
    public final String getExtensionCardParam() {
        return this.g;
    }

    @Override // X.InterfaceC607050Nki
    public final String getForceInsertInfo() {
        return this.j;
    }

    @Override // X.InterfaceC607050Nki
    public final int getPageNum() {
        return this.c;
    }

    @Override // X.InterfaceC607050Nki
    public final int getPageSize() {
        return this.d;
    }

    @Override // X.InterfaceC607050Nki
    public final String getPassThroughApi() {
        return this.e;
    }

    @Override // X.InterfaceC607050Nki
    public final String getPath() {
        return this.h;
    }

    @Override // X.InterfaceC607050Nki
    public final String getSecAuthorId() {
        return this.a;
    }

    @Override // X.InterfaceC607050Nki
    public final int getTabType() {
        return this.b;
    }

    @Override // X.InterfaceC607050Nki
    public final Integer getUpgradeVersion() {
        return this.i;
    }

    @Override // X.InterfaceC607050Nki
    public final boolean isFirstEnter() {
        return this.k;
    }

    @Override // X.InterfaceC607050Nki
    public final int isPrefetch() {
        return this.f1884m;
    }

    static {
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        n = ((Number) WindowConstDef.LJII.getValue()).intValue();
    }

    @Override // X.InterfaceC607050Nki
    public final void setCommonPassThroughParam(String str) {
        this.f = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void setExtensionCardParam(String str) {
        this.g = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void setFirstEnter(boolean z) {
        this.k = z;
    }

    @Override // X.InterfaceC607050Nki
    public final void setForceInsertInfo(String str) {
        this.j = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void setPageNum(int i) {
        this.c = i;
    }

    @Override // X.InterfaceC607050Nki
    public final void setPassThroughApi(String str) {
        this.e = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void setPath(String str) {
        this.h = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void setTabType(int i) {
        this.b = i;
    }

    @Override // X.InterfaceC607050Nki
    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // X.InterfaceC607050Nki
    public final void fillWithNaviParams(TabNavigationParams naviParams) {
        String str;
        Intrinsics.checkNotNullParameter(naviParams, "naviParams");
        WindowNavigationParam<String> forceInsertInfo = naviParams.getForceInsertInfo();
        if (forceInsertInfo != null) {
            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
            String str2 = this.j;
            c607310Nl8.getClass();
            str = (String) C607310Nl8.LIZ(forceInsertInfo, str2);
        } else {
            str = null;
        }
        this.j = str;
    }
}
