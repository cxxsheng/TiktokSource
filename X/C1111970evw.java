package X;

import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111970evw implements InterfaceC1117050f48 {
    public final /* synthetic */ BaseShoppingWidgetAction a;

    @Override // X.InterfaceC1117050f48
    public final void LIZ(Bundle bundle) {
    }

    public C1111970evw(BaseShoppingWidgetAction baseShoppingWidgetAction) {
        this.a = baseShoppingWidgetAction;
    }

    @Override // X.InterfaceC1117050f48
    public final void LIZIZ(Bundle bundle) {
        C1111930evs.LIZ.getClass();
        String showFrom = C1111930evs.LIZ(bundle);
        ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        ShoppingAppWidgetKeva.LIZ.getClass();
        ShoppingAppWidgetKeva.LIZJ().storeString("last_show_from", showFrom);
        C1111700evV.h.getClass();
        C1111700evV.LJI(bundle);
    }

    @Override // X.InterfaceC1117050f48
    public final void LIZJ(Bundle bundle) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, "添加成功，请至桌面查看", 0));
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = this.a.g;
        installStatusUtilLIZIZ.getClass();
        for (int i : InstallStatusUtil.LJ(applicationContext, appWidgetKey)) {
            ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
            shoppingAppWidgetKeva.getClass();
            Keva kevaLIZJ = ShoppingAppWidgetKeva.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("showFrom");
            if (Intrinsics.areEqual(kevaLIZJ.getString(StringBuilderCache.release(sb), "default"), "default")) {
                C1111930evs.LIZ.getClass();
                String strLIZ = C1111930evs.LIZ(bundle);
                Keva kevaLIZJ2 = ShoppingAppWidgetKeva.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append("showFrom");
                kevaLIZJ2.storeString(StringBuilderCache.release(sb2), strLIZ);
                long jCurrentTimeMillis = System.currentTimeMillis();
                shoppingAppWidgetKeva.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeLong("last_enter_install_time", jCurrentTimeMillis);
            }
        }
    }
}
