package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893190YuA extends MixCardLayoutProvider {
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final int LJFF(DynamicCardContext cardContext, C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider
    public final boolean LJIILJJIL() {
        if (!SearchAiFoldAndPadUtils.LIZIZ() && !SearchAiFoldAndPadUtils.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final boolean LJIIJJI(DynamicCardEngine dynamicCardEngine) {
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider
    public final boolean LJIILIIL(DynamicCardEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (SearchAiFoldAndPadUtils.LIZJ()) {
            return true;
        }
        return super.LJIILIIL(engine);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C893190YuA(Context context, DynamicDocument document) {
        super(context, document, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(document, "document");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149  */
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine r10, com.bytedance.android.anniex.model.AnnieXLynxModel r11, int r12) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C893190YuA.LJIILL(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine, com.bytedance.android.anniex.model.AnnieXLynxModel, int):void");
    }
}
