package X;

import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1K, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z1K<Data> implements CachalotCard.IFactory {
    public final String LIZ = "0";

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String[] getBusiness() {
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getRenderType() {
        return this.LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> function0) {
        return CachalotCard.IFactory.DefaultImpls.doAsyncPreloadBeforeCreateCard(this, cachalotContext, function0);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return getCardType();
    }
}
