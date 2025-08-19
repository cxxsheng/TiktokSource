package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338440D8l {
    public static AnchorV3PromotionRequestParam LIZ;
    public static String LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static Queue<C338460D8n> LJ;
    public static final int LJFF = C0DCA.LJI();

    /* JADX WARN: Can't wrap try/catch for region: R(10:13|(1:15)(1:28)|16|(2:(0)(1:42)|38)(2:37|(3:34|20|21))|31|23|36|(3:35|25|40)(1:39)|38|11) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.sh.f.sho33", "isvalca", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse LIZIZ(java.lang.String r8, java.lang.String r9) {
        /*
            if (r8 == 0) goto L68
            int r0 = r8.length()
            if (r0 == 0) goto L68
            if (r9 == 0) goto L68
            int r0 = r9.length()
            if (r0 == 0) goto L68
            java.util.Queue<X.0D8n> r0 = X.C338440D8l.LJ
            if (r0 == 0) goto L68
            java.util.concurrent.ArrayBlockingQueue r0 = (java.util.concurrent.ArrayBlockingQueue) r0
            java.util.Iterator r7 = r0.iterator()
        L1a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r6 = r7.next()
            X.0D8n r6 = (X.C338460D8n) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse r0 = r6.LIZ
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r5 = LIZJ(r0, r8)
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.LIZJ
            long r3 = r3 - r0
            int r0 = X.C338440D8l.LJFF
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L66
            r1 = 1
        L3e:
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L4d
            if (r5 == 0) goto L4d
            if (r1 != 0) goto L4f
            com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse r0 = r6.LIZ
            return r0
        L4d:
            if (r1 == 0) goto L1a
        L4f:
            java.util.Queue<X.0D8n> r0 = X.C338440D8l.LJ     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L1a
            java.util.concurrent.ArrayBlockingQueue r0 = (java.util.concurrent.ArrayBlockingQueue) r0     // Catch: java.lang.Exception -> L59
            r0.remove(r6)     // Catch: java.lang.Exception -> L59
            goto L1a
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.sho33"
            java.lang.String r0 = "isvalca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L1a
        L66:
            r1 = 0
            goto L3e
        L68:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C338440D8l.LIZIZ(java.lang.String, java.lang.String):com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse");
    }

    public static PromotionProductStruct LIZJ(PromotionPackResponse promotionPackResponse, String promotionId) {
        Object next;
        String promotionId2;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        if (promotionPackResponse != null) {
            List<PromotionProductStruct> promotions = promotionPackResponse.getPromotions();
            if (promotions != null) {
                Iterator<T> it = promotions.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) next).getBaseInfo();
                        if (baseInfo != null) {
                            promotionId2 = baseInfo.getPromotionId();
                        } else {
                            promotionId2 = null;
                        }
                        if (Intrinsics.areEqual(promotionId2, promotionId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PromotionProductStruct promotionProductStruct = (PromotionProductStruct) next;
                if (promotionProductStruct != null) {
                    return promotionProductStruct;
                }
            }
            List<PromotionProductStruct> promotions2 = promotionPackResponse.getPromotions();
            if (promotions2 != null) {
                return (PromotionProductStruct) CollectionsKt___CollectionsKt.first((List) promotions2);
            }
        }
        return null;
    }

    public static void LIZ(PromotionPackResponse resp, String str, String str2) {
        String promotionId;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (str == null) {
            return;
        }
        if (LJ == null) {
            LJ = new ArrayBlockingQueue(5);
        }
        Queue<C338460D8n> queue = LJ;
        if (queue != null) {
            ArrayBlockingQueue arrayBlockingQueue = (ArrayBlockingQueue) queue;
            if (arrayBlockingQueue.size() >= 5) {
                try {
                    queue.remove();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.sho33", "atca", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            Iterator it = arrayBlockingQueue.iterator();
            while (it.hasNext()) {
                C338460D8n c338460D8n = (C338460D8n) it.next();
                if (str2 != null && Intrinsics.areEqual(c338460D8n.LIZIZ, str)) {
                    PromotionProductStruct promotionProductStructLIZJ = LIZJ(c338460D8n.LIZ, str2);
                    if (promotionProductStructLIZJ != null && (baseInfo = promotionProductStructLIZJ.getBaseInfo()) != null) {
                        promotionId = baseInfo.getPromotionId();
                    } else {
                        promotionId = null;
                    }
                    if (Intrinsics.areEqual(promotionId, str2)) {
                        c338460D8n.LIZ = resp;
                        c338460D8n.LIZJ = System.currentTimeMillis();
                        return;
                    }
                }
            }
            try {
                arrayBlockingQueue.add(new C338460D8n(resp, str, System.currentTimeMillis()));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.sho33", "atca", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
