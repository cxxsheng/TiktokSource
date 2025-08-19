package X;

import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl;
import com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029730cnI implements IShopFeedsAnchorAbilityService {
    public static final C1029730cnI LIZIZ = new C1029730cnI();
    public final /* synthetic */ IShopFeedsAnchorAbilityService LIZ;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LIZ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo, String str) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.LIZ.LIZ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo, str);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LIZIZ(IAnchorsService iAnchorsService, VideoItemParams videoItemParams, View anchorView, CommonAnchorBasicInfoStruct commonAnchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.LIZ.LIZIZ(iAnchorsService, videoItemParams, anchorView, commonAnchorInfo, mUiModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.LIZ.LIZJ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LIZLLL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        this.LIZ.LIZLLL(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct, str);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LJ(SimplePromotion simplePromotion, String str, boolean z, Aweme aweme, VideoItemParams videoItemParams, View view, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene, String str2) {
        this.LIZ.LJ(simplePromotion, str, z, aweme, videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene, str2);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LJFF(View anchorView, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ.LJFF(anchorView, videoItemParams, commonAnchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final boolean LJI(Aweme aweme, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return this.LIZ.LJI(aweme, videoItemParams);
    }

    public C1029730cnI() {
        IShopFeedsAnchorAbilityService iShopFeedsAnchorAbilityServiceLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShopFeedsAnchorAbilityService.class, false);
        if (serviceFromMap != null) {
            iShopFeedsAnchorAbilityServiceLJIIIZ = (IShopFeedsAnchorAbilityService) serviceFromMap;
        } else {
            iShopFeedsAnchorAbilityServiceLJIIIZ = FeedsAnchorAbilityImpl.LJIIIZ();
        }
        this.LIZ = iShopFeedsAnchorAbilityServiceLJIIIZ;
    }
}
