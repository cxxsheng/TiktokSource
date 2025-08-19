package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.groupon.service.IHostGrouponDependentService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003670c7G implements IHostGrouponDependentService {
    public static final C1003670c7G LIZIZ = new C1003670c7G();
    public final /* synthetic */ IHostGrouponDependentService LIZ = (IHostGrouponDependentService) ServiceManager.get().getService(IHostGrouponDependentService.class);

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final Fragment getGrouponContainerFragment(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.getGrouponContainerFragment(pageType);
    }

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final LegoTask getGrouponGeckoUpdateTask() {
        return this.LIZ.getGrouponGeckoUpdateTask();
    }

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final LegoTask getGrouponPreloadDiamondTask() {
        return this.LIZ.getGrouponPreloadDiamondTask();
    }

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final LegoTask getGrouponPreloadLynxCardTask() {
        return this.LIZ.getGrouponPreloadLynxCardTask();
    }

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final String getGrouponScanLocateHandlerClassName() {
        return this.LIZ.getGrouponScanLocateHandlerClassName();
    }

    @Override // com.bytedance.locallife.groupon.service.IHostGrouponDependentService
    public final boolean undertakeGrouponEnterInRouter(Context context, Bundle bundle) {
        return this.LIZ.undertakeGrouponEnterInRouter(context, bundle);
    }
}
