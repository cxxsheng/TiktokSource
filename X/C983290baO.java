package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983290baO {
    public static boolean LJFF;
    public static String LJI;
    public static String LJII;
    public final NearbyPageType LIZ;
    public RecyclerView LIZIZ;
    public Function1<? super Integer, ? extends NearbyC2CardData> LIZJ;
    public Function0<? extends Map<String, ? extends Object>> LIZLLL;
    public volatile C792160Uvb LJ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r8 = this;
            X.0Uvb r1 = r8.LJ
            r7 = 0
            r3 = 0
            if (r1 == 0) goto Lb3
            kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData> r2 = r8.LIZJ
            if (r2 == 0) goto Lb3
            int r0 = r1.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r2.invoke(r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r4 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData) r4
            if (r4 == 0) goto Lb3
            java.lang.String r2 = r4.getUniqueId()
            java.lang.String r0 = r1.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Lb3
            java.lang.String r5 = X.C983290baO.LJI
            r2 = 1
            if (r5 == 0) goto L39
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r4.getNearbyC2DynamicCard()
            if (r0 == 0) goto Lc0
            java.lang.String r0 = r0.getPoiId()
        L33:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L4d
        L39:
            java.lang.String r5 = X.C983290baO.LJII
            if (r5 == 0) goto Lbe
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r4.getNearbyC2DynamicCard()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getProductId()
        L47:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lbe
        L4d:
            r6 = 1
        L4e:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "页面resume，cardPoiId = "
            r5.append(r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r4.getNearbyC2DynamicCard()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.getPoiId()
        L61:
            r5.append(r0)
            java.lang.String r0 = ",cardProductId = "
            r5.append(r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r4.getNearbyC2DynamicCard()
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getProductId()
        L73:
            r5.append(r0)
            java.lang.String r0 = "。shoppingPoiId = "
            r5.append(r0)
            java.lang.String r0 = X.C983290baO.LJI
            r5.append(r0)
            java.lang.String r0 = ", shoppingProductId = "
            r5.append(r0)
            java.lang.String r0 = X.C983290baO.LJII
            r5.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r5)
            if (r6 != 0) goto Lb3
            java.lang.String r0 = r1.LIZLLL
            boolean r0 = X.C1009520cGh.LIZ(r0)
            if (r0 == 0) goto Lb3
            java.lang.String r0 = r1.LIZLLL
            r4.setRecommendAfterClickData(r0)
            r4.setFirstShowRecommendAfterClick(r2)
            r4.setRecommendAfterClickNeedReUpdateUIDelay(r2)
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZIZ
            if (r0 == 0) goto Lb3
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = r0.getAdapter()
            if (r2 == 0) goto Lb3
            int r1 = r1.LIZIZ
            java.lang.String r0 = "payload_update_recommend_after_click_data"
            r2.notifyItemChanged(r1, r0)
        Lb3:
            r8.LJ = r3
            X.C983290baO.LJFF = r7
            return
        Lb8:
            r0 = r3
            goto L73
        Lba:
            r0 = r3
            goto L61
        Lbc:
            r0 = r3
            goto L47
        Lbe:
            r6 = 0
            goto L4e
        Lc0:
            r0 = r3
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983290baO.LIZIZ():void");
    }

    public C983290baO(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142 A[Catch: all -> 0x01cb, LOOP:4: B:64:0x0113->B:78:0x0142, LOOP_END, TryCatch #0 {all -> 0x01cb, blocks: (B:22:0x0068, B:24:0x0070, B:26:0x0074, B:28:0x007a, B:30:0x007e, B:32:0x0088, B:33:0x008d, B:35:0x0094, B:41:0x00a1, B:39:0x009b, B:42:0x00a4, B:44:0x00ad, B:45:0x00b2, B:47:0x00b9, B:53:0x00c6, B:51:0x00c0, B:54:0x00c9, B:57:0x00e8, B:59:0x00fe, B:60:0x0103, B:64:0x0113, B:66:0x0119, B:68:0x011d, B:70:0x0127, B:71:0x012c, B:73:0x0136, B:80:0x0147, B:78:0x0142, B:61:0x010a), top: B:106:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r23, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r24) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983290baO.LIZ(android.view.View, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData):void");
    }
}
