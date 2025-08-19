package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJ6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJ6 {
    public final Function0<Unit> LIZ;
    public final Function3<Effect, String, String, Unit> LIZIZ;
    public final Function5<Effect, Function1<? super Effect, Unit>, Function1<? super Effect, Unit>, Function2<? super Effect, ? super C0SJ8, Unit>, Function1<? super Effect, Unit>, Unit> LIZJ;
    public final Function1<Effect, Boolean> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<Effect, Unit> LJFF;
    public final Function1<Effect, Boolean> LJI;
    public final Function0<Boolean> LJII;
    public final Function1<Effect, Boolean> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<String> LJIIJ;
    public final Function0<Pair<String, String>> LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final Function1<Function0<Unit>, Unit> LJIILIIL;
    public final Function1<String, Unit> LJIILJJIL;
    public final Function2<String, List<? extends Effect>, Unit> LJIILL;
    public final Function2<String, Boolean, Unit> LJIILLIIL;
    public final Function1<String, Unit> LJIIZILJ;
    public final Function0<Boolean> LJIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SJ6) {
            return CheckNpe.checkEqual(((C0SJ6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniAudioEffectActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SJ6(Function0<Unit> hide, Function3<? super Effect, ? super String, ? super String, Unit> mobClickEvent, Function5<? super Effect, ? super Function1<? super Effect, Unit>, ? super Function1<? super Effect, Unit>, ? super Function2<? super Effect, ? super C0SJ8, Unit>, ? super Function1<? super Effect, Unit>, Unit> checkAndApplyAudioEffect, Function1<? super Effect, Boolean> checkEffectExist, Function0<Unit> clearAudioEffect, Function1<? super Effect, Unit> changeEffect, Function1<? super Effect, Boolean> isDefaultEffect, Function0<Boolean> checkHasInitialParam, Function1<? super Effect, Boolean> isUseVoiceConversion, Function0<Unit> onChangeTab, Function0<String> getCurrentEffectId, Function0<Pair<String, String>> getMobParams, Function0<Unit> fetchCategoryEffectData, Function1<? super Function0<Unit>, Unit> fetchFavoriteList, Function1<? super String, Unit> unFavoriteEffectLocal, Function2<? super String, ? super List<? extends Effect>, Unit> favoriteEffectLocal, Function2<? super String, ? super Boolean, Unit> sendFavoriteRequest, Function1<? super String, Unit> updateInfiniPackSelectTabName, Function0<Boolean> hasVoiceConversion) {
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(mobClickEvent, "mobClickEvent");
        Intrinsics.checkNotNullParameter(checkAndApplyAudioEffect, "checkAndApplyAudioEffect");
        Intrinsics.checkNotNullParameter(checkEffectExist, "checkEffectExist");
        Intrinsics.checkNotNullParameter(clearAudioEffect, "clearAudioEffect");
        Intrinsics.checkNotNullParameter(changeEffect, "changeEffect");
        Intrinsics.checkNotNullParameter(isDefaultEffect, "isDefaultEffect");
        Intrinsics.checkNotNullParameter(checkHasInitialParam, "checkHasInitialParam");
        Intrinsics.checkNotNullParameter(isUseVoiceConversion, "isUseVoiceConversion");
        Intrinsics.checkNotNullParameter(onChangeTab, "onChangeTab");
        Intrinsics.checkNotNullParameter(getCurrentEffectId, "getCurrentEffectId");
        Intrinsics.checkNotNullParameter(getMobParams, "getMobParams");
        Intrinsics.checkNotNullParameter(fetchCategoryEffectData, "fetchCategoryEffectData");
        Intrinsics.checkNotNullParameter(fetchFavoriteList, "fetchFavoriteList");
        Intrinsics.checkNotNullParameter(unFavoriteEffectLocal, "unFavoriteEffectLocal");
        Intrinsics.checkNotNullParameter(favoriteEffectLocal, "favoriteEffectLocal");
        Intrinsics.checkNotNullParameter(sendFavoriteRequest, "sendFavoriteRequest");
        Intrinsics.checkNotNullParameter(updateInfiniPackSelectTabName, "updateInfiniPackSelectTabName");
        Intrinsics.checkNotNullParameter(hasVoiceConversion, "hasVoiceConversion");
        this.LIZ = hide;
        this.LIZIZ = mobClickEvent;
        this.LIZJ = checkAndApplyAudioEffect;
        this.LIZLLL = checkEffectExist;
        this.LJ = clearAudioEffect;
        this.LJFF = changeEffect;
        this.LJI = isDefaultEffect;
        this.LJII = checkHasInitialParam;
        this.LJIIIIZZ = isUseVoiceConversion;
        this.LJIIIZ = onChangeTab;
        this.LJIIJ = getCurrentEffectId;
        this.LJIIJJI = getMobParams;
        this.LJIIL = fetchCategoryEffectData;
        this.LJIILIIL = fetchFavoriteList;
        this.LJIILJJIL = unFavoriteEffectLocal;
        this.LJIILL = favoriteEffectLocal;
        this.LJIILLIIL = sendFavoriteRequest;
        this.LJIIZILJ = updateInfiniPackSelectTabName;
        this.LJIJ = hasVoiceConversion;
    }
}
