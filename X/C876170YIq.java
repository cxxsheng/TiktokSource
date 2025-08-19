package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876170YIq extends FrameLayout {
    public SearchImmersiveConfig a;
    public final List<String> b;
    public final ViewPager2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C876170YIq(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.c = viewPager2;
        addView(viewPager2, -1, -1);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.imm4.v.SearchAdImmersiveLoopView", "com_ss_android_ugc_aweme_helper_immersive_view_SearchAdImmersiveLoopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(float f, int i) {
        Integer numValueOf;
        List<String> imageList;
        if (i != 0) {
            SearchImmersiveConfig searchImmersiveConfig = this.a;
            if (searchImmersiveConfig != null && (imageList = searchImmersiveConfig.getImageList()) != null) {
                numValueOf = Integer.valueOf(imageList.size());
            } else {
                numValueOf = null;
            }
            if (i != NullableExtensionsKt.atLeastZeroInt(numValueOf) - 1 || f >= 0.0f) {
                this.c.setCurrentItem(i, true);
                return;
            }
        }
        this.c.setCurrentItem(i, false);
    }
}
