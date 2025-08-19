package X;

import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Gnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347201Gnb {
    public static boolean LIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static boolean LIZIZ = true;
    public static final RunnableC2347191Gna LJ = new Runnable() { // from class: X.1Gna
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (!C2347201Gnb.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cart not visible; isAnchor=");
                sb.append(C2347201Gnb.LIZLLL);
                sb.append(" isFirstLoad=");
                sb.append(C2347201Gnb.LIZIZ);
                ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "ECLiveCartStateChecker", true);
                new ECEventV3(C2347201Gnb.LIZLLL, C2347201Gnb.LIZIZ, C2347201Gnb.LIZJ) { // from class: X.1GnY
                    {
                        super("livesdk_commerce_cart_error");
                        LIZIZ(EComABUtils.isEnableLiveOptSlot() ? 1 : 0, "is_new_slot");
                        LIZIZ(z ? 1 : 0, "is_anchor");
                        LIZIZ(z ? 1 : 0, "is_first_load");
                        LIZLLL("room_id", str);
                    }
                }.LJII();
                return;
            }
            new ECEventV3(C2347201Gnb.LIZLLL, C2347201Gnb.LIZIZ) { // from class: X.1GnZ
                {
                    super("livesdk_commerce_cart_success");
                    LIZIZ(EComABUtils.isEnableLiveOptSlot() ? 1 : 0, "is_new_slot");
                    LIZIZ(z ? 1 : 0, "is_anchor");
                    LIZIZ(z ? 1 : 0, "is_first_load");
                }
            }.LJII();
        }
    };
}
