package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.processor.InfiniDataFilterProcessor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAT extends InfiniDataFilterProcessor {
    public final C694510R5y<GenericEffectPanelRecommendEvent> LJFF;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134  */
    @Override // X.C707510RiM, X.InterfaceC707270Rhy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C707430RiE LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession r10, X.C707230Rhu r11) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0UAT.LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession, X.0Rhu):X.0RiE");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0UAT(CreationData creationData, C2301191Eva slideConfig, EditInsertPropConfig editInsertPropConfig, Function1<? super Effect, Boolean> templateOfGenericFilter, C694510R5y<GenericEffectPanelRecommendEvent> genericEffectPanelRecommendEvent) {
        super(creationData, slideConfig, editInsertPropConfig, templateOfGenericFilter);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(templateOfGenericFilter, "templateOfGenericFilter");
        Intrinsics.checkNotNullParameter(genericEffectPanelRecommendEvent, "genericEffectPanelRecommendEvent");
        this.LJFF = genericEffectPanelRecommendEvent;
    }
}
