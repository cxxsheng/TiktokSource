package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ymx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1875200ymx implements InterfaceC1875220ymz {
    public void LIZ(CKGenericTemplateRecommendData response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1875150yms
    public void LIZIZ() {
    }

    @Override // X.InterfaceC1875210ymy
    public void LIZJ() {
    }

    @Override // X.InterfaceC1875150yms
    public void LIZLLL(List<MaterialFeatureBean> featureList) {
        Intrinsics.checkNotNullParameter(featureList, "featureList");
    }

    @Override // X.InterfaceC1875150yms
    public void LJ(Asset asset, boolean z) {
        Intrinsics.checkNotNullParameter(asset, "asset");
    }

    @Override // X.InterfaceC1875150yms
    public void onCancel() {
    }

    @Override // X.InterfaceC1875150yms
    public void onError(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
