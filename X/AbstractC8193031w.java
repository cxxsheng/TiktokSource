package X;

import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost.GeneralPostFeedCardComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC8193031w extends C8194031x implements IAlienCardComponentFactory {
    public final BusinessIdModel LIZIZ;

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return this.LIZIZ;
    }

    public AbstractC8193031w(BusinessIdModel businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZIZ = businessId;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return C8400039v.LIZIZ(feedParam, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GeneralPostFeedCardComponent(context, this.LIZIZ);
    }
}
