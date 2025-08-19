package X;

import com.bytedance.android.livesdk.gift.platform.core.model.GiftComboInfo__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftExtraParam__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftGroupCount__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig;
import com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.PopupInfo__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.SpeedyGiftPopupInfo__ProtoDecoder;
import com.bytedance.android.livesdk.gift.platform.core.model.extension.IMainGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.extension.IRevenuePropConsumeResult;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0smr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644500smr extends AbstractC21246917ya {
    public static final C2417009Sj LJ;
    public static final C1644500smr LJFF = new C1644500smr();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1644540smv.class, C1644710snC.class, C1644150smI.class, C1643810slk.class, C1643570slM.class, C1644490smq.class, GiftSearchConfig.class, IGiftsInfo.class, IMainGiftBuffInfo.class, IRevenuePropConsumeResult.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.gift.GiftGroupInfo", "webcast.api.gift.GiftComboInfo", "webcast.api.gift.SpeedyGiftPopupInfo", "webcast.api.gift.ExtraParams", "webcast.api.gift.GiftListResponse.Data", "webcast.api.gift.PopupInfo", "webcast.api.gift.GiftSearchConfig", "webcast.api.gift.GiftsInfo", "webcast.data.GiftBuffInfo", "webcast.api.prop.PropConsumeResult.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sj] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sj
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C1644500smr.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        GiftGroupCount__ProtoDecoder.Companion.getClass();
        GiftComboInfo__ProtoDecoder.Companion.getClass();
        SpeedyGiftPopupInfo__ProtoDecoder.Companion.getClass();
        GiftExtraParam__ProtoDecoder.Companion.getClass();
        GiftListResult__ProtoDecoder.Companion.getClass();
        PopupInfo__ProtoDecoder.Companion.getClass();
        GiftSearchConfig.Companion.getClass();
        IGiftsInfo.Companion.getClass();
        IMainGiftBuffInfo.Companion.getClass();
        IRevenuePropConsumeResult.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1644540smv.class, GiftGroupCount__ProtoDecoder.META), TuplesKt.to(C1644710snC.class, GiftComboInfo__ProtoDecoder.META), TuplesKt.to(C1644150smI.class, SpeedyGiftPopupInfo__ProtoDecoder.META), TuplesKt.to(C1643810slk.class, GiftExtraParam__ProtoDecoder.META), TuplesKt.to(C1643570slM.class, GiftListResult__ProtoDecoder.META), TuplesKt.to(C1644490smq.class, PopupInfo__ProtoDecoder.META), TuplesKt.to(GiftSearchConfig.class, C1644550smw.LJFF), TuplesKt.to(IGiftsInfo.class, C1644520smt.LJIILL), TuplesKt.to(IMainGiftBuffInfo.class, C0AXP.LIZIZ), TuplesKt.to(IRevenuePropConsumeResult.class, C1644720snD.LIZLLL));
    }
}
