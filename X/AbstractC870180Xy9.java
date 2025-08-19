package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.performance.async.SearchGeneralDoubleColumnCardPreCreate;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC870180Xy9 extends AbstractC878530YRs<SearchMixFeed> {
    public final String LIZIZ;
    public final InterfaceC866970Xsy LIZJ;

    public abstract boolean LIZ();

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    public AbstractC870180Xy9(String cardType, InterfaceC866970Xsy factory) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZIZ = cardType;
        this.LIZJ = factory;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> canContinue) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        C0ZHL c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class);
        if (SearchGeneralDoubleColumnCardPreCreate.INSTANCE.isEnable()) {
            Context context = cachalotContext.LIZJ;
            boolean zLIZ = LIZ();
            if (c0zhl != null) {
                strLJIIJ = C897930Z4i.LJIIJ(c0zhl);
            } else {
                strLJIIJ = null;
            }
            List listSingletonList = Collections.singletonList(Integer.valueOf(C867160XtH.LIZ(strLJIIJ, zLIZ)));
            Intrinsics.checkNotNull(listSingletonList);
            return C1019520cWp.LIZ(context, listSingletonList, canContinue);
        }
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C867660Xu5(parent, cachalotContext, this.LIZJ, LIZ(), getCardType());
    }
}
