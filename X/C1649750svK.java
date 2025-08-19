package X;

import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.common.utility.Lists;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649750svK implements C07VH {
    public final InterfaceC1643320skx a;
    public final C1650130svw b;
    public final HashMap<String, ArrayList<DIYGiftCardLocalInfo>> c;
    public final HashMap<String, ArrayList<PluginInfo>> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
        this.d.clear();
    }

    public static void LIZIZ(ArrayList arrayList, long j) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList2.add(((DIYGiftCardLocalInfo) next).convertToString());
        }
        HashMap<String, ArrayList<String>> mapLIZIZ = C1649330sue.LIZIZ();
        mapLIZIZ.put(String.valueOf(j), arrayList2);
        C1649330sue.LJJII.setValue(null, C1649330sue.LIZ[25], mapLIZIZ);
    }

    public C1649750svK(C1643770slg giftListService, InterfaceC1643320skx giftListRepo, C1650130svw giftDiyDataStore) {
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftListRepo, "giftListRepo");
        Intrinsics.checkNotNullParameter(giftDiyDataStore, "giftDiyDataStore");
        this.a = giftListRepo;
        this.b = giftDiyDataStore;
        this.c = new HashMap<>();
        this.d = new HashMap<>();
    }

    public static void LIZJ(long j, DIYGiftCardLocalInfo dIYGiftCardLocalInfo, ArrayList arrayList) {
        ArrayList<String> arrayList2 = C1649330sue.LIZIZ().get(String.valueOf(j));
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<String> it = arrayList2.iterator();
        DIYGiftCardLocalInfo dIYGiftCardLocalInfo2 = null;
        while (it.hasNext()) {
            String next = it.next();
            DIYGiftCardLocalInfo dIYGiftCardLocalInfo3 = new DIYGiftCardLocalInfo();
            dIYGiftCardLocalInfo3.convertFromString(next);
            if ((dIYGiftCardLocalInfo != null && C1647120sr5.LIZ(dIYGiftCardLocalInfo3, dIYGiftCardLocalInfo)) || (arrayList != null && C1651930syq.LJI(arrayList, C1651930syq.LJFF(dIYGiftCardLocalInfo3)))) {
                dIYGiftCardLocalInfo2 = dIYGiftCardLocalInfo3;
            }
            arrayList3.add(dIYGiftCardLocalInfo3);
        }
        if (dIYGiftCardLocalInfo2 != null) {
            if (arrayList3.remove(dIYGiftCardLocalInfo2)) {
                if (dIYGiftCardLocalInfo == null) {
                    dIYGiftCardLocalInfo = dIYGiftCardLocalInfo2;
                }
                arrayList3.add(0, dIYGiftCardLocalInfo);
            }
            LIZIZ(arrayList3, j);
            return;
        }
        if (dIYGiftCardLocalInfo == null) {
            if (!Lists.isEmpty(arrayList)) {
                dIYGiftCardLocalInfo = new DIYGiftCardLocalInfo();
                if (arrayList != null) {
                    dIYGiftCardLocalInfo.setPluginsFlex(arrayList);
                }
                dIYGiftCardLocalInfo.setRecommend(true);
            } else {
                return;
            }
        }
        arrayList3.add(0, dIYGiftCardLocalInfo);
        LIZIZ(arrayList3, j);
    }

    public final void LIZ(boolean z, ArrayList arrayList, final long j) throws Throwable {
        int size;
        DIYGiftCardLocalInfo dIYGiftCardLocalInfo;
        ArrayList<PluginInfo> arrayListLJFF;
        DIYGiftCardLocalInfo dIYGiftCardLocalInfo2;
        ArrayList<PluginInfo> arrayListLJFF2;
        DIYGiftCardLocalInfo dIYGiftCardLocalInfo3;
        ArrayList<DIYGiftCardLocalInfo> arrayList2 = this.c.get(String.valueOf(j));
        if (arrayList2 != null) {
            size = arrayList2.size();
        } else {
            size = 0;
        }
        int i = 0;
        while (true) {
            dIYGiftCardLocalInfo = null;
            if (i < size) {
                if (arrayList2 != null && (dIYGiftCardLocalInfo3 = arrayList2.get(i)) != null) {
                    arrayListLJFF2 = C1651930syq.LJFF(dIYGiftCardLocalInfo3);
                } else {
                    arrayListLJFF2 = null;
                }
                if (C1651930syq.LJI(arrayListLJFF2, arrayList)) {
                    break;
                } else {
                    i++;
                }
            } else {
                break;
            }
        }
        if (z) {
            ArrayList<DIYGiftCardLocalInfo> arrayList3 = this.b.a.get(String.valueOf(j));
            if (arrayList3 != null) {
                int size2 = arrayList3.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    if (arrayList3 != null && (dIYGiftCardLocalInfo2 = arrayList3.get(i2)) != null) {
                        arrayListLJFF = C1651930syq.LJFF(dIYGiftCardLocalInfo2);
                    } else {
                        arrayListLJFF = null;
                    }
                    if (C1651930syq.LJI(arrayListLJFF, arrayList)) {
                        if (i2 >= 0 && arrayList3 != null && i2 < arrayList3.size() && arrayList3 != null) {
                            arrayList3.remove(i2);
                        }
                    } else {
                        i2++;
                    }
                }
            }
            ArrayList<String> arrayList4 = C1649330sue.LIZIZ().get(String.valueOf(j));
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
            }
            final ArrayList arrayList5 = new ArrayList();
            Iterator<String> it = arrayList4.iterator();
            while (it.hasNext()) {
                String next = it.next();
                DIYGiftCardLocalInfo dIYGiftCardLocalInfo4 = new DIYGiftCardLocalInfo();
                dIYGiftCardLocalInfo4.convertFromString(next);
                if (C1651930syq.LJI(arrayList, C1651930syq.LJFF(dIYGiftCardLocalInfo4))) {
                    dIYGiftCardLocalInfo = dIYGiftCardLocalInfo4;
                }
                arrayList5.add(dIYGiftCardLocalInfo4);
            }
            if (dIYGiftCardLocalInfo != null) {
                arrayList5.remove(dIYGiftCardLocalInfo);
                Single.create(new SingleOnSubscribe() { // from class: X.0svL
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Object> it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        C1649750svK c1649750svK = this;
                        ArrayList<DIYGiftCardLocalInfo> arrayList6 = arrayList5;
                        long j2 = j;
                        c1649750svK.getClass();
                        C1649750svK.LIZIZ(arrayList6, j2);
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
            }
        }
    }
}
