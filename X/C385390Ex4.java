package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationSingleRoom;
import com.bytedance.kmp.live.commonui.feed.FlexDuxStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexListDataCenter;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.data.OperationFlexDataUseCase;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.page.context.OperationPageContext;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationFlexBannerTypeConfig;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationFlexFeedTypeConfig;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ex4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385390Ex4 extends ViewModel {
    public final InterfaceC384830EwA a;
    public final C0F6R b;
    public final C0F6S c;
    public final C385460ExB<C385420Ex7, FeedItem> d;
    public final Function3<FeedItem, Integer, Map<String, ? extends Object>, Unit> e;
    public final Function3<Room, Integer, Map<String, ? extends Object>, Unit> f;

    /* JADX WARN: Type inference failed for: r0v5, types: [P, X.0Ex7] */
    public C385390Ex4(OperationPageContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new C0F6R();
        this.c = new C0F6S();
        OperationFlexDataUseCase operationFlexDataUseCase = new OperationFlexDataUseCase();
        ArrayList arrayList = new ArrayList();
        OperationFlexFeedTypeConfig operationFlexFeedTypeConfig = new OperationFlexFeedTypeConfig();
        operationFlexFeedTypeConfig.LIZ = context;
        arrayList.add(operationFlexFeedTypeConfig);
        OperationFlexBannerTypeConfig operationFlexBannerTypeConfig = new OperationFlexBannerTypeConfig();
        operationFlexBannerTypeConfig.LIZJ = context;
        arrayList.add(operationFlexBannerTypeConfig);
        C385460ExB<C385420Ex7, FeedItem> c385460ExB = new C385460ExB<>(operationFlexDataUseCase, arrayList);
        ?? c385420Ex7 = new C385420Ex7();
        c385460ExB.LIZJ = c385420Ex7;
        c385420Ex7.LIZ = context;
        this.d = c385460ExB;
        ALambdaS993S0100000_4 aLambdaS993S0100000_4 = new ALambdaS993S0100000_4(this, 3);
        this.e = aLambdaS993S0100000_4;
        ALambdaS996S0100000_8 aLambdaS996S0100000_8 = new ALambdaS996S0100000_8(this, 7);
        this.f = aLambdaS996S0100000_8;
        C385520ExH c385520ExH = c385460ExB.LIZLLL;
        FlexDuxStatusInfo flexDuxStatusInfo = new FlexDuxStatusInfo();
        flexDuxStatusInfo.LIZLLL = new ALambdaS839S0100000_8(this, 115);
        Intrinsics.checkNotNullParameter(c385520ExH, "<this>");
        c385520ExH.LIZIZ = flexDuxStatusInfo;
        C385520ExH c385520ExH2 = c385460ExB.LIZLLL;
        FlexListFooterStatusInfo flexListFooterStatusInfo = new FlexListFooterStatusInfo();
        flexListFooterStatusInfo.LJ = new ALambdaS839S0100000_8(this, 116);
        Intrinsics.checkNotNullParameter(c385520ExH2, "<this>");
        c385520ExH2.LIZJ = flexListFooterStatusInfo;
        context.getClass();
        context.LIZ = aLambdaS993S0100000_4;
        context.LIZIZ = aLambdaS996S0100000_8;
        FlexListDataCenter<C385420Ex7, FeedItem> flexListDataCenter = c385460ExB.LJ;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new InterfaceC379810Eo4<FeedItem>() { // from class: X.0EgH
            @Override // X.InterfaceC379810Eo4
            public final boolean LIZ(FeedItem feedItem, List<? extends FeedItem> destineData) {
                Room room;
                Long lValueOf;
                FeedItem curItem = feedItem;
                Intrinsics.checkNotNullParameter(curItem, "curItem");
                Intrinsics.checkNotNullParameter(destineData, "destineData");
                Iterator<? extends FeedItem> it = destineData.iterator();
                while (true) {
                    Long lValueOf2 = null;
                    if (it.hasNext()) {
                        FeedItem next = it.next();
                        FeedItem feedItem2 = next;
                        if (!((ArrayList) C374990EgI.LIZ).contains(Integer.valueOf(curItem.LIZ)) && (room = curItem.LIZJ) != null) {
                            Long lValueOf3 = Long.valueOf(room.LIZ);
                            Room room2 = feedItem2.LIZJ;
                            if (room2 != null) {
                                lValueOf = Long.valueOf(room2.LIZ);
                            } else {
                                lValueOf = null;
                            }
                            if (Intrinsics.areEqual(lValueOf3, lValueOf)) {
                                if (next != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("data filter, roomId: ");
                                    Room room3 = curItem.LIZJ;
                                    if (room3 != null) {
                                        lValueOf2 = Long.valueOf(room3.LIZ);
                                    }
                                    sb.append(lValueOf2);
                                    sb.append(", curType: ");
                                    sb.append(curItem.LIZ);
                                    OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
                                    return true;
                                }
                                return false;
                            }
                        }
                    } else {
                        return false;
                    }
                }
            }
        });
        arrayList2.add(new InterfaceC379810Eo4<FeedItem>() { // from class: X.0EgG
            @Override // X.InterfaceC379810Eo4
            public final boolean LIZ(FeedItem feedItem, List<? extends FeedItem> destineData) {
                String strJoinToString$default;
                FeedItem next;
                List<OperationCard> list;
                List<OperationCard> list2;
                List<OperationCard> list3;
                Long lValueOf;
                Room room;
                FeedItem curItem = feedItem;
                Intrinsics.checkNotNullParameter(curItem, "curItem");
                Intrinsics.checkNotNullParameter(destineData, "destineData");
                Iterator<? extends FeedItem> it = destineData.iterator();
                while (true) {
                    strJoinToString$default = null;
                    if (it.hasNext()) {
                        next = it.next();
                        FeedItem feedItem2 = next;
                        if (curItem.LIZ == 23 && feedItem2.LIZ == 23) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                FeedItem feedItem3 = next;
                if (feedItem3 != null) {
                    OperationBanner operationBanner = curItem.LJFF;
                    if (operationBanner != null) {
                        list = operationBanner.LIZ;
                    } else {
                        list = null;
                    }
                    OperationBanner operationBanner2 = feedItem3.LJFF;
                    if (operationBanner2 != null) {
                        list2 = operationBanner2.LIZ;
                    } else {
                        list2 = null;
                    }
                    if (list != null && list2 != null) {
                        AFLambdaS360S0000000_8 keySelector = AFLambdaS360S0000000_8.get$arr$(150);
                        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
                        if (list.size() == list2.size()) {
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                if (!Intrinsics.areEqual(keySelector.invoke(list.get(i)), keySelector.invoke(list2.get(i)))) {
                                    return false;
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("data filter, banner: ");
                            OperationBanner operationBanner3 = curItem.LJFF;
                            if (operationBanner3 != null && (list3 = operationBanner3.LIZ) != null) {
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                for (OperationCard operationCard : list3) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(operationCard.LIZIZ);
                                    sb2.append('_');
                                    OperationSingleRoom operationSingleRoom = operationCard.LIZJ;
                                    if (operationSingleRoom != null && (room = operationSingleRoom.LIZIZ) != null) {
                                        lValueOf = Long.valueOf(room.LIZ);
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb2.append(lValueOf);
                                    arrayList3.add(StringBuilderCache.release(sb2));
                                }
                                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(149), 31, null);
                            }
                            sb.append(String.valueOf(strJoinToString$default));
                            sb.append(", curType: ");
                            sb.append(curItem.LIZ);
                            OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
        });
        flexListDataCenter.getClass();
        ((ArrayList) flexListDataCenter.LIZIZ).addAll(arrayList2);
    }
}
