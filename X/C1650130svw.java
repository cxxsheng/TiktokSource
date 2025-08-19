package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650130svw implements C07VH {
    public final HashMap<String, ArrayList<DIYGiftCardLocalInfo>> a = new HashMap<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.util.List r5, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r6) {
        /*
            java.lang.String r0 = "card"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4 = -1
            r3 = 0
            if (r5 == 0) goto L26
            java.util.Iterator r2 = r5.iterator()
            r1 = 0
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r2.next()
            com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r0 = (com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) r0
            boolean r0 = X.C1647120sr5.LIZ(r0, r6)
            if (r0 == 0) goto L23
            if (r1 != r4) goto L27
        L22:
            return r3
        L23:
            int r1 = r1 + 1
            goto Le
        L26:
            r1 = 0
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1650130svw.LIZIZ(java.util.List, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo):int");
    }

    public final List<DIYGiftCardInfo> LIZJ(long j, DIYGiftToolbarInfo diyGiftToolbarInfo) {
        ArrayList<DIYGiftCardInfo> arrayList;
        ArrayList<DIYGiftCardInfo> arrayList2;
        Intrinsics.checkNotNullParameter(diyGiftToolbarInfo, "diyGiftToolbarInfo");
        ArrayList arrayList3 = new ArrayList();
        ArrayList<DIYGiftCardLocalInfo> arrayList4 = this.a.get(String.valueOf(j));
        if (arrayList4 == null) {
            arrayList4 = new ArrayList<>();
            ArrayList<String> arrayList5 = C1649330sue.LIZIZ().get(String.valueOf(j));
            if (arrayList5 != null) {
                Iterator<String> it = arrayList5.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    DIYGiftCardLocalInfo dIYGiftCardLocalInfo = new DIYGiftCardLocalInfo();
                    dIYGiftCardLocalInfo.convertFromString(next);
                    arrayList4.add(dIYGiftCardLocalInfo);
                }
            }
            this.a.put(String.valueOf(j), arrayList4);
        }
        ArrayList<DIYGiftCardLocalInfo> arrayList6 = arrayList4;
        ArrayList arrayList7 = new ArrayList();
        if (arrayList6.size() <= diyGiftToolbarInfo.getMaxLocalCardNumber()) {
            arrayList7.addAll(arrayList6);
        } else {
            int maxLocalCardNumber = diyGiftToolbarInfo.getMaxLocalCardNumber();
            for (int i = 0; i < maxLocalCardNumber; i++) {
                DIYGiftCardLocalInfo dIYGiftCardLocalInfo2 = arrayList6.get(i);
                Intrinsics.checkNotNullExpressionValue(dIYGiftCardLocalInfo2, "get(...)");
                arrayList7.add(dIYGiftCardLocalInfo2);
            }
        }
        ArrayList<DIYGiftCardInfo> arrayList8 = new ArrayList<>();
        if (Lists.isEmpty(diyGiftToolbarInfo.getForceIndexCards())) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(diyGiftToolbarInfo.getForceIndexCards());
        }
        if (Lists.isEmpty(diyGiftToolbarInfo.getCards())) {
            arrayList2 = new ArrayList<>();
        } else {
            arrayList2 = new ArrayList<>(diyGiftToolbarInfo.getCards());
        }
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            DIYGiftCardLocalInfo dIYGiftCardLocalInfo3 = (DIYGiftCardLocalInfo) it2.next();
            if (!LIZ(dIYGiftCardLocalInfo3, arrayList8, arrayList) && !LIZ(dIYGiftCardLocalInfo3, arrayList8, arrayList2) && dIYGiftCardLocalInfo3.isNewCard()) {
                arrayList8.add(dIYGiftCardLocalInfo3);
            }
        }
        for (Object obj : CollectionsKt___CollectionsKt.take(arrayList, diyGiftToolbarInfo.getMaxTotalCardNumber())) {
            Intrinsics.checkNotNull(obj);
            arrayList3.add(obj);
        }
        Iterator it3 = CollectionsKt___CollectionsKt.take(arrayList8, diyGiftToolbarInfo.getMaxTotalCardNumber() - arrayList3.size()).iterator();
        while (it3.hasNext()) {
            arrayList3.add(it3.next());
        }
        for (Object obj2 : CollectionsKt___CollectionsKt.take(arrayList2, diyGiftToolbarInfo.getMaxTotalCardNumber() - arrayList3.size())) {
            Intrinsics.checkNotNull(obj2);
            arrayList3.add(obj2);
        }
        return arrayList3;
    }

    public final boolean LIZ(DIYGiftCardLocalInfo dIYGiftCardLocalInfo, ArrayList<DIYGiftCardInfo> arrayList, ArrayList<DIYGiftCardInfo> arrayList2) {
        String strLJJIII;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            ArrayList<PluginInfo> arrayListLJFF = C1651930syq.LJFF(dIYGiftCardLocalInfo);
            DIYGiftCardInfo dIYGiftCardInfo = arrayList2.get(i);
            Intrinsics.checkNotNullExpressionValue(dIYGiftCardInfo, "get(...)");
            if (C1651930syq.LJI(arrayListLJFF, C1651930syq.LJFF(dIYGiftCardInfo))) {
                z = true;
                if (dIYGiftCardLocalInfo.isRecommend()) {
                    DIYGiftCardInfo dIYGiftCardInfo2 = arrayList2.get(i);
                    Intrinsics.checkNotNullExpressionValue(dIYGiftCardInfo2, "get(...)");
                    DIYGiftCardInfo card = dIYGiftCardInfo2;
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (!card.getNotCache()) {
                        DIYGiftCardInfo dIYGiftCardInfo3 = arrayList2.get(i);
                        if (TextUtils.isEmpty(arrayList2.get(i).getMainTextAfterSend()) || (strLJJIII = arrayList2.get(i).getMainTextAfterSend()) == null) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11955d);
                        }
                        Intrinsics.checkNotNull(strLJJIII);
                        dIYGiftCardInfo3.setMainText(strLJJIII);
                    }
                }
                arrayList.add(arrayList2.get(i));
                if (i >= 0 && i < arrayList2.size()) {
                    arrayList2.remove(i);
                }
            } else {
                i++;
            }
        }
        return z;
    }
}
