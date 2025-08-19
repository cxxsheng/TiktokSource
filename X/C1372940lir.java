package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372940lir {
    public final Function0<Unit> LIZ;
    public final Function2<Effect, StickerMobParams, Unit> LIZIZ;
    public final Function1<ProviderEffect, Unit> LIZJ;
    public final Function0<List<C1379050lsi>> LIZLLL;
    public final Function0<InterfaceC1379250lt2> LJ;
    public final Function0<Boolean> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<InterfaceC729650Scy> LJII;
    public final Function0<Boolean> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1372940lir(Function0<Unit> callBack, Function2<? super Effect, ? super StickerMobParams, Unit> requestSelectEffect, Function1<? super ProviderEffect, Unit> requestSelectEffect2, Function0<? extends List<C1379050lsi>> getPanelPages, Function0<? extends InterfaceC1379250lt2> getRepository, Function0<Boolean> canAddSticker, Function0<Unit> hideStickerPanel, Function0<? extends InterfaceC729650Scy> openConfigApi, Function0<Boolean> isInAdvance) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(requestSelectEffect, "requestSelectEffect");
        Intrinsics.checkNotNullParameter(requestSelectEffect2, "requestSelectEffect2");
        Intrinsics.checkNotNullParameter(getPanelPages, "getPanelPages");
        Intrinsics.checkNotNullParameter(getRepository, "getRepository");
        Intrinsics.checkNotNullParameter(canAddSticker, "canAddSticker");
        Intrinsics.checkNotNullParameter(hideStickerPanel, "hideStickerPanel");
        Intrinsics.checkNotNullParameter(openConfigApi, "openConfigApi");
        Intrinsics.checkNotNullParameter(isInAdvance, "isInAdvance");
        this.LIZ = callBack;
        this.LIZIZ = requestSelectEffect;
        this.LIZJ = requestSelectEffect2;
        this.LIZLLL = getPanelPages;
        this.LJ = getRepository;
        this.LJFF = canAddSticker;
        this.LJI = hideStickerPanel;
        this.LJII = openConfigApi;
        this.LJIIIIZZ = isInAdvance;
    }
}
