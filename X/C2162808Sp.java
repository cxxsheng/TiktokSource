package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECCouponView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2162808Sp extends LinearLayout implements InterfaceC339800DDr {
    public List<C2163008Sr> a;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2162808Sp(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext());
        this.a = CollectionsKt__CollectionsKt.emptyList();
        setOrientation(0);
        setGravity(16);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.vie.inf7.CouponGroupLayout", "com_bytedance_android_shopping_anchorv3_detail_viewholder_info_CouponGroupLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List couponList) {
        Intrinsics.checkNotNullParameter(couponList, "couponList");
        this.a = couponList;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator it = couponList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            C2163008Sr c2163008Sr = (C2163008Sr) it.next();
            View viewLIZ = C2162908Sq.LIZ(getContext(), R.layout.__res_0x7f0d0c97, null, false);
            ECCouponView eCCouponView = (ECCouponView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.an__res_0x7f0a08cf);
            String str = c2163008Sr.LIZ;
            if (str == null) {
                str = "";
            }
            eCCouponView.setCouponText(str, c2163008Sr.LIZIZ, false, false, c2163008Sr.LJ);
            Intrinsics.checkNotNull(viewLIZ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) UIUtils.dip2Px(getContext(), 16.0f));
            if (i == 0) {
                layoutParams.setMargins(0, 0, 0, 0);
            } else {
                layoutParams.setMargins((int) UIUtils.dip2Px(getContext(), 4.0f), 0, 0, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
            addView(viewLIZ);
            i = i2;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getChildCount() == this.a.size()) {
            for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, childAt);
                } else {
                    return;
                }
            }
        }
    }
}
