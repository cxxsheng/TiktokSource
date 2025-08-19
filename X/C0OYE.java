package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0OYE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OYE {
    public static final Map<String, List<String>> LIZ = EComABUtils.liveExtraRequestParmasPageList();
    public static final int LIZIZ = EComABUtils.liveExtraRequestParmasPageMaxSize();
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;

    static {
        String str = C0OYD.LJIILLIIL;
        String str2 = C0OYD.LJIIZILJ;
        StringBuilder sb = StringBuilderCache.get();
        String str3 = C0OYD.LIZ;
        sb.append(str3);
        sb.append("/live/promotions/pop/refresh/");
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C0OYD.LJFF, C0OYD.LJI, C0OYD.LJII, C0OYD.LJIIJ, str, C0OYD.LJJJIL, C0OYD.LJJIIZ, C0OYD.LJJJJLI, str2, C0OYD.LJIIIZ, StringBuilderCache.release(sb), C0OYD.LJJIIZI});
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str3);
        sb2.append("/live/promotions/pop/refresh/");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str3);
        sb3.append("/live/promotions/pop/v3/high/heat/");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str3);
        sb4.append("/live/promotions/pop/refresh/high/heat/");
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, "/live/promotions/pop/preview/", str2, StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4)});
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fe, code lost:
    
        r6 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LJIIIIZZ(r6, r3).LJLJLLL();
        r15.add(new X.C19884812kN("store_id", r6));
        r3 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE.tag("LiveAddress");
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("appendStoreId: storeId=");
        r1.append(r6);
        r1.append(", url=");
        r1.append(r14);
        r3.d(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r14, java.util.List r15) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OYE.LIZ(java.lang.String, java.util.List):void");
    }
}
