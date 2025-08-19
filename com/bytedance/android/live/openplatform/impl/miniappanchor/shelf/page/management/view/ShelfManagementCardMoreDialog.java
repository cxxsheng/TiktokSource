package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.C040O;
import X.C1461580o1p;
import X.C1461590o1q;
import X.C1461610o1s;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1471530oHs;
import X.C639570Ow4;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShelfManagementCardMoreDialog extends OpenPlatformBottomSettingDialog {
    public static final C1461610o1s Companion = new Object() { // from class: X.0o1s
    };
    public ShelfCardInfo cardInfo;
    public InterfaceC1469380oEP miniAppAnchorService;
    public final /* synthetic */ C639570Ow4 $$delegate_0 = new C639570Ow4();
    public int cardPosition = -1;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public String getTitle() {
        return "更多";
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public List<C040O> getSettingViews() {
        Context context = getContext();
        if (context != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1461590o1q(this, this.cardInfo, this.cardPosition, context));
            ShelfCardInfo shelfCardInfo = this.cardInfo;
            if (shelfCardInfo != null && shelfCardInfo.LJJIJLIJ()) {
                return arrayList;
            }
            arrayList.add(new C1461580o1p(this, this.cardInfo, this.cardPosition, context));
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.view.settingdialog.OpenPlatformBottomSettingDialog
    public void onCloseButtonClick() {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        super.onCloseButtonClick();
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportCardMorePanelClick(str, "click_close");
        }
    }

    public ShelfManagementCardMoreDialog() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1471530oHs.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(this, 914)));
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ShelfCardInfo shelfCardInfo;
        int i;
        String str;
        boolean z;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            shelfCardInfo = (ShelfCardInfo) arguments.getParcelable("card_info");
        } else {
            shelfCardInfo = null;
        }
        this.cardInfo = shelfCardInfo;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("card_position");
        } else {
            i = -1;
        }
        this.cardPosition = i;
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            ShelfCardInfo shelfCardInfo2 = this.cardInfo;
            if (shelfCardInfo2 != null && !shelfCardInfo2.LJJIJLIJ()) {
                z = true;
            } else {
                z = false;
            }
            anchorMiniAppAppLogContextService.reportCardMorePanelShow(str, z);
        }
    }
}
