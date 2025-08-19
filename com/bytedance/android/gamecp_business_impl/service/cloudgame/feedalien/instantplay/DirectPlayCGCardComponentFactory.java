package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay;

import X.AbstractC1676830td0;
import X.InterfaceC1659530tB6;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.component.DirectPlayCGCardComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DirectPlayCGCardComponentFactory implements IAlienCardComponentFactory {
    public static DirectPlayCGCardComponentFactory LIZJ() {
        return new DirectPlayCGCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CLOUD_GAME_INSTANT_PLAY;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        AlienCardTemplateManager.LIZ.getClass();
        return AlienCardTemplateManager.LJIL(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DirectPlayCGCardComponent(context);
    }
}
