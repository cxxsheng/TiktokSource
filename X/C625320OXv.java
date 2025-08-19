package X;

import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625320OXv {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C2211351BZy LIZ = new C2211331BZw<C0OXX>() { // from class: X.1BZy
    };

    public final C0OXX LIZ(String pageName, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_PROMOTION_TRACKER()) {
            ECLogService.INSTANCE.tag("ActionTrack").d("build new tracker");
            C0OXX c0oxx = new C0OXX(pageName, btmModel, this);
            C2211351BZy c2211351BZy = this.LIZ;
            c2211351BZy.getClass();
            c2211351BZy.LIZ.put(c0oxx, C2211331BZw.LIZIZ);
            return c0oxx;
        }
        return null;
    }
}
