package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0krs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340090krs implements InterfaceC1340670kso<C1335420kkL> {
    @Override // X.InterfaceC1340670kso
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(final InterfaceC1340110kru client, final C1335420kkL collectData, final Function0<Unit> allow, final Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> notAllow) {
        int i;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(allow, "allow");
        Intrinsics.checkNotNullParameter(notAllow, "notAllow");
        Context context = client.context();
        if (context != null && !NetworkUtils.isNetworkAvailable(context)) {
            if (collectData.LIZ()) {
                i = R.string.__res_0x7f118d5d;
            } else {
                i = R.string.__res_0x7f118d50;
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
                String string = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iCreativeUIKitServiceUiKitService.showToast(context, string);
                return;
            }
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            Context context2 = client.context();
            String strLJI = client.LJI();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", collectData.id());
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(collectData.id()));
            Bundle bundle = c0vss.LIZ;
            Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
            AccountProxyService.showLogin(context2, strLJI, "click_favorite_video", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0krt
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZ(client, collectData, allow, notAllow);
                }
            });
            return;
        }
        allow.invoke();
    }
}
