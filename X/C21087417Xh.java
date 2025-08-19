package X;

import com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21087417Xh {
    public static C391201Xf LIZ(CounterRule counterRule) {
        int index = (int) counterRule.getIndex();
        String name = counterRule.getName();
        String description = counterRule.getDescription();
        List<CounterGiftChoice> giftChoices = counterRule.getGiftChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(giftChoices, 10));
        for (CounterGiftChoice counterGiftChoice : giftChoices) {
            arrayList.add(new C2594809zT((int) counterGiftChoice.getIndex(), counterGiftChoice.getGiftName(), counterGiftChoice.getIcon(), (int) counterGiftChoice.getValue()));
        }
        return new C391201Xf(index, name, description, arrayList);
    }

    public static C1474770oN6 LIZIZ(InterfaceC21087517Xi interfaceC21087517Xi) {
        String strValueOf = String.valueOf(interfaceC21087517Xi.getRoundId());
        Collection<InterfaceC21087617Xj> players = interfaceC21087517Xi.getPlayers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(players, 10));
        int i = 0;
        for (Object obj : players) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC21087617Xj interfaceC21087617Xj = (InterfaceC21087617Xj) obj;
            arrayList.add(new C944240aZP(i, String.valueOf(interfaceC21087617Xj.getRoomId()), interfaceC21087617Xj.getScore(), Intrinsics.areEqual(interfaceC21087617Xj, interfaceC21087517Xi.getCreator())));
            i = i2;
        }
        return new C1474770oN6(strValueOf, arrayList, interfaceC21087517Xi.LIZ(), interfaceC21087517Xi.LIZLLL(), interfaceC21087517Xi.getActualFinishTime(), (int) interfaceC21087517Xi.LIZIZ(), false);
    }
}
