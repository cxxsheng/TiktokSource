package com.bytedance.android.live.effect.sticker;

import X.C1431860nFt;
import X.C1435400nLb;
import X.C270180Abd;
import X.InterfaceC1427960n9b;
import X.InterfaceC1432320nGd;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.api.AnchorEffectApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes25.dex */
public final class MultiAnchorEffectHelper {
    public static boolean LJIIIZ;
    public static int LJIIJ;
    public final InterfaceC1427960n9b LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public Disposable LIZLLL;
    public List<Long> LJ;
    public final ArrayList<Effect> LJFF;
    public final HashMap<String, Effect> LJI;
    public Sticker LJII;
    public int LJIIIIZZ;

    public static final class Companion {
        @JvmStatic
        public static Boolean LJ() {
            return LiveEffectSettings.LIVE_ENABLE_MULTI_ANCHOR_EFFECT_SHARE.getValue();
        }

        public static boolean LIZ() {
            if (LJ().booleanValue() && MultiAnchorEffectHelper.LJIIIZ) {
                return true;
            }
            return false;
        }

        public static String LIZIZ() {
            int i = MultiAnchorEffectHelper.LJIIJ;
            if (i <= 0) {
                return "0";
            }
            if (!C270180Abd.LIZ(i, 4) && !C270180Abd.LIZ(MultiAnchorEffectHelper.LJIIJ, 16)) {
                return "multi";
            }
            return "pk";
        }

        public static boolean LIZJ() {
            if (LiveEffectSettings.LIVE_ENABLE_DEFAULT_MULTI_ANCHOR_EFFECT_SHARE.getValue().booleanValue()) {
                Boolean boolLIZ = InterfaceC1432320nGd.LJJIJIL.LIZ();
                Intrinsics.checkNotNull(boolLIZ);
                return boolLIZ.booleanValue();
            }
            Boolean boolLIZ2 = InterfaceC1432320nGd.LJJIJIIJIL.LIZ();
            Intrinsics.checkNotNull(boolLIZ2);
            return boolLIZ2.booleanValue();
        }

        @JvmStatic
        public static void LJFF(long j, boolean z) {
            if (!MultiAnchorEffectHelper.LJIIIZ) {
                return;
            }
            boolean zLIZJ = LIZJ();
            if ((!z && !zLIZJ) || j == 0) {
                return;
            }
            List<String> list = LiveEffectContext.LJII;
            List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
            int i = 1;
            if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && (!currentSticker.isEmpty()) && currentSticker.get(0).getDisableEffectLink()) {
                return;
            }
            int i2 = 2;
            String effectId = "";
            if (zLIZJ) {
                if (!currentSticker.isEmpty()) {
                    effectId = currentSticker.get(0).getEffectId();
                } else {
                    i = 2;
                }
                i2 = i;
            }
            ((AnchorEffectApi) LiveClient.get().getService(AnchorEffectApi.class)).updateMultiAnchorEffect(j, effectId, i2).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS13S0000100_5(j, 2), 361), new AConsumerS117S0100000_30((Function1) new ALambdaS20S0000100_15(j, 0), 361));
        }

        public static MultiAnchorEffectHelper LIZLLL(InterfaceC1427960n9b mOnMultiAnchorEffectLoadListener, String roomId, String anchorId) {
            Long longOrNull;
            Intrinsics.checkNotNullParameter(mOnMultiAnchorEffectLoadListener, "mOnMultiAnchorEffectLoadListener");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            if (LJ().booleanValue() && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId)) != null) {
                return new MultiAnchorEffectHelper(mOnMultiAnchorEffectLoadListener, longOrNull.longValue(), anchorId);
            }
            return null;
        }
    }

    public final void LIZ() {
        int i = this.LJIIIIZZ + 1;
        this.LJIIIIZZ = i;
        List<Long> list = this.LJ;
        if (list == null || i != list.size() || !LJIIIZ) {
            return;
        }
        this.LJFF.clear();
        List<Long> list2 = this.LJ;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(this.LJI.get(String.valueOf(((Number) it.next()).longValue())));
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
            if (listFilterNotNull != null) {
                this.LJFF.addAll(listFilterNotNull);
            }
        }
        this.LIZ.LIZ(this.LJFF);
    }

    public final void LIZIZ() {
        Companion.LIZJ();
        List<String> list = LiveEffectContext.LJII;
        this.LJII = (Sticker) CollectionsKt___CollectionsKt.getOrNull(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ), 0);
        this.LJFF.clear();
        if (!LJIIIZ) {
            return;
        }
        this.LJ = null;
        this.LIZLLL = ((AnchorEffectApi) LiveClient.get().getService(AnchorEffectApi.class)).getMultiAnchorEffect(this.LIZIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 804), 361), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(this, 81), 361));
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        boolean z;
        LJIIJ = i;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ = z;
    }

    public final void LIZJ(boolean z) {
        if (!z) {
            List<String> list = LiveEffectContext.LJII;
            Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.getOrNull(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ), 0);
            Sticker sticker2 = this.LJII;
            if (sticker2 != null && sticker != null && Intrinsics.areEqual(sticker2.getEffectId(), sticker.getEffectId())) {
                return;
            }
        }
        Companion.LJFF(this.LIZIZ, z);
    }

    public MultiAnchorEffectHelper(InterfaceC1427960n9b mOnMultiAnchorEffectLoadListener, long j, String anchorId) {
        Intrinsics.checkNotNullParameter(mOnMultiAnchorEffectLoadListener, "mOnMultiAnchorEffectLoadListener");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = mOnMultiAnchorEffectLoadListener;
        this.LIZIZ = j;
        this.LIZJ = anchorId;
        this.LJFF = new ArrayList<>();
        this.LJI = new HashMap<>();
    }
}
