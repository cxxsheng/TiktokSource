package X;

import com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService;
import com.bytedance.ttcjpaysdk.code.fkm.api.experiment.ICJFkmHostExperimentApi;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11GR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11GR implements CJFkmHostService {
    @Override // com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService
    public final ICJFkmHostExperimentApi getHostExperimentApi() {
        CJHelper.LIZJ().e("FkmHostServiceImpl", "getHostExperimentApi is not available under no local_test");
        return null;
    }

    @Override // com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService
    public final void refreshHomeSideBar(String businessId, String scene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJ(businessId, scene);
        }
    }
}
