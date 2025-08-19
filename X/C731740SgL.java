package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerDataDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731740SgL implements InterfaceC737820Sq9 {
    public Function0<String> LIZ;
    public final /* synthetic */ InfiniStickerDataDelegate LIZIZ;

    @Override // X.InterfaceC737820Sq9
    public final Effect LIZJ() {
        return this.LIZIZ.LJIILIIL(this.LIZ.invoke()).getData().getStickerData().getSelectedEffectPoiStyle();
    }

    @Override // X.InterfaceC737820Sq9
    public final ArrayList<Effect> LIZLLL() {
        InterfaceC741680SwN interfaceC741680SwNLJIILIIL = this.LIZIZ.LJIILIIL(this.LIZ.invoke());
        ArrayList<Effect> effectPoiStyleList = interfaceC741680SwNLJIILIIL.getData().getStickerData().getEffectPoiStyleList();
        if (effectPoiStyleList == null || effectPoiStyleList.isEmpty()) {
            effectPoiStyleList = new ArrayList<>();
        }
        interfaceC741680SwNLJIILIIL.getData().getStickerData().setEffectPoiStyleList(effectPoiStyleList);
        return effectPoiStyleList;
    }

    @Override // X.InterfaceC737820Sq9
    public final void LIZ(Effect effect) {
        this.LIZIZ.LJIILIIL(this.LIZ.invoke()).getData().getStickerData().setSelectedEffectPoiStyle(effect);
    }

    @Override // X.InterfaceC737820Sq9
    public final void LIZIZ(ArrayList<Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.LJIILIIL(this.LIZ.invoke()).getData().getStickerData().setEffectPoiStyleList(value);
    }

    public C731740SgL(InfiniStickerDataDelegate infiniStickerDataDelegate, Function0<String> packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZIZ = infiniStickerDataDelegate;
        this.LIZ = packUuid;
    }
}
