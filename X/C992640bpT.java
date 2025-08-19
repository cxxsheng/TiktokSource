package X;

import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992640bpT implements InterfaceC992690bpY {
    @Override // X.InterfaceC992690bpY
    public final boolean LIZ(AbsElement<?> card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return true;
    }

    @Override // X.InterfaceC992740bpd
    public final Map<String, ? extends Object> LIZIZ(AbsElement card) {
        Intrinsics.checkNotNullParameter(card, "card");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("element_id", card.LJFF());
        linkedHashMap.put("card_type", Integer.valueOf(card.LJI()));
        return linkedHashMap;
    }
}
