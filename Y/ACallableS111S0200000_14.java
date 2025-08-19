package Y;

import X.C589380MxJ;
import X.C813102zm;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;

/* loaded from: classes7.dex */
public class ACallableS111S0200000_14 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS111S0200000_14 aCallableS111S0200000_14) {
        ECMallFeed.ReportAbility reportAbility = (ECMallFeed.ReportAbility) aCallableS111S0200000_14.l0;
        List list = (List) aCallableS111S0200000_14.l1;
        reportAbility.getClass();
        ECMallFeed.ReportAbility.LIZLLL(list);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS111S0200000_14 aCallableS111S0200000_14) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = (List) aCallableS111S0200000_14.l0;
        ECHybridItemDataShrinkHelper eCHybridItemDataShrinkHelper = (ECHybridItemDataShrinkHelper) aCallableS111S0200000_14.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ECHybridListItemVO) it.next()).LJIJJLI(eCHybridItemDataShrinkHelper);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridListEngine#shrinkItemData(), async duration = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS111S0200000_14 r9) {
        /*
            java.lang.Object r1 = r9.l0
            com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback r1 = (com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback) r1
            java.lang.Object r0 = r9.l1
            com.bytedance.android.shopping.api.mall.model.HomePageDTO r0 = (com.bytedance.android.shopping.api.mall.model.HomePageDTO) r0
            r1.getClass()
            r8 = 0
            com.bytedance.android.shopping.api.mall.model.HomePageBffDTO r0 = r0.getBff()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L9f
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO r0 = r0.getFeed()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L9f
            java.util.List r0 = r0.getSections()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L9f
            java.util.Iterator r7 = r0.iterator()     // Catch: java.lang.Throwable -> La7
        L22:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto La1
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> La7
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO r0 = (com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO) r0     // Catch: java.lang.Throwable -> La7
            java.util.ArrayList r0 = r0.getItems()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L22
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> La7
        L38:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L22
            java.lang.Object r5 = r6.next()     // Catch: java.lang.Throwable -> La7
            com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO r5 = (com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO) r5     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = r5.getItemData()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L38
            int r0 = r0.length()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L38
            java.lang.String r0 = r5.getRecommendInfoFromChunked()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L38
            int r0 = r0.length()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L38
            java.lang.String r0 = r5.getItemData()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L68
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La7
            r4.<init>(r0)     // Catch: java.lang.Throwable -> La7
            goto L69
        L68:
            r4 = r8
        L69:
            java.lang.String r3 = "extra"
            if (r4 == 0) goto L72
            org.json.JSONObject r2 = r4.optJSONObject(r3)     // Catch: java.lang.Throwable -> La7
            goto L73
        L72:
            r2 = r8
        L73:
            java.lang.String r1 = "recommend_info"
            if (r2 == 0) goto L8f
            java.lang.String r0 = r2.optString(r1)     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L86
            int r0 = r0.length()     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L86
            if (r4 == 0) goto L92
            goto L97
        L86:
            if (r2 == 0) goto L8f
            java.lang.String r0 = r5.getRecommendInfoFromChunked()     // Catch: java.lang.Throwable -> La7
            r2.putOpt(r1, r0)     // Catch: java.lang.Throwable -> La7
        L8f:
            if (r4 == 0) goto L92
            goto L94
        L92:
            r0 = r8
            goto L9b
        L94:
            r4.putOpt(r3, r2)     // Catch: java.lang.Throwable -> La7
        L97:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Throwable -> La7
        L9b:
            r5.setItemData(r0)     // Catch: java.lang.Throwable -> La7
            goto L38
        L9f:
            r0 = r8
            goto La3
        La1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La7
        La3:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> La7
            goto Lba
        La7:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ma.ho.chunked.HomepageChunkedCallback"
            java.lang.String r2 = "updateDataToNonChunked"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lba:
            java.lang.Object r0 = r9.l0
            com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback r0 = (com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback) r0
            X.0Mog r0 = r0.LIZ
            kotlin.jvm.functions.Function1<com.bytedance.android.shopping.api.mall.model.HomePageDTO, kotlin.Unit> r1 = r0.LJIIIIZZ
            java.lang.Object r0 = r9.l1
            com.bytedance.android.shopping.api.mall.model.HomePageDTO r0 = (com.bytedance.android.shopping.api.mall.model.HomePageDTO) r0
            r1.invoke(r0)
            java.lang.Object r0 = r9.l0
            com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback r0 = (com.bytedance.android.shopping.mall.homepage.chunked.HomepageChunkedCallback) r0
            com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper r0 = r0.LIZLLL
            if (r0 == 0) goto Le7
            com.bytedance.android.ec.hybrid.data.ECHybridDataEngine r2 = r0.LIZ
            if (r2 == 0) goto Le7
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.Object r0 = r9.l1
            com.bytedance.android.shopping.api.mall.model.HomePageDTO r0 = (com.bytedance.android.shopping.api.mall.model.HomePageDTO) r0
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
            r2.LJII(r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        Le7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS111S0200000_14.call$2(Y.ACallableS111S0200000_14):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS111S0200000_14(Object obj, ECMallFeed.ReportAbility reportAbility, List<C813102zm> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = reportAbility;
    }
}
