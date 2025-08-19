package X;

import android.app.Activity;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12V0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12V0 implements IAppUpdateService {
    public static final C12V0 LIZIZ = new C12V0();
    public final /* synthetic */ IAppUpdateService LIZ = AppUpdateService.LIZ();

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void addUpdateCheckInterceptor() {
        this.LIZ.addUpdateCheckInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void addUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.LIZ.addUpdateListener(updateListener);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean canRunInstallApkTrigger() {
        return this.LIZ.canRunInstallApkTrigger();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean canShowRedDot(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        return this.LIZ.canShowRedDot(redDotModel);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean checkForUpdate(IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return this.LIZ.checkForUpdate(provider);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkForUpdateNew(IBDNetworkTagContextProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.checkForUpdateNew(provider, z);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkGuideDialogShouldShow(boolean z) {
        this.LIZ.checkGuideDialogShouldShow(z);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkUpdateForPay(IBDNetworkTagContextProvider provider, C12F0 c12f0) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.checkUpdateForPay(provider, c12f0);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void downloadThenInstall(IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.downloadThenInstall(provider);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final LegoRequest getCheckUpdateTask() {
        return this.LIZ.getCheckUpdateTask();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final BaseComponent<?> getSideBarShowRedDotComponent() {
        return this.LIZ.getSideBarShowRedDotComponent();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final C19765312Eu getUpdateInfoData() {
        return this.LIZ.getUpdateInfoData();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean isUpdating() {
        return this.LIZ.isUpdating();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onForceAppUpdate(String str, Activity activity, AlertDialog alertDialog, Function1<? super AlertDialog, Unit> setForeUpdateDialog) {
        Intrinsics.checkNotNullParameter(setForeUpdateDialog, "setForeUpdateDialog");
        this.LIZ.onForceAppUpdate(str, activity, alertDialog, setForeUpdateDialog);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onRedDotClick(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        this.LIZ.onRedDotClick(redDotModel);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onRedDotShow(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        this.LIZ.onRedDotShow(redDotModel);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void removeUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.LIZ.removeUpdateListener(updateListener);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final InterfaceC19768512Ga requestUpdateInfoAndShowDialog(IBDNetworkTagContextProvider provider, C12F1 requestScene, C19768612Gb requestParams) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return this.LIZ.requestUpdateInfoAndShowDialog(provider, requestScene, requestParams);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void showUpdateDialog(C19765312Eu updateInfoData, C12F1 requestScene) {
        Intrinsics.checkNotNullParameter(updateInfoData, "updateInfoData");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        this.LIZ.showUpdateDialog(updateInfoData, requestScene);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void startCheckUpdateTask() {
        this.LIZ.startCheckUpdateTask();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void startInHouseCheckTask(InterfaceC19771812Hh interfaceC19771812Hh) {
        this.LIZ.startInHouseCheckTask(interfaceC19771812Hh);
    }
}
