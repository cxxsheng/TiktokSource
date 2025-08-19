package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C1643690slY;
import com.bytedance.android.livesdk.gift.model.IGift;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes27.dex */
public final class PagingGiftListModelKt {
    public static final C1643690slY LIZ(C1643690slY c1643690slY, Function1<? super IGift, Boolean> filter, Function1<? super Long, ? extends IGift> transform) {
        Intrinsics.checkNotNullParameter(c1643690slY, "<this>");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new C1643690slY(c1643690slY.LIZ, c1643690slY.LIZLLL, SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(c1643690slY.LIZIZ), new ALambdaS474S0200000_1((Function1) transform, (Function1<? super Long, ? extends IGift>) filter, (Function1<? super IGift, Boolean>) 3))), c1643690slY.LIZJ, SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(c1643690slY.LJ), new ALambdaS474S0200000_1((Function1) transform, (Function1<? super Long, ? extends IGift>) filter, (Function1<? super IGift, Boolean>) 4))));
    }
}
