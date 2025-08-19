package com.bytedance.android.livesdk.live.rerank;

import X.C279350AqQ;
import X.C279410AqW;
import X.InterfaceC279390AqU;
import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerReRankUtils {
    public static final C279410AqW LIZ = new SSettingKey<C279410AqW>() { // from class: X.0AqX
        {
            new C279410AqW();
            new C279410AqW();
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZIZ() {
        return LIZ.LIZIZ();
    }

    @JvmStatic
    public static final int LIZJ() {
        if (!LIZIZ()) {
            return -1;
        }
        return LIZ.LIZJ();
    }

    @JvmStatic
    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("LiveInnerReRankUtils", msg);
    }

    public static int LIZ(List list, int i, Function1 function1) {
        if (!list.isEmpty() && i < list.size() && i >= 0) {
            int size = list.size();
            while (i < size) {
                if (((Boolean) function1.invoke(list.get(i))).booleanValue()) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJ(int i, int i2, List<FeedItem> list, List<FeedItem> list2, ArrayList<FeedItem> arrayList, ArrayList<Bundle> arrayList2, ArrayList<Room> arrayList3, C279350AqQ c279350AqQ, InterfaceC279390AqU interfaceC279390AqU, Function0<Unit> resultBack) {
        boolean z;
        boolean z2;
        Object objCreateFailure;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(resultBack, "resultBack");
        if (list == null || arrayList == 0 || arrayList2 == 0 || arrayList3 == 0 || c279350AqQ == null) {
            return;
        }
        List<FeedItem> list3 = c279350AqQ.LIZJ;
        List<Bundle> list4 = c279350AqQ.LIZIZ;
        List<Room> list5 = c279350AqQ.LIZ;
        ArrayList arrayList4 = (ArrayList) list3;
        if (list.size() + i2 != arrayList4.size() + arrayList.size()) {
            LIZLLL("data list has changed");
            interfaceC279390AqU.onFail("data list has changed");
            return;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = i3 + i2;
            if ((i4 >= 0 && i4 < arrayList.size() && list.get(i3).getRoom().getId() != ((FeedItem) arrayList.get(i4)).getRoom().getId()) || (i4 - arrayList.size() >= 0 && i4 - arrayList.size() < arrayList4.size() && list.get(i3).getRoom().getId() != ((FeedItem) arrayList4.get(i4 - arrayList.size())).getRoom().getId())) {
                z = true;
                break;
            }
        }
        z = false;
        if (list2 != null && list2.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            LIZLLL("data no change, so skip");
            interfaceC279390AqU.onFail("data no change, so skip");
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
        List mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list5);
        List mutableList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        List mutableList5 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        List mutableList6 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.l.rer.liv725", "reran1repcal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (mutableList.size() + mutableList4.size() == mutableList2.size() + mutableList5.size() && mutableList.size() + mutableList4.size() == mutableList3.size() + mutableList6.size() && mutableList2.size() + mutableList5.size() == mutableList3.size() + mutableList6.size()) {
            if (list.size() <= 0 || i2 >= mutableList4.size() || list.get(0).getRoom().getId() == ((FeedItem) mutableList4.get(i2)).getRoom().getId()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z) {
                int size2 = list.size();
                int size3 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    int size4 = mutableList4.size();
                    int i7 = i2;
                    while (true) {
                        i = i;
                        if (i7 < size4) {
                            if (list.get(i6).getRoom().getId() == ((FeedItem) mutableList4.get(i7)).getRoom().getId()) {
                                i5 = i2 + i6;
                                if (i7 < arrayList.size() && i5 < arrayList.size() && i5 < mutableList4.size() && i7 < mutableList4.size()) {
                                    if (i7 > i && i5 > i) {
                                        arrayList.set(i5, mutableList4.get(i7));
                                        ((FeedItem) arrayList.get(i5)).isHideBucketItem = false;
                                        arrayList2.set(i5, mutableList5.get(i7));
                                        arrayList3.set(i5, mutableList6.get(i7));
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("change with feed and feed before =");
                                        sb.append(i7);
                                        sb.append(", after = ");
                                        sb.append(i5);
                                        LIZLLL(StringBuilderCache.release(sb));
                                    } else {
                                        interfaceC279390AqU.onFail("index is invalid, cannot replace");
                                        return;
                                    }
                                } else if (i5 - mutableList4.size() >= 0 && i5 - mutableList4.size() < mutableList.size()) {
                                    arrayList4.set(i5 - mutableList4.size(), mutableList4.get(i7));
                                    ((FeedItem) arrayList4.get(i5 - mutableList4.size())).isHideBucketItem = true;
                                    ((ArrayList) list4).set(i5 - mutableList4.size(), mutableList5.get(i7));
                                    ((ArrayList) list5).set(i5 - mutableList4.size(), mutableList6.get(i7));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("change with hide and feed before =");
                                    sb2.append(i7);
                                    sb2.append(", after = ");
                                    sb2.append(i5);
                                    LIZLLL(StringBuilderCache.release(sb2));
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("change with feed range illegal =");
                                    sb3.append(i7);
                                    sb3.append(", after = ");
                                    sb3.append(i5);
                                    LIZLLL(StringBuilderCache.release(sb3));
                                }
                                size3 = i7;
                                z4 = true;
                            } else {
                                i7++;
                            }
                        } else {
                            z4 = false;
                            int size5 = mutableList.size();
                            for (int i8 = 0; i8 < size5; i8++) {
                                if (list.get(i6).getRoom().getId() == ((FeedItem) mutableList.get(i8)).getRoom().getId()) {
                                    i5 = i2 + i6;
                                    size3 = mutableList4.size() + i8;
                                    if (i5 >= 0 && i5 < mutableList4.size()) {
                                        arrayList.set(i5, mutableList.get(i8));
                                        ((FeedItem) arrayList.get(i5)).isHideBucketItem = false;
                                        arrayList2.set(i5, mutableList2.get(i8));
                                        arrayList3.set(i5, mutableList3.get(i8));
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("change with feed and hide before =");
                                        sb4.append(i8);
                                        sb4.append(", after = ");
                                        sb4.append(i5);
                                        LIZLLL(StringBuilderCache.release(sb4));
                                    } else if (i5 - mutableList4.size() >= 0 && i5 - mutableList4.size() < mutableList.size()) {
                                        arrayList4.set(i5 - mutableList4.size(), mutableList.get(i8));
                                        ((FeedItem) arrayList4.get(i5 - mutableList4.size())).isHideBucketItem = true;
                                        ((ArrayList) list4).set(i5 - mutableList4.size(), mutableList2.get(i8));
                                        ((ArrayList) list5).set(i5 - mutableList4.size(), mutableList3.get(i8));
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("change with hide and hide before =");
                                        sb5.append(i8);
                                        sb5.append(", after = ");
                                        sb5.append(i5 - mutableList4.size());
                                        LIZLLL(StringBuilderCache.release(sb5));
                                    } else {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("change with hide range illegal =");
                                        sb6.append(size3);
                                        sb6.append(", after = ");
                                        sb6.append(i5);
                                        LIZLLL(StringBuilderCache.release(sb6));
                                    }
                                    z5 = true;
                                }
                            }
                        }
                    }
                    z5 = false;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("current change beforeIndex = ");
                    sb7.append(size3);
                    sb7.append(", afterIndex = ");
                    sb7.append(i5);
                    sb7.append(", curIndex = ");
                    sb7.append(i);
                    sb7.append(", hitBucket = ");
                    sb7.append(z5);
                    sb7.append(", hitfeed = ");
                    sb7.append(z4);
                    LIZLLL(StringBuilderCache.release(sb7));
                }
            }
            if (z2 && list2 != null) {
                for (FeedItem feedItem : list2) {
                    int iLIZ = LIZ(arrayList, i2, new ALambdaS889S0100000_5(feedItem, 212));
                    if (iLIZ >= i2 && iLIZ < arrayList.size()) {
                        arrayList.remove(iLIZ);
                        arrayList3.remove(iLIZ);
                        arrayList2.remove(iLIZ);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("remove origin index ");
                        sb8.append(iLIZ);
                        sb8.append(", roomId: ");
                        sb8.append(feedItem.getRoom().getId());
                        LIZLLL(StringBuilderCache.release(sb8));
                    }
                    int iLIZ2 = LIZ(arrayList4, 0, new ALambdaS889S0100000_5(feedItem, 211));
                    if (iLIZ2 >= 0 && iLIZ2 < arrayList4.size()) {
                        arrayList4.remove(iLIZ2);
                        ((ArrayList) list4).remove(iLIZ2);
                        ((ArrayList) list5).remove(iLIZ2);
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("remove hide origin index ");
                        sb9.append(iLIZ2);
                        sb9.append(", roomId: ");
                        sb9.append(feedItem.getRoom().getId());
                        LIZLLL(StringBuilderCache.release(sb9));
                    }
                }
            }
            resultBack.invoke();
            interfaceC279390AqU.onSuccess(arrayList);
            if (z3) {
                LIZLLL("needPreload preload next room");
                interfaceC279390AqU.LIZIZ();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALogger.e("LiveInnerReRankUtils", "reRank error", thM1869exceptionOrNullimpl);
                return;
            }
            return;
        }
        LIZLLL("data size is not equal, occur error");
        interfaceC279390AqU.onFail("data size is not equal, occur error");
    }
}
