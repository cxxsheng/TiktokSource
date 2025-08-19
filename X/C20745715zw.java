package X;

import Y.ACallableS135S0200000_42;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20745715zw extends RecyclerView.ViewHolder {
    public final View a;
    public final C20745415zt b;
    public final Context c;
    public final String d;
    public final String e;
    public final String f;

    public final C20745915zy i2(CouponInfo couponInfo) {
        C20745815zx c20745815zx = new C20745815zx();
        c20745815zx.LIZLLL = "live";
        c20745815zx.LJI = this.d;
        c20745815zx.LJIILLIIL = String.valueOf(couponInfo.getCouponId());
        c20745815zx.LJIIZILJ = C160P.LIZIZ(couponInfo.getStatus(), this.c, true);
        c20745815zx.LJJIJLIJ = "half_screen";
        c20745815zx.LJJIJIL = this.e;
        c20745815zx.LJJIJL = this.f;
        return new C20745915zy(c20745815zx);
    }

    public final void h2(CouponInfo couponInfo) {
        Task.call(new ACallableS135S0200000_42(this, couponInfo, 8), MobClickHelper.getExecutorService());
        if (couponInfo.getStatus() == CouponCodeStatus.StatusUnReceived.value) {
            C20745415zt c20745415zt = this.b;
            if (c20745415zt != null) {
                c20745415zt.sendRequest(this.d, Integer.valueOf(couponInfo.getActivityId()));
                return;
            }
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.c, "//coupon/detail");
        smartRouteBuildRoute.withParam("coupon_id", String.valueOf(couponInfo.getCouponId()));
        smartRouteBuildRoute.withParam("code_id", couponInfo.getCodeId());
        smartRouteBuildRoute.withParam("previous_page", "poi_page");
        smartRouteBuildRoute.withParam("from_live", true);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20745715zw(View contentView, C20745415zt c20745415zt, Context mContext, String poiId, String anchorId, String roomId) {
        super(contentView);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = contentView;
        this.b = c20745415zt;
        this.c = mContext;
        this.d = poiId;
        this.e = anchorId;
        this.f = roomId;
    }
}
