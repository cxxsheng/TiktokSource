package X;

import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieLynxCardContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieLynxCardModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardFactory;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCardFactory;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJBulletCardViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527860pkj implements ICJAnnieCardService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService
    public final ICJAnnieCardFactory getCJAnnieCardFactory(CJAnnieLynxCardContext cardContext, CJAnnieLynxCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        AnnieX.INSTANCE.ensureLynxInitialized(cardContext.getContext());
        return new C1527850pki(cardContext, cardModel);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService
    public final ICJAnnieWebCardFactory getCJAnnieWebCardFactory(CJAnnieWebCardContext cardContext, CJAnnieWebCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        AnnieX.INSTANCE.ensureLynxInitialized(cardContext.getContext());
        return new C1525870phW(cardContext, cardModel);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService
    public final ICJAnnieWebCardFactory getCJBulletCardFactory(CJAnnieWebCardContext cardContext, CJAnnieWebCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        AnnieX.INSTANCE.ensureLynxInitialized(cardContext.getContext());
        BulletSdk.INSTANCE.ensureDefaultBidReady(cardContext.getContext());
        return new CJBulletCardViewFactory(cardContext, cardModel);
    }
}
